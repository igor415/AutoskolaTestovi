package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs

import androidx.lifecycle.ViewModel
import com.varivoda.igor.autokola_testovi2019.data.pref.Preferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow


class TrafficSignsViewModel(
    private val preferences: Preferences
) : ViewModel() {

    private val _favoriteIds = MutableStateFlow(
        preferences.getFavoriteTrafficSigns()
    )

    val favoriteIds = _favoriteIds.asStateFlow()

    fun toggleFavorite(signCode: String) {

        val updatedFavorites = _favoriteIds.value
            .toMutableSet()

        if (signCode in updatedFavorites) {
            updatedFavorites.remove(signCode)
        } else {
            updatedFavorites.add(signCode)
        }

        preferences.setFavoriteTrafficSigns(updatedFavorites)

        _favoriteIds.value = updatedFavorites.toSet()
    }
}