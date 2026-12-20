package com.varivoda.igor.autokola_testovi2019.ui.statistics

import com.varivoda.igor.autokola_testovi2019.data.repo.StatisticsRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

// Dodaj import za svoj StatisticsRepository

class StatisticsViewModelFactory(
    private val repository: StatisticsRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(
                StatisticsViewModel::class.java
            )
        ) {
            return StatisticsViewModel(repository) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class"
        )
    }
}