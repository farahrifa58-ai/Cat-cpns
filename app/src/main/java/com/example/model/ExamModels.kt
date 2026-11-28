package com.example.model

enum class QuestionCategory(
    val code: String,
    val fullName: String,
    val passingGrade: Int,
    val targetPerExam: Int,
    val maxScore: Int
) {
    TWK(
        code = "TWK",
        fullName = "Tes Wawasan Kebangsaan",
        passingGrade = 65,
        targetPerExam = 30,
        maxScore = 150
    ),
    TIU(
        code = "TIU",
        fullName = "Tes Intelegensia Umum",
        passingGrade = 80,
        targetPerExam = 35,
        maxScore = 175
    ),
    TKP(
        code = "TKP",
        fullName = "Tes Karakteristik Pribadi",
        passingGrade = 166,
        targetPerExam = 35,
        maxScore = 175
    )
}

data class QuestionOption(
    val id: String,
    val text: String,
    val isCorrect: Boolean = false,
    val score: Int = 0
)

data class QuestionItem(
    val id: String,
    val category: QuestionCategory,
    val subTopic: String,
    val prompt: String,
    val options: List<QuestionOption>,
    val explanation: String,
    val figuralKey: String? = null
)

data class ShuffledQuestion(
    val question: QuestionItem,
    val shuffledOptions: List<QuestionOption>
)

enum class QuestionMarkStatus {
    UNANSWERED,
    ANSWERED,
    DOUBTFUL
}

data class ActiveExamState(
    val sessionId: String,
    val startedAtMillis: Long,
    val remainingSeconds: Int,
    val currentIndex: Int,
    val questions: List<ShuffledQuestion>,
    val answers: Map<String, String>,
    val doubtfulIds: Set<String>,
    val practiceCategory: QuestionCategory? = null,
    val totalDurationSeconds: Int = questions.size * 60
) {
    val answeredCount: Int get() = answers.size
    val doubtfulCount: Int get() = doubtfulIds.size
    val unansweredCount: Int get() = (questions.size - answers.size).coerceAtLeast(0)

    fun statusOf(index: Int): QuestionMarkStatus {
        val qId = questions.getOrNull(index)?.question?.id ?: return QuestionMarkStatus.UNANSWERED
        return when {
            doubtfulIds.contains(qId) -> QuestionMarkStatus.DOUBTFUL
            answers.containsKey(qId) -> QuestionMarkStatus.ANSWERED
            else -> QuestionMarkStatus.UNANSWERED
        }
    }
}

data class CategoryResult(
    val category: QuestionCategory,
    val score: Int,
    val correctCount: Int,
    val answeredCount: Int,
    val totalCount: Int,
    val passed: Boolean
)

data class ReviewItemSnapshot(
    val number: Int,
    val questionId: String,
    val category: QuestionCategory,
    val subTopic: String,
    val prompt: String,
    val options: List<QuestionOption>,
    val selectedOptionId: String?,
    val wasDoubtful: Boolean,
    val earnedScore: Int,
    val explanation: String,
    val figuralKey: String? = null
)

data class ExamResultSummary(
    val id: String,
    val completedAtMillis: Long,
    val durationUsedSeconds: Int,
    val twkScore: Int,
    val tiuScore: Int,
    val tkpScore: Int,
    val totalScore: Int,
    val isPassed: Boolean,
    val categoryResults: List<CategoryResult>,
    val reviewItems: List<ReviewItemSnapshot>,
    val practiceCategory: QuestionCategory? = null
) {
    val maxTotalScore: Int get() = practiceCategory?.maxScore ?: 500
}
