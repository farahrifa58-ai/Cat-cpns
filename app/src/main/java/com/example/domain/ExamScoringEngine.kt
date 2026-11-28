package com.example.domain

import com.example.model.ActiveExamState
import com.example.model.CategoryResult
import com.example.model.ExamResultSummary
import com.example.model.QuestionCategory
import com.example.model.ReviewItemSnapshot
import java.util.UUID

/**
 * Mesin Penilaian Resmi SKD CPNS BKN (mendukung Simulasi Penuh & Latihan Cepat per Kategori):
 * - TWK: +5 benar, 0 salah/kosong, Passing Grade >= 65
 * - TIU: +5 benar, 0 salah/kosong, Passing Grade >= 80
 * - TKP: Bobot 1–5 per opsi, 0 jika kosong, Passing Grade >= 166
 */
object ExamScoringEngine {

    fun evaluate(
        state: ActiveExamState,
        completedAtMillis: Long = System.currentTimeMillis()
    ): ExamResultSummary {
        val reviewItems = state.questions.mapIndexed { index, shuffled ->
            val q = shuffled.question
            val selectedOptId = state.answers[q.id]
            val selectedOpt = shuffled.shuffledOptions.firstOrNull { it.id == selectedOptId }
            val earned = selectedOpt?.score ?: 0

            ReviewItemSnapshot(
                number = index + 1,
                questionId = q.id,
                category = q.category,
                subTopic = q.subTopic,
                prompt = q.prompt,
                options = shuffled.shuffledOptions,
                selectedOptionId = selectedOptId,
                wasDoubtful = state.doubtfulIds.contains(q.id),
                earnedScore = earned,
                explanation = q.explanation,
                figuralKey = q.figuralKey
            )
        }

        val evaluatedCategories = state.practiceCategory?.let { listOf(it) } ?: QuestionCategory.entries

        val categoryResults = evaluatedCategories.map { category ->
            val items = reviewItems.filter { it.category == category }
            val score = items.sumOf { it.earnedScore }
            val answeredCount = items.count { it.selectedOptionId != null }
            val correctCount = items.count { it.earnedScore == 5 }
            CategoryResult(
                category = category,
                score = score,
                correctCount = correctCount,
                answeredCount = answeredCount,
                totalCount = items.size,
                passed = score >= category.passingGrade
            )
        }

        val twkScore = categoryResults.firstOrNull { it.category == QuestionCategory.TWK }?.score ?: 0
        val tiuScore = categoryResults.firstOrNull { it.category == QuestionCategory.TIU }?.score ?: 0
        val tkpScore = categoryResults.firstOrNull { it.category == QuestionCategory.TKP }?.score ?: 0
        val totalScore = categoryResults.sumOf { it.score }
        val isPassed = categoryResults.all { it.passed }

        val durationUsed = (state.totalDurationSeconds - state.remainingSeconds)
            .coerceIn(0, state.totalDurationSeconds)

        return ExamResultSummary(
            id = UUID.randomUUID().toString(),
            completedAtMillis = completedAtMillis,
            durationUsedSeconds = durationUsed,
            twkScore = twkScore,
            tiuScore = tiuScore,
            tkpScore = tkpScore,
            totalScore = totalScore,
            isPassed = isPassed,
            categoryResults = categoryResults,
            reviewItems = reviewItems,
            practiceCategory = state.practiceCategory
        )
    }
}
