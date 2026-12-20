package com.varivoda.igor.autokola_testovi2019.ui.home

import kotlin.math.roundToInt

data class HomeUiState(
    val totalTests: Int = 13,
    val totalQuestions: Int = 494,
    val masteredQuestions: Int = 0,
    val wrongQuestions: Int = 0,
    val totalAdvice: Int = 50,
    val dailyQuestion: DailyQuestion? = null
) {

    val progress: Float
        get() = if (totalQuestions > 0) {
            (masteredQuestions.toFloat() / totalQuestions)
                .coerceIn(0f, 1f)
        } else {
            0f
        }

    val progressPercentage: Int
        get() = (progress * 100).roundToInt()
}

data class DailyQuestion(
    val id: Int,
    val questionText: String,
    val imageResource: String = "",
    val isAnswered: Boolean = false
)