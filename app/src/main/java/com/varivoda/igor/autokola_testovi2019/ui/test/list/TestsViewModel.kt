package com.varivoda.igor.autokola_testovi2019.ui.test.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.varivoda.igor.autokola_testovi2019.data.entity.TestEntity
import com.varivoda.igor.autokola_testovi2019.data.repo.MainRepositoryInterface
import com.varivoda.igor.autokola_testovi2019.data.repo.StatisticsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException
import kotlin.math.roundToInt

class TestsViewModel(
    private val mainRepository: MainRepositoryInterface,
    private val statisticsRepository: StatisticsRepository
) : ViewModel() {

    private val allTests =
        MutableStateFlow<List<TestEntity>?>(null)

    private val loadingError =
        MutableStateFlow<String?>(null)

    val uiState: StateFlow<TestsUiState> = combine(
        allTests,
        statisticsRepository.testResults,
        loadingError
    ) { tests, results, error ->

        if (error != null) {

            TestsUiState(
                isLoading = false,
                errorMessage = error
            )

        } else if (tests == null) {

            TestsUiState(isLoading = true)

        } else {

            val resultsByTest = results.groupBy {
                it.testId
            }

            val testItems = tests.map { test ->

                val testResults =
                    resultsByTest[test.id].orEmpty()

                val bestPercentage = testResults.maxOfOrNull {
                    if (it.totalPoints > 0) {

                        (
                                it.earnedPoints.toFloat() /
                                        it.totalPoints * 100
                                ).roundToInt()

                    } else {
                        0
                    }
                } ?: 0

                TestListItem(
                    testId = test.id,
                    questionCount = 38,
                    attempts = testResults.size,
                    bestPercentage = bestPercentage,
                    isPassed = testResults.any {
                        it.isPassed
                    }
                )
            }.sortedBy {
                it.testId
            }

            TestsUiState(
                isLoading = false,
                tests = testItems
            )
        }

    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = TestsUiState()
    )

    init {
        getAllTests()
    }

    fun getAllTests() {

        viewModelScope.launch {

            loadingError.value = null

            try {

                allTests.value =
                    mainRepository.getAllTests()

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {

                loadingError.value =
                    "Nije moguće učitati ispitne testove."
            }
        }
    }
}