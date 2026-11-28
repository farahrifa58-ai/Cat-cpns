package com.example.data.local

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ShuffledQuestionRefDto(
    val questionId: String,
    val optionOrderIds: List<String>
)

@JsonClass(generateAdapter = true)
data class ActiveExamPayloadDto(
    val questionRefs: List<ShuffledQuestionRefDto>,
    val answers: Map<String, String>,
    val doubtfulIds: List<String>,
    val practiceCategoryCode: String? = null,
    val totalDurationSeconds: Int? = null
)

@JsonClass(generateAdapter = true)
data class ReviewOptionDto(
    val id: String,
    val text: String,
    val isCorrect: Boolean,
    val score: Int
)

@JsonClass(generateAdapter = true)
data class ReviewItemDto(
    val number: Int,
    val questionId: String,
    val categoryCode: String,
    val subTopic: String,
    val prompt: String,
    val options: List<ReviewOptionDto>,
    val selectedOptionId: String?,
    val wasDoubtful: Boolean,
    val earnedScore: Int,
    val explanation: String,
    val figuralKey: String? = null
)

@JsonClass(generateAdapter = true)
data class ExamReviewPayloadDto(
    val items: List<ReviewItemDto>,
    val practiceCategoryCode: String? = null
)
