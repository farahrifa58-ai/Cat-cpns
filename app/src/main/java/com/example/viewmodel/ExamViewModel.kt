package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.BuildConfig
import com.example.data.bank.QuestionsBank
import com.example.data.local.AppPreferencesStore
import com.example.data.local.ExamDatabase
import com.example.data.local.ExamRepository
import com.example.domain.LicenseManager
import com.example.domain.TrialLockReason
import com.example.domain.TrialPolicy
import com.example.domain.TrialStatus
import com.example.model.ActiveExamState
import com.example.model.ExamResultSummary
import com.example.model.QuestionCategory
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

data class AppUiState(
    val isLoading: Boolean = true,
    val isDarkMode: Boolean = false,
    val isTrialVersion: Boolean = BuildConfig.IS_TRIAL_VERSION,
    val isLicenseActivated: Boolean = false,
    val activatedLicenseCode: String? = null,
    val trialRemainingSeconds: Int = 0,
    val trialSessionsUsed: Int = 0,
    val trialMaxSessions: Int = TrialPolicy.MAX_TRIAL_SESSIONS,
    val isTrialLocked: Boolean = false,
    val trialLockReason: TrialLockReason = TrialLockReason.NONE,
    val seenQuestionIds: Set<String> = emptySet(),
    val totalBankCapacity: Int = QuestionsBank.TARGET_BANK_CAPACITY,
    val loadedBankCount: Int = QuestionsBank.totalAvailableCount(),
    val activeExam: ActiveExamState? = null,
    val isTimerActive: Boolean = false,
    val examHistory: List<ExamResultSummary> = emptyList(),
    val selectedResult: ExamResultSummary? = null,
    val lastCompletedResultId: String? = null,
    val autoSubmittedNotice: Boolean = false
) {
    val seenCount: Int get() = seenQuestionIds.size.coerceAtMost(loadedBankCount)
    val twkBankCount: Int get() = QuestionsBank.questionsFor(QuestionCategory.TWK).size
    val tiuBankCount: Int get() = QuestionsBank.questionsFor(QuestionCategory.TIU).size
    val tkpBankCount: Int get() = QuestionsBank.questionsFor(QuestionCategory.TKP).size
    val requiresLicenseActivation: Boolean
        get() = !isTrialVersion && !isLicenseActivated
    val isTrialHardLocked: Boolean
        get() = isTrialVersion && (
            trialLockReason == TrialLockReason.TIME_EXPIRED ||
                (trialLockReason == TrialLockReason.SESSION_LIMIT_REACHED && activeExam == null)
            )
    val canResumeActiveExam: Boolean
        get() = activeExam != null && (!isTrialVersion || trialLockReason != TrialLockReason.TIME_EXPIRED)
}

class ExamViewModel(application: Application) : AndroidViewModel(application) {

    private val preferencesStore = AppPreferencesStore(application)
    private val repository: ExamRepository = ExamRepository(
        dao = ExamDatabase.getInstance(application).examDao()
    )

    private val isTrialBuild: Boolean = BuildConfig.IS_TRIAL_VERSION
    private val trialFirstOpenMillis: Long = if (isTrialBuild) {
        preferencesStore.getOrInitTrialFirstOpenMillis()
    } else {
        0L
    }

    private val _uiState = MutableStateFlow(
        AppUiState(
            isDarkMode = preferencesStore.isDarkMode(),
            isTrialVersion = isTrialBuild,
            isLicenseActivated = !isTrialBuild && preferencesStore.isLicenseActivated(),
            activatedLicenseCode = if (!isTrialBuild) preferencesStore.getActivatedLicenseCode() else null
        ).withTrialStatus(evaluateCurrentTrialStatus())
    )
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null
    private var trialTickerJob: Job? = null
    private var isSubmitting = false

    init {
        observeOfflineDatabase()
        startTrialCountdownIfNeeded()
    }

    private fun evaluateCurrentTrialStatus(): TrialStatus {
        return TrialPolicy.evaluate(
            isTrialVersion = isTrialBuild,
            firstOpenMillis = trialFirstOpenMillis,
            nowMillis = System.currentTimeMillis(),
            sessionsUsed = preferencesStore.getTrialSessionsUsed()
        )
    }

    private fun refreshTrialStatus(): TrialStatus {
        val status = evaluateCurrentTrialStatus()
        _uiState.update { it.withTrialStatus(status) }
        return status
    }

    private fun startTrialCountdownIfNeeded() {
        if (!isTrialBuild) return
        trialTickerJob?.cancel()
        trialTickerJob = viewModelScope.launch {
            while (isActive) {
                val status = refreshTrialStatus()
                if (status.isTimeExpired) {
                    // Pause active exam timer if 2-hour trial expires
                    if (timerJob?.isActive == true) {
                        pauseAndPersistTimer()
                    }
                    break
                }
                delay(1000L)
            }
        }
    }

    fun toggleTheme() {
        val next = !_uiState.value.isDarkMode
        preferencesStore.setDarkMode(next)
        _uiState.update { it.copy(isDarkMode = next) }
    }

    fun activateLicense(rawCode: String): Boolean {
        val normalized = LicenseManager.normalize(rawCode)
        if (!LicenseManager.validate(normalized)) {
            return false
        }
        preferencesStore.saveActivatedLicense(normalized)
        _uiState.update {
            it.copy(
                isLicenseActivated = true,
                activatedLicenseCode = normalized
            )
        }
        return true
    }

    private fun observeOfflineDatabase() {
        viewModelScope.launch {
            val savedActive = repository.getActiveExamOnce()
            _uiState.update {
                it.copy(activeExam = savedActive, isLoading = false)
                    .withTrialStatus(evaluateCurrentTrialStatus())
            }
        }

        viewModelScope.launch {
            repository.seenQuestionIdsFlow.collect { seenIds ->
                _uiState.update { it.copy(seenQuestionIds = seenIds) }
            }
        }

        viewModelScope.launch {
            repository.examHistoryFlow.collect { history ->
                _uiState.update { state ->
                    val refreshedSelected = state.selectedResult?.let { current ->
                        history.firstOrNull { it.id == current.id } ?: current
                    }
                    state.copy(
                        examHistory = history,
                        selectedResult = refreshedSelected
                    )
                }
            }
        }
    }

    fun startNewExam(onReady: () -> Unit) {
        val status = refreshTrialStatus()
        if (status.isLockedForNewSession) return

        viewModelScope.launch {
            isSubmitting = false
            val session = repository.startNewExamSession()
            if (isTrialBuild) {
                preferencesStore.incrementTrialSessionsUsed()
            }
            val updatedStatus = evaluateCurrentTrialStatus()
            _uiState.update {
                it.copy(
                    activeExam = session,
                    autoSubmittedNotice = false,
                    lastCompletedResultId = null
                ).withTrialStatus(updatedStatus)
            }
            onReady()
        }
    }

    fun startCategoryPractice(category: QuestionCategory, onReady: () -> Unit) {
        val status = refreshTrialStatus()
        if (status.isLockedForNewSession) return

        viewModelScope.launch {
            isSubmitting = false
            val session = repository.startCategoryPracticeSession(category)
            if (isTrialBuild) {
                preferencesStore.incrementTrialSessionsUsed()
            }
            val updatedStatus = evaluateCurrentTrialStatus()
            _uiState.update {
                it.copy(
                    activeExam = session,
                    autoSubmittedNotice = false,
                    lastCompletedResultId = null
                ).withTrialStatus(updatedStatus)
            }
            onReady()
        }
    }

    fun startOrResumeTimer() {
        val trialStatus = refreshTrialStatus()
        if (trialStatus.isTimeExpired) return

        val currentExam = _uiState.value.activeExam ?: return
        if (currentExam.remainingSeconds <= 0) {
            submitExam(autoSubmitted = true)
            return
        }
        if (timerJob?.isActive == true) return

        _uiState.update { it.copy(isTimerActive = true) }
        timerJob = viewModelScope.launch {
            var ticksSinceSave = 0
            while (isActive) {
                delay(1000L)
                if (isTrialBuild && evaluateCurrentTrialStatus().isTimeExpired) {
                    refreshTrialStatus()
                    pauseAndPersistTimer()
                    break
                }
                val exam = _uiState.value.activeExam ?: break
                val nextSeconds = (exam.remainingSeconds - 1).coerceAtLeast(0)
                val updated = exam.copy(remainingSeconds = nextSeconds)
                _uiState.update { it.copy(activeExam = updated) }
                ticksSinceSave++

                if (nextSeconds <= 0) {
                    submitExam(autoSubmitted = true)
                    break
                } else if (ticksSinceSave >= 3) {
                    ticksSinceSave = 0
                    repository.saveActiveExamProgress(updated)
                }
            }
        }
    }

    fun pauseAndPersistTimer() {
        timerJob?.cancel()
        timerJob = null
        _uiState.update { it.copy(isTimerActive = false) }
        val exam = _uiState.value.activeExam ?: return
        viewModelScope.launch {
            repository.saveActiveExamProgress(exam)
        }
    }

    fun selectAnswer(questionId: String, optionId: String) {
        val current = _uiState.value.activeExam ?: return
        val updatedAnswers = current.answers.toMutableMap().apply {
            put(questionId, optionId)
        }
        val updated = current.copy(answers = updatedAnswers)
        _uiState.update { it.copy(activeExam = updated) }
        persistAsync(updated)
    }

    fun toggleDoubtful(questionId: String) {
        val current = _uiState.value.activeExam ?: return
        val updatedDoubtful = current.doubtfulIds.toMutableSet().apply {
            if (contains(questionId)) remove(questionId) else add(questionId)
        }
        val updated = current.copy(doubtfulIds = updatedDoubtful)
        _uiState.update { it.copy(activeExam = updated) }
        persistAsync(updated)
    }

    fun goToQuestion(index: Int) {
        val current = _uiState.value.activeExam ?: return
        val target = index.coerceIn(0, current.questions.lastIndex)
        if (target == current.currentIndex) return
        val updated = current.copy(currentIndex = target)
        _uiState.update { it.copy(activeExam = updated) }
        persistAsync(updated)
    }

    fun nextQuestion() {
        val current = _uiState.value.activeExam ?: return
        if (current.currentIndex < current.questions.lastIndex) {
            goToQuestion(current.currentIndex + 1)
        }
    }

    fun previousQuestion() {
        val current = _uiState.value.activeExam ?: return
        if (current.currentIndex > 0) {
            goToQuestion(current.currentIndex - 1)
        }
    }

    fun submitExam(autoSubmitted: Boolean = false, onFinished: ((String) -> Unit)? = null) {
        if (isSubmitting) return
        val current = _uiState.value.activeExam ?: return
        isSubmitting = true
        timerJob?.cancel()
        timerJob = null

        viewModelScope.launch {
            val result = repository.submitExam(current)
            val updatedStatus = evaluateCurrentTrialStatus()
            _uiState.update {
                it.copy(
                    activeExam = null,
                    isTimerActive = false,
                    selectedResult = result,
                    lastCompletedResultId = result.id,
                    autoSubmittedNotice = autoSubmitted
                ).withTrialStatus(updatedStatus)
            }
            isSubmitting = false
            onFinished?.invoke(result.id)
        }
    }

    fun loadResultForViewing(resultId: String) {
        val existing = _uiState.value.examHistory.firstOrNull { it.id == resultId }
        if (existing != null) {
            _uiState.update { it.copy(selectedResult = existing) }
            return
        }
        viewModelScope.launch {
            val fetched = repository.getExamResultById(resultId)
            if (fetched != null) {
                _uiState.update { it.copy(selectedResult = fetched) }
            }
        }
    }

    fun consumeAutoSubmittedNotice() {
        _uiState.update { it.copy(autoSubmittedNotice = false) }
    }

    fun discardActiveExam() {
        timerJob?.cancel()
        timerJob = null
        viewModelScope.launch {
            repository.discardActiveExam()
            val updatedStatus = evaluateCurrentTrialStatus()
            _uiState.update {
                it.copy(activeExam = null, isTimerActive = false)
                    .withTrialStatus(updatedStatus)
            }
        }
    }

    fun deleteHistoryItem(id: String) {
        viewModelScope.launch {
            repository.deleteHistoryItem(id)
        }
    }

    fun clearAllHistory() {
        viewModelScope.launch {
            repository.clearAllHistory()
        }
    }

    fun resetSeenRotationCycle() {
        viewModelScope.launch {
            repository.resetSeenRotationCycle()
        }
    }

    private fun persistAsync(state: ActiveExamState) {
        viewModelScope.launch {
            repository.saveActiveExamProgress(state)
        }
    }

    override fun onCleared() {
        timerJob?.cancel()
        trialTickerJob?.cancel()
        super.onCleared()
    }
}

private fun AppUiState.withTrialStatus(status: TrialStatus): AppUiState {
    return copy(
        isTrialVersion = status.isTrialVersion,
        trialRemainingSeconds = status.remainingSeconds,
        trialSessionsUsed = status.sessionsUsed,
        trialMaxSessions = status.maxSessions,
        isTrialLocked = status.isLockedForNewSession,
        trialLockReason = status.lockReason
    )
}
