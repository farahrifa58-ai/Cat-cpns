package com.example.data.local

import com.example.data.bank.QuestionsBank
import com.example.domain.ExamScoringEngine
import com.example.domain.QuestionRotationEngine
import com.example.model.ActiveExamState
import com.example.model.CategoryResult
import com.example.model.ExamResultSummary
import com.example.model.QuestionCategory
import com.example.model.QuestionOption
import com.example.model.ReviewItemSnapshot
import com.example.model.ShuffledQuestion
import com.squareup.moshi.Moshi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.util.UUID

class ExamRepository(
    private val dao: ExamDao,
    private val rotationEngine: QuestionRotationEngine = QuestionRotationEngine(),
    private val moshi: Moshi = Moshi.Builder().build()
) {
    private val activePayloadAdapter = moshi.adapter(ActiveExamPayloadDto::class.java)
    private val reviewPayloadAdapter = moshi.adapter(ExamReviewPayloadDto::class.java)

    val seenQuestionIdsFlow: Flow<Set<String>> = dao.observeSeenQuestionIds().map { it.toSet() }

    val activeExamFlow: Flow<ActiveExamState?> = dao.observeActiveExam().map { entity ->
        entity?.let { deserializeActiveExam(it) }
    }

    val examHistoryFlow: Flow<List<ExamResultSummary>> = dao.observeExamHistory().map { list ->
        list.mapNotNull { deserializeHistory(it) }
    }

    suspend fun startNewExamSession(): ActiveExamState = withContext(Dispatchers.IO) {
        val currentSeen = dao.getSeenQuestionIdsOnce().toSet()
        val selection = rotationEngine.generateExamSession(currentSeen)
        val now = System.currentTimeMillis()

        val newState = ActiveExamState(
            sessionId = UUID.randomUUID().toString(),
            startedAtMillis = now,
            remainingSeconds = QuestionsBank.EXAM_DURATION_SECONDS,
            currentIndex = 0,
            questions = selection.shuffledQuestions,
            answers = emptyMap(),
            doubtfulIds = emptySet(),
            practiceCategory = null,
            totalDurationSeconds = QuestionsBank.EXAM_DURATION_SECONDS
        )

        val seenEntities = selection.updatedSeenIds.map { id ->
            SeenQuestionEntity(questionId = id, seenAtMillis = now)
        }
        dao.replaceSeenQuestions(seenEntities)
        dao.upsertActiveExam(serializeActiveExam(newState, now))
        newState
    }

    suspend fun startCategoryPracticeSession(category: QuestionCategory): ActiveExamState =
        withContext(Dispatchers.IO) {
            val currentSeen = dao.getSeenQuestionIdsOnce().toSet()
            val selection = rotationEngine.generateCategoryPracticeSession(category, currentSeen)
            val now = System.currentTimeMillis()
            val durationSeconds = selection.shuffledQuestions.size * 60

            val newState = ActiveExamState(
                sessionId = UUID.randomUUID().toString(),
                startedAtMillis = now,
                remainingSeconds = durationSeconds,
                currentIndex = 0,
                questions = selection.shuffledQuestions,
                answers = emptyMap(),
                doubtfulIds = emptySet(),
                practiceCategory = category,
                totalDurationSeconds = durationSeconds
            )

            val seenEntities = selection.updatedSeenIds.map { id ->
                SeenQuestionEntity(questionId = id, seenAtMillis = now)
            }
            dao.replaceSeenQuestions(seenEntities)
            dao.upsertActiveExam(serializeActiveExam(newState, now))
            newState
        }

    suspend fun getActiveExamOnce(): ActiveExamState? = withContext(Dispatchers.IO) {
        dao.getActiveExamOnce()?.let { deserializeActiveExam(it) }
    }

    suspend fun saveActiveExamProgress(state: ActiveExamState) = withContext(Dispatchers.IO) {
        dao.upsertActiveExam(serializeActiveExam(state, System.currentTimeMillis()))
    }

    suspend fun discardActiveExam() = withContext(Dispatchers.IO) {
        dao.clearActiveExam()
    }

    suspend fun submitExam(state: ActiveExamState): ExamResultSummary = withContext(Dispatchers.IO) {
        val summary = ExamScoringEngine.evaluate(state)
        val entity = serializeHistory(summary)
        dao.insertExamHistory(entity)
        dao.clearActiveExam()
        summary
    }

    suspend fun getExamResultById(id: String): ExamResultSummary? = withContext(Dispatchers.IO) {
        dao.getExamHistoryById(id)?.let { deserializeHistory(it) }
    }

    suspend fun deleteHistoryItem(id: String) = withContext(Dispatchers.IO) {
        dao.deleteExamHistoryById(id)
    }

    suspend fun clearAllHistory() = withContext(Dispatchers.IO) {
        dao.clearAllExamHistory()
    }

    suspend fun resetSeenRotationCycle() = withContext(Dispatchers.IO) {
        dao.clearSeenQuestions()
    }

    private fun serializeActiveExam(state: ActiveExamState, now: Long): ActiveExamEntity {
        val payload = ActiveExamPayloadDto(
            questionRefs = state.questions.map { sq ->
                ShuffledQuestionRefDto(
                    questionId = sq.question.id,
                    optionOrderIds = sq.shuffledOptions.map { it.id }
                )
            },
            answers = state.answers,
            doubtfulIds = state.doubtfulIds.toList(),
            practiceCategoryCode = state.practiceCategory?.code,
            totalDurationSeconds = state.totalDurationSeconds
        )
        return ActiveExamEntity(
            id = 1,
            sessionId = state.sessionId,
            startedAtMillis = state.startedAtMillis,
            remainingSeconds = state.remainingSeconds,
            currentIndex = state.currentIndex,
            payloadJson = activePayloadAdapter.toJson(payload),
            updatedAtMillis = now
        )
    }

    private fun deserializeActiveExam(entity: ActiveExamEntity): ActiveExamState? {
        val payload = runCatching { activePayloadAdapter.fromJson(entity.payloadJson) }.getOrNull()
            ?: return null

        val restoredQuestions = payload.questionRefs.mapNotNull { ref ->
            val question = QuestionsBank.getById(ref.questionId) ?: return@mapNotNull null
            val optById = question.options.associateBy { it.id }
            val orderedOptions = ref.optionOrderIds.mapNotNull { optById[it] }
                .ifEmpty { question.options }
            ShuffledQuestion(question = question, shuffledOptions = orderedOptions)
        }
        if (restoredQuestions.isEmpty()) return null

        val practiceCategory = payload.practiceCategoryCode?.let { code ->
            QuestionCategory.entries.firstOrNull { it.code == code }
        }
        val totalDuration = payload.totalDurationSeconds ?: (restoredQuestions.size * 60)

        return ActiveExamState(
            sessionId = entity.sessionId,
            startedAtMillis = entity.startedAtMillis,
            remainingSeconds = entity.remainingSeconds.coerceAtLeast(0),
            currentIndex = entity.currentIndex.coerceIn(0, restoredQuestions.lastIndex),
            questions = restoredQuestions,
            answers = payload.answers,
            doubtfulIds = payload.doubtfulIds.toSet(),
            practiceCategory = practiceCategory,
            totalDurationSeconds = totalDuration
        )
    }

    private fun serializeHistory(summary: ExamResultSummary): ExamHistoryEntity {
        val reviewPayload = ExamReviewPayloadDto(
            items = summary.reviewItems.map { item ->
                ReviewItemDto(
                    number = item.number,
                    questionId = item.questionId,
                    categoryCode = item.category.code,
                    subTopic = item.subTopic,
                    prompt = item.prompt,
                    options = item.options.map { opt ->
                        ReviewOptionDto(
                            id = opt.id,
                            text = opt.text,
                            isCorrect = opt.isCorrect,
                            score = opt.score
                        )
                    },
                    selectedOptionId = item.selectedOptionId,
                    wasDoubtful = item.wasDoubtful,
                    earnedScore = item.earnedScore,
                    explanation = item.explanation,
                    figuralKey = item.figuralKey
                )
            },
            practiceCategoryCode = summary.practiceCategory?.code
        )
        return ExamHistoryEntity(
            id = summary.id,
            completedAtMillis = summary.completedAtMillis,
            durationUsedSeconds = summary.durationUsedSeconds,
            twkScore = summary.twkScore,
            tiuScore = summary.tiuScore,
            tkpScore = summary.tkpScore,
            totalScore = summary.totalScore,
            isPassed = summary.isPassed,
            reviewJson = reviewPayloadAdapter.toJson(reviewPayload)
        )
    }

    private fun deserializeHistory(entity: ExamHistoryEntity): ExamResultSummary? {
        val reviewPayload = runCatching { reviewPayloadAdapter.fromJson(entity.reviewJson) }.getOrNull()
            ?: return null

        val reviewItems = reviewPayload.items.map { dto ->
            val category = QuestionCategory.entries.firstOrNull { it.code == dto.categoryCode }
                ?: QuestionCategory.TWK
            ReviewItemSnapshot(
                number = dto.number,
                questionId = dto.questionId,
                category = category,
                subTopic = dto.subTopic,
                prompt = dto.prompt,
                options = dto.options.map { optDto ->
                    QuestionOption(
                        id = optDto.id,
                        text = optDto.text,
                        isCorrect = optDto.isCorrect,
                        score = optDto.score
                    )
                },
                selectedOptionId = dto.selectedOptionId,
                wasDoubtful = dto.wasDoubtful,
                earnedScore = dto.earnedScore,
                explanation = dto.explanation,
                figuralKey = dto.figuralKey
            )
        }

        val practiceCategory = reviewPayload.practiceCategoryCode?.let { code ->
            QuestionCategory.entries.firstOrNull { it.code == code }
        }
        val categoriesToEval = practiceCategory?.let { listOf(it) } ?: QuestionCategory.entries

        val categoryResults = categoriesToEval.map { category ->
            val items = reviewItems.filter { it.category == category }
            val score = when (category) {
                QuestionCategory.TWK -> entity.twkScore
                QuestionCategory.TIU -> entity.tiuScore
                QuestionCategory.TKP -> entity.tkpScore
            }
            CategoryResult(
                category = category,
                score = score,
                correctCount = items.count { it.earnedScore == 5 },
                answeredCount = items.count { it.selectedOptionId != null },
                totalCount = items.size,
                passed = score >= category.passingGrade
            )
        }

        return ExamResultSummary(
            id = entity.id,
            completedAtMillis = entity.completedAtMillis,
            durationUsedSeconds = entity.durationUsedSeconds,
            twkScore = entity.twkScore,
            tiuScore = entity.tiuScore,
            tkpScore = entity.tkpScore,
            totalScore = entity.totalScore,
            isPassed = entity.isPassed,
            categoryResults = categoryResults,
            reviewItems = reviewItems,
            practiceCategory = practiceCategory
        )
    }
}
