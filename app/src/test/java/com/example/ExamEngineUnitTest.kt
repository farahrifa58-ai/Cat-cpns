package com.example

import com.example.data.bank.QuestionsBank
import com.example.domain.ExamScoringEngine
import com.example.domain.QuestionRotationEngine
import com.example.model.ActiveExamState
import com.example.model.QuestionCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class ExamEngineUnitTest {

    @Test
    fun `question bank contains exact 150 TWK 175 TIU 175 TKP unique non-duplicate questions`() {
        val all = QuestionsBank.allQuestions
        assertEquals(500, all.size)
        assertEquals(500, all.map { it.id }.toSet().size)
        assertEquals(
            "All 500 question prompts must be unique",
            500,
            all.map { it.prompt.trim().lowercase() }.toSet().size
        )

        assertEquals(150, QuestionsBank.questionsFor(QuestionCategory.TWK).size)
        assertEquals(175, QuestionsBank.questionsFor(QuestionCategory.TIU).size)
        assertEquals(175, QuestionsBank.questionsFor(QuestionCategory.TKP).size)

        val validFiguralKeys = setOf(
            "FIG_ROTATE_1",
            "FIG_DOT_MATRIX_2",
            "FIG_MIRROR_3",
            "FIG_ANALOGY_4",
            "FIG_ODD_ONE_5",
            "FIG_SERIES_6",
            "FIG_ROTATE_7",
            "FIG_MATRIX_8",
            "FIG_ANALOGY_9",
            "FIG_ODD_10",
            "FIG_MIRROR_11",
            "FIG_SERIES_12",
            "FIG_ANALOGY_13",
            "FIG_ODD_14",
            "FIG_SERIES_15",
            "FIG_MATRIX_16",
            "FIG_MIRROR_17"
        )

        all.forEach { q ->
            assertTrue("Question ${q.id} prompt must not be blank", q.prompt.isNotBlank())
            assertEquals("Question ${q.id} must have 5 options", 5, q.options.size)
            assertEquals("Question ${q.id} must have 5 unique option IDs", 5, q.options.map { it.id }.toSet().size)
            assertEquals(
                "Question ${q.id} must have 5 distinct option texts",
                5,
                q.options.map { it.text.trim() }.toSet().size
            )
            if (!q.subTopic.contains("EYD", ignoreCase = true)) {
                assertEquals(
                    "Question ${q.id} must have 5 case-insensitive distinct option texts",
                    5,
                    q.options.map { it.text.trim().lowercase() }.toSet().size
                )
            }
            assertTrue("Question ${q.id} options must not be blank", q.options.all { it.text.isNotBlank() })
            assertTrue("Question ${q.id} explanation must not be blank", q.explanation.isNotBlank())

            if (q.figuralKey != null) {
                assertTrue(
                    "Question ${q.id} has unknown figuralKey ${q.figuralKey}",
                    q.figuralKey in validFiguralKeys
                )
            }

            if (q.category == QuestionCategory.TKP) {
                val weights = q.options.map { it.score }.sorted()
                assertEquals("TKP ${q.id} must have 1..5 weights", listOf(1, 2, 3, 4, 5), weights)
                assertEquals("TKP ${q.id} must have 1 best option (score 5)", 1, q.options.count { it.score == 5 })
            } else {
                val correctOpts = q.options.filter { it.isCorrect && it.score == 5 }
                assertEquals("Question ${q.id} must have exactly 1 correct (+5) option", 1, correctOpts.size)
                assertEquals("Question ${q.id} must have 4 zero-score options", 4, q.options.count { !it.isCorrect && it.score == 0 })
            }
        }
    }

    @Test
    fun `two layer shuffler selects 100 unique questions and preserves exact option ID mapping`() {
        val engine = QuestionRotationEngine(Random(42))
        val result = engine.generateExamSession(emptySet())

        assertEquals(100, result.shuffledQuestions.size)
        assertEquals(30, result.shuffledQuestions.count { it.question.category == QuestionCategory.TWK })
        assertEquals(35, result.shuffledQuestions.count { it.question.category == QuestionCategory.TIU })
        assertEquals(35, result.shuffledQuestions.count { it.question.category == QuestionCategory.TKP })
        assertEquals(100, result.updatedSeenIds.size)

        result.shuffledQuestions.forEach { sq ->
            val originalById = sq.question.options.associateBy { it.id }
            assertEquals(5, sq.shuffledOptions.size)
            assertEquals(originalById.keys, sq.shuffledOptions.map { it.id }.toSet())
            sq.shuffledOptions.forEach { shuffledOpt ->
                val orig = originalById.getValue(shuffledOpt.id)
                assertEquals(orig.text, shuffledOpt.text)
                assertEquals(orig.isCorrect, shuffledOpt.isCorrect)
                assertEquals(orig.score, shuffledOpt.score)
            }
        }
    }

    @Test
    fun `layer 1 rotation runs five full 100-question tests with zero overlap in 500-question bank`() {
        val engine = QuestionRotationEngine(Random(99))
        val seenIdsHistory = mutableListOf<Set<String>>()
        var currentSeen = emptySet<String>()

        for (runIndex in 1..5) {
            val run = engine.generateExamSession(currentSeen)
            assertFalse("Run $runIndex should not reset cycle", run.cycleResetOccurred)
            assertEquals(runIndex * 100, run.updatedSeenIds.size)
            val runIds = run.shuffledQuestions.map { it.question.id }.toSet()
            assertEquals(100, runIds.size)
            seenIdsHistory.forEach { prevIds ->
                assertTrue("Run $runIndex overlapped with a prior run", prevIds.intersect(runIds).isEmpty())
            }
            seenIdsHistory += runIds
            currentSeen = run.updatedSeenIds
        }

        // Sixth run cycles cleanly back to 100 questions after all 500 questions are exhausted
        val sixthRun = engine.generateExamSession(currentSeen)
        assertTrue(sixthRun.cycleResetOccurred)
        assertEquals(100, sixthRun.shuffledQuestions.map { it.question.id }.toSet().size)
    }

    @Test
    fun `category quick practice mode evaluates single category and proportional passing grade`() {
        val engine = QuestionRotationEngine(Random(11))
        val session = engine.generateCategoryPracticeSession(QuestionCategory.TWK, emptySet())
        assertEquals(30, session.shuffledQuestions.size)
        assertTrue(session.shuffledQuestions.all { it.question.category == QuestionCategory.TWK })

        val maxAnswers = session.shuffledQuestions.associate { sq ->
            val best = sq.shuffledOptions.first { it.score == 5 }
            sq.question.id to best.id
        }
        val state = ActiveExamState(
            sessionId = "practice-twk",
            startedAtMillis = 1000L,
            remainingSeconds = 600,
            currentIndex = 0,
            questions = session.shuffledQuestions,
            answers = maxAnswers,
            doubtfulIds = emptySet(),
            practiceCategory = QuestionCategory.TWK,
            totalDurationSeconds = 30 * 60
        )

        val summary = ExamScoringEngine.evaluate(state)
        assertEquals(150, summary.twkScore)
        assertEquals(150, summary.totalScore)
        assertEquals(150, summary.maxTotalScore)
        assertEquals(1, summary.categoryResults.size)
        assertTrue(summary.isPassed)
    }

    @Test
    fun `scoring engine evaluates passing grades and TKP option ID mapping accurately`() {
        val engine = QuestionRotationEngine(Random(7))
        val session = engine.generateExamSession(emptySet())

        val maxAnswers = session.shuffledQuestions.associate { sq ->
            val best = sq.shuffledOptions.first { it.score == 5 }
            sq.question.id to best.id
        }

        val state = ActiveExamState(
            sessionId = "test-session",
            startedAtMillis = 1000L,
            remainingSeconds = 1200,
            currentIndex = 0,
            questions = session.shuffledQuestions,
            answers = maxAnswers,
            doubtfulIds = emptySet()
        )

        val summary = ExamScoringEngine.evaluate(state)
        assertEquals(150, summary.twkScore)
        assertEquals(175, summary.tiuScore)
        assertEquals(175, summary.tkpScore)
        assertEquals(500, summary.totalScore)
        assertTrue(summary.isPassed)
    }
}
