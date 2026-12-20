package com.varivoda.igor.autokola_testovi2019.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import android.util.Log
import com.varivoda.igor.autokola_testovi2019.data.pref.Preferences
import com.varivoda.igor.autokola_testovi2019.data.repo.MainRepositoryInterface
import com.varivoda.igor.autokola_testovi2019.data.repo.StatisticsRepository
import kotlinx.coroutines.flow.update

class HomeViewModel(
    private val mainRepository: MainRepositoryInterface,
    private val statisticsRepository: StatisticsRepository,
    private val preferences: Preferences
) : ViewModel() {

    private val baseState = MutableStateFlow(
        HomeUiState()
    )

    val uiState = combine(
        baseState,
        statisticsRepository.questionStatistics
    ) { state, statistics ->

        val masteredQuestions = statistics.count {
            it.consecutiveCorrectCount >= 1
        }

        val wrongQuestions = statistics.count {
            it.lastAnswerCorrect == false
        }

        state.copy(
            masteredQuestions = masteredQuestions,
            wrongQuestions = wrongQuestions
        )

    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HomeUiState()
    )

    init {
        loadHomeData()
    }

    fun loadHomeData() {

        viewModelScope.launch {

            val totalQuestions =
                mainRepository.getQuestionsCount()

            val totalTests =
                mainRepository.getTestsCount()

            val today = LocalDate.now()

            val isDailyQuestionAnswered =
                preferences.getDailyQuestionAnsweredDate() ==
                        today.toString()

            val dailyQuestion = if (totalQuestions > 0) {

                val offset = Math.floorMod(
                    today.toEpochDay(),
                    totalQuestions.toLong()
                ).toInt()

                mainRepository.getDailyQuestion(offset)?.let {

                    DailyQuestion(
                        id = it.databaseId,
                        questionText = it.questionText,
                        imageResource = it.imageResource,
                        isAnswered = isDailyQuestionAnswered
                    )
                }

            } else {

                null
            }

            baseState.update {

                it.copy(
                    totalQuestions = totalQuestions,
                    totalTests = totalTests,
                    dailyQuestion = dailyQuestion
                )
            }
        }
    }
}