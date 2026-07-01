package com.example.data

data class DashboardItem(
    val id: String,
    val title: String,
    val iconRes: androidx.compose.ui.graphics.vector.ImageVector,
    val color: androidx.compose.ui.graphics.Color
)

data class Article(
    val title: String,
    val description: String,
    val example: String? = null,
    val prevention: List<String> = emptyList(),
    val warning: String? = null
)

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int
)

data class FraudStory(
    val title: String,
    val summary: String,
    val detailedStory: String
)

data class NewsItem(
    val title: String,
    val date: String,
    val summary: String,
    val link: String? = null
)

data class ScamClue(
    val phrase: String,
    val explanation: String
)

data class ScamTemplate(
    val id: Int,
    val title: String,
    val isSms: Boolean, // True for SMS, False for Email
    val sender: String,
    val recipient: String = "To: You",
    val subject: String = "",
    val body: String,
    val clues: List<ScamClue>,
    val isScam: Boolean
)
