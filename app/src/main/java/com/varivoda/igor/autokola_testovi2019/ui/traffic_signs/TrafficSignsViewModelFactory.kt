package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.varivoda.igor.autokola_testovi2019.data.pref.Preferences

@Suppress("UNCHECKED_CAST")
class TrafficSignsViewModelFactory(
    private val preferences: Preferences
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(
                TrafficSignsViewModel::class.java
            )
        ) {
            return TrafficSignsViewModel(preferences) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}