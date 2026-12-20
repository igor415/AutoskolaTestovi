package com.varivoda.igor.autokola_testovi2019.ui.test.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.varivoda.igor.autokola_testovi2019.data.repo.MainRepositoryInterface
import com.varivoda.igor.autokola_testovi2019.data.repo.StatisticsRepository

class TestsViewModelFactory(
    private val mainRepository: MainRepositoryInterface,
    private val statisticsRepository: StatisticsRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(
                TestsViewModel::class.java
            )
        ) {

            return TestsViewModel(
                mainRepository = mainRepository,
                statisticsRepository = statisticsRepository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class"
        )
    }
}