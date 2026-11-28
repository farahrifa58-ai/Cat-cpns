package com.example.domain

import com.example.data.bank.QuestionsBank
import com.example.model.QuestionCategory
import com.example.model.QuestionItem
import com.example.model.ShuffledQuestion
import kotlin.random.Random

/**
 * Mesin Pengacak 2 Lapis Anti-Soal Berulang:
 *
 * Lapis 1 (Rotasi Multi-Sesi):
 * Memprioritaskan soal yang belum pernah muncul pada tes sebelumnya (`seenQuestionIds`)
 * untuk masing-masing kategori resmi SKD (30 TWK, 35 TIU, 35 TKP) maupun mode Latihan Cepat per kategori.
 * Jika soal baru dalam kategori habis, sistem merotasi ulang kategori tersebut secara mulus tanpa duplikasi
 * dalam satu sesi tes.
 *
 * Lapis 2 (Fisher-Yates Shuffle):
 * Mengacak urutan soal terpilih serta mengacak posisi opsi A–E tiap soal
 * tanpa mengubah kunci jawaban maupun bobot poin TKP (1–5).
 */
class QuestionRotationEngine(
    private val random: Random = Random.Default
) {

    data class SelectionResult(
        val shuffledQuestions: List<ShuffledQuestion>,
        val updatedSeenIds: Set<String>,
        val cycleResetOccurred: Boolean
    )

    fun generateExamSession(seenQuestionIds: Set<String>): SelectionResult {
        return generateForCategories(
            categories = QuestionCategory.entries,
            seenQuestionIds = seenQuestionIds
        )
    }

    fun generateCategoryPracticeSession(
        category: QuestionCategory,
        seenQuestionIds: Set<String>
    ): SelectionResult {
        return generateForCategories(
            categories = listOf(category),
            seenQuestionIds = seenQuestionIds
        )
    }

    private fun generateForCategories(
        categories: List<QuestionCategory>,
        seenQuestionIds: Set<String>
    ): SelectionResult {
        val nextSeenIds = seenQuestionIds.toMutableSet()
        val pickedQuestions = mutableListOf<QuestionItem>()
        var anyCycleReset = false

        for (category in categories) {
            val pool = QuestionsBank.questionsFor(category)
            val quota = category.targetPerExam.coerceAtMost(pool.size)

            val unseen = pool.filter { it.id !in seenQuestionIds }
            val seen = pool.filter { it.id in seenQuestionIds }

            val selectedForCategory = if (unseen.size >= quota) {
                val chosen = fisherYatesShuffle(unseen).take(quota)
                chosen.forEach { nextSeenIds.add(it.id) }
                chosen
            } else {
                anyCycleReset = true
                val firstPart = fisherYatesShuffle(unseen)
                val neededRemaining = quota - firstPart.size
                val secondPart = fisherYatesShuffle(seen).take(neededRemaining)

                pool.forEach { nextSeenIds.remove(it.id) }
                val combined = firstPart + secondPart
                combined.forEach { nextSeenIds.add(it.id) }
                combined
            }

            pickedQuestions.addAll(selectedForCategory)
        }

        val shuffledOrder = fisherYatesShuffle(pickedQuestions)
        val shuffledWithOptions = shuffledOrder.map { question ->
            ShuffledQuestion(
                question = question,
                shuffledOptions = fisherYatesShuffle(question.options)
            )
        }

        return SelectionResult(
            shuffledQuestions = shuffledWithOptions,
            updatedSeenIds = nextSeenIds,
            cycleResetOccurred = anyCycleReset
        )
    }

    fun <T> fisherYatesShuffle(items: List<T>): List<T> {
        val mutable = items.toMutableList()
        for (i in mutable.lastIndex downTo 1) {
            val j = random.nextInt(i + 1)
            val tmp = mutable[i]
            mutable[i] = mutable[j]
            mutable[j] = tmp
        }
        return mutable
    }
}
