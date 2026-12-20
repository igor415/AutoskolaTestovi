package com.varivoda.igor.autokola_testovi2019.ui.daily

data class DailyQuestionUiState(

    val isLoading: Boolean = true,
    val isSaving: Boolean = false,

    val date: String = "",
    val questionId: Int = 0,

    val questionText: String = "",
    val imageResource: String = "",

    val choices: List<String> = emptyList(),

    val selectedAnswers: Set<Int> = emptySet(),
    val correctAnswers: Set<Int> = emptySet(),

    val isAnswered: Boolean = false,
    val isCorrect: Boolean = false,

    val errorMessage: String? = null

) {

    val canConfirm: Boolean
        get() = !isLoading &&
                !isSaving &&
                !isAnswered &&
                selectedAnswers.isNotEmpty()
}