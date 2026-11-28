package com.example.data.bank

import com.example.model.QuestionCategory
import com.example.model.QuestionItem

/**
 * Pusat Bank Soal SKD CPNS (100% Bundled Offline).
 *
 * Arsitektur dirancang untuk menampung hingga 500+ soal (150 TWK + 175 TIU + 175 TKP).
 * Tahap awal berisi 100 soal asli berkualitas tinggi (30 TWK, 35 TIU, 35 TKP).
 * Untuk memperluas hingga 500 soal, cukup tambahkan entri baru ke:
 * - [TwkQuestionsBank.questions]
 * - [TiuQuestionsBank.questions]
 * - [TkpQuestionsBank.questions]
 */
object QuestionsBank {
    const val TARGET_BANK_CAPACITY = 500
    const val QUESTIONS_PER_EXAM = 100
    const val EXAM_DURATION_SECONDS = 100 * 60 // 100:00 menit resmi CAT BKN

    val allQuestions: List<QuestionItem> by lazy {
        TwkQuestionsBank.questions + TiuQuestionsBank.questions + TkpQuestionsBank.questions
    }

    private val byIdMap: Map<String, QuestionItem> by lazy {
        allQuestions.associateBy { it.id }
    }

    fun getById(id: String): QuestionItem? = byIdMap[id]

    fun questionsFor(category: QuestionCategory): List<QuestionItem> = when (category) {
        QuestionCategory.TWK -> TwkQuestionsBank.questions
        QuestionCategory.TIU -> TiuQuestionsBank.questions
        QuestionCategory.TKP -> TkpQuestionsBank.questions
    }

    fun totalAvailableCount(): Int = allQuestions.size
}
