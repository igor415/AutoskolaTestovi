package com.varivoda.igor.autokola_testovi2019.ui.crossroads


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.varivoda.igor.autokola_testovi2019.data.repo.MainRepositoryInterface
import com.varivoda.igor.autokola_testovi2019.data.repo.StatisticsRepository

class CrossroadsPracticeViewModelFactory(
    private val mainRepository: MainRepositoryInterface,
    private val statisticsRepository: StatisticsRepository,
    private val mode: CrossroadsPracticeMode,
    private val questionId: Int?
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(
                CrossroadsPracticeViewModel::class.java
            )
        ) {

            return CrossroadsPracticeViewModel(
                mainRepository = mainRepository,
                statisticsRepository = statisticsRepository,
                mode = mode,
                questionId = questionId
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class"
        )
    }
}