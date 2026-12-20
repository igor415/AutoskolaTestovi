package com.varivoda.igor.autokola_testovi2019.ui.firstaid.quiz


import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.varivoda.igor.autokola_testovi2019.ui.firstaid.FirstAidData
import com.varivoda.igor.autokola_testovi2019.ui.firstaid.FirstAidQuizQuestion
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FirstAidQuizViewModel(
    context: Context
) : ViewModel() {

    private val appContext = context.applicationContext

    private val _uiState = MutableStateFlow(
        FirstAidQuizUiState()
    )

    val uiState = _uiState.asStateFlow()

    private var allQuestions: List<FirstAidQuizQuestion> =
        emptyList()

    private var loadingJob: Job? = null

    init {
        loadQuestions()
    }

    fun loadQuestions() {

        if (loadingJob?.isActive == true) return

        loadingJob = viewModelScope.launch {

            _uiState.value = FirstAidQuizUiState()

            try {

                allQuestions = withContext(Dispatchers.IO) {
                    FirstAidData.getQuizQuestions(appContext)
                }

                startNewQuiz()

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Nije moguće učitati kviz."
                    )
                }
            }
        }
    }

    fun startNewQuiz() {

        if (allQuestions.isEmpty()) {

            _uiState.value = FirstAidQuizUiState(
                isLoading = false,
                errorMessage = "Nema dostupnih pitanja."
            )

            return
        }

        val selectedQuestions = allQuestions
            .shuffled()
            .take(10)
            .map { it.shuffleChoices() }

        _uiState.value = FirstAidQuizUiState(
            isLoading = false,
            questions = selectedQuestions
        )
    }

    fun onAnswerSelected(index: Int) {

        val state = _uiState.value
        val question = state.currentQuestion ?: return

        if (
            state.isLoading ||
            state.isFinished ||
            state.isAnswerConfirmed ||
            index !in question.choices.indices
        ) return

        _uiState.update {
            it.copy(selectedAnswer = index)
        }
    }

    fun confirmAnswer() {

        val state = _uiState.value

        if (!state.canConfirm) return

        val question = state.currentQuestion ?: return

        val isCorrect =
            state.selectedAnswer == question.correctAnswer

        _uiState.update {

            it.copy(
                isAnswerConfirmed = true,
                correctCount = it.correctCount +
                        if (isCorrect) 1 else 0,
                incorrectCount = it.incorrectCount +
                        if (isCorrect) 0 else 1
            )
        }
    }

    fun nextQuestion() {

        val state = _uiState.value

        if (
            !state.isAnswerConfirmed ||
            state.isFinished
        ) return

        if (state.isLastQuestion) {

            _uiState.update {
                it.copy(isFinished = true)
            }

        } else {

            _uiState.update {

                it.copy(
                    currentIndex = it.currentIndex + 1,
                    selectedAnswer = null,
                    isAnswerConfirmed = false
                )
            }
        }
    }

    class Factory(
        private val context: Context
    ) : ViewModelProvider.Factory {

        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(
            modelClass: Class<T>
        ): T {

            if (
                modelClass.isAssignableFrom(
                    FirstAidQuizViewModel::class.java
                )
            ) {
                return FirstAidQuizViewModel(context) as T
            }

            throw IllegalArgumentException(
                "Unknown ViewModel class"
            )
        }
    }
}