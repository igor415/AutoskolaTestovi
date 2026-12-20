package com.varivoda.igor.autokola_testovi2019.ui.test

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.varivoda.igor.autokola_testovi2019.data.repo.LearningRecorder
import com.varivoda.igor.autokola_testovi2019.data.repo.MainRepositoryInterface
import com.varivoda.igor.autokola_testovi2019.data.repo.StatisticsRepository

@Suppress("UNCHECKED_CAST")
class TestViewModelFactory(
    private val mainRepository: MainRepositoryInterface,
    private val statisticsRepository: StatisticsRepository
) : ViewModelProvider.NewInstanceFactory() {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        if (modelClass.isAssignableFrom(TestViewModel::class.java)) {
            return TestViewModel(
                mainRepository,
                statisticsRepository
            ) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}