package com.varivoda.igor.autokola_testovi2019.ui.mistake

import com.varivoda.igor.autokola_testovi2019.data.repo.StatisticsRepository


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

// Dodaj import za StatisticsRepository

class MistakesViewModel(
    private val repository: StatisticsRepository
) : ViewModel() {

    val uiState = combine(
        repository.mistakeQuestions,
        repository.correctedQuestionsCount
    ) { questions, correctedCount ->

        MistakesUiState(
            isLoading = false,
            correctedQuestions = correctedCount,
            questions = questions.map { question ->

                val choices = question.choices.split("#")

                val correctAnswers = question.correctAnswer
                    .split(",")
                    .mapIndexedNotNull { index, value ->

                        if (value.trim() == "1") {
                            choices.getOrNull(index)
                                ?.trim()
                                ?.takeIf { it.isNotBlank() }
                        } else {
                            null
                        }
                    }

                MistakeQuestion(
                    questionId = question.questionId,
                    testId = question.testId,
                    ordinalNumber = question.ordinalNumber,
                    questionText = question.questionText,
                    imageResource = question.imageResource,
                    correctAnswers = correctAnswers,
                    incorrectCount = question.incorrectCount,
                    lastAnsweredAt = question.lastAnsweredAt
                )
            }
        )

    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MistakesUiState()
    )
}