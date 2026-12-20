package com.varivoda.igor.autokola_testovi2019.ui.crossroads

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.varivoda.igor.autokola_testovi2019.data.repo.MainRepositoryInterface
import com.varivoda.igor.autokola_testovi2019.data.repo.StatisticsRepository

class CrossroadsViewModelFactory(
    private val mainRepository: MainRepositoryInterface,
    private val statisticsRepository: StatisticsRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(
                CrossroadsViewModel::class.java
            )
        ) {
            return CrossroadsViewModel(
                mainRepository,
                statisticsRepository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class"
        )
    }
}