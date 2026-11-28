package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "seen_questions")
data class SeenQuestionEntity(
    @PrimaryKey val questionId: String,
    val seenAtMillis: Long
)

@Entity(tableName = "active_exam")
data class ActiveExamEntity(
    @PrimaryKey val id: Int = 1,
    val sessionId: String,
    val startedAtMillis: Long,
    val remainingSeconds: Int,
    val currentIndex: Int,
    val payloadJson: String,
    val updatedAtMillis: Long
)

@Entity(tableName = "exam_history")
data class ExamHistoryEntity(
    @PrimaryKey val id: String,
    val completedAtMillis: Long,
    val durationUsedSeconds: Int,
    val twkScore: Int,
    val tiuScore: Int,
    val tkpScore: Int,
    val totalScore: Int,
    val isPassed: Boolean,
    val reviewJson: String
)
