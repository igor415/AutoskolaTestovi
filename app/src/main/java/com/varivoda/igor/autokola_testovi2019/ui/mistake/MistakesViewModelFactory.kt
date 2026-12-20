package com.varivoda.igor.autokola_testovi2019.ui.mistake


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.varivoda.igor.autokola_testovi2019.data.repo.StatisticsRepository

// Dodaj import za StatisticsRepository

class MistakesViewModelFactory(
    private val repository: StatisticsRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(
                MistakesViewModel::class.java
            )
        ) {
            return MistakesViewModel(repository) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class"
        )
    }
}