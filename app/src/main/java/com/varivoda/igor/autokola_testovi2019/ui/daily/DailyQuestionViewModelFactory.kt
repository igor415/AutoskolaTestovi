package com.varivoda.igor.autokola_testovi2019.ui.daily

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.varivoda.igor.autokola_testovi2019.data.pref.Preferences
import com.varivoda.igor.autokola_testovi2019.data.repo.MainRepositoryInterface
import com.varivoda.igor.autokola_testovi2019.data.repo.StatisticsRepository

class DailyQuestionViewModelFactory(
    private val mainRepository: MainRepositoryInterface,
    private val statisticsRepository: StatisticsRepository,
    private val preferences: Preferences
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (
            modelClass.isAssignableFrom(
                DailyQuestionViewModel::class.java
            )
        ) {

            return DailyQuestionViewModel(
                mainRepository = mainRepository,
                statisticsRepository = statisticsRepository,
                preferences = preferences
            ) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}