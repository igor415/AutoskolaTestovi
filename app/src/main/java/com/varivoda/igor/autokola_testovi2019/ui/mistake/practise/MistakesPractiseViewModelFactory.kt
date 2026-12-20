package com.varivoda.igor.autokola_testovi2019.ui.mistake.practise

import com.varivoda.igor.autokola_testovi2019.data.repo.StatisticsRepository


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

// Dodaj import za StatisticsRepository

class MistakesPracticeViewModelFactory(
    private val repository: StatisticsRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (
            modelClass.isAssignableFrom(
                MistakesPracticeViewModel::class.java
            )
        ) {
            return MistakesPracticeViewModel(repository) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class"
        )
    }
}