package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface ExamDao {

    @Query("SELECT questionId FROM seen_questions")
    fun observeSeenQuestionIds(): Flow<List<String>>

    @Query("SELECT questionId FROM seen_questions")
    suspend fun getSeenQuestionIdsOnce(): List<String>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSeenQuestions(items: List<SeenQuestionEntity>)

    @Query("DELETE FROM seen_questions")
    suspend fun clearSeenQuestions()

    @Transaction
    suspend fun replaceSeenQuestions(items: List<SeenQuestionEntity>) {
        clearSeenQuestions()
        if (items.isNotEmpty()) {
            insertSeenQuestions(items)
        }
    }

    @Query("SELECT * FROM active_exam WHERE id = 1 LIMIT 1")
    fun observeActiveExam(): Flow<ActiveExamEntity?>

    @Query("SELECT * FROM active_exam WHERE id = 1 LIMIT 1")
    suspend fun getActiveExamOnce(): ActiveExamEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertActiveExam(entity: ActiveExamEntity)

    @Query("DELETE FROM active_exam")
    suspend fun clearActiveExam()

    @Query("SELECT * FROM exam_history ORDER BY completedAtMillis DESC")
    fun observeExamHistory(): Flow<List<ExamHistoryEntity>>

    @Query("SELECT * FROM exam_history WHERE id = :id LIMIT 1")
    suspend fun getExamHistoryById(id: String): ExamHistoryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExamHistory(entity: ExamHistoryEntity)

    @Query("DELETE FROM exam_history WHERE id = :id")
    suspend fun deleteExamHistoryById(id: String)

    @Query("DELETE FROM exam_history")
    suspend fun clearAllExamHistory()
}
