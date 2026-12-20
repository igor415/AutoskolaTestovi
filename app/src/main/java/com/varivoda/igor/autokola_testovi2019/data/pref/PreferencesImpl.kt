package com.varivoda.igor.autokola_testovi2019.data.pref

import android.content.SharedPreferences
import androidx.core.content.edit

class PreferencesImpl(private val sharedPreferences: SharedPreferences): Preferences {


    override fun saveToastDesign(string: String) {
        sharedPreferences.edit().putString("toastDesign", string).apply()
    }

    override fun getToastDesign(): String {
        return sharedPreferences.getString("toastDesign","Default") ?: "Default"
    }

    override fun saveSoundSwitch(boolean: Boolean) {
        sharedPreferences.edit().putBoolean("SoundSwitch", boolean).apply()
    }

    override fun getSoundSwitch(): Boolean {
        return sharedPreferences.getBoolean("SoundSwitch",false)
    }

    override fun getExam13Changes(): Boolean {
        return sharedPreferences.getBoolean("getExam13Changes",true)
    }

    override fun setExam13Changes(boolean: Boolean) {
        sharedPreferences.edit().putBoolean("getExam13Changes", boolean).apply()

    }

    override fun getFavoriteTips(): Set<Int> {
        return sharedPreferences
            .getStringSet("favorite_tips", emptySet())
            .orEmpty()
            .mapNotNull { it.toIntOrNull() }
            .toSet()
    }

    override fun setFavoriteTips(favorites: Set<Int>) {
        sharedPreferences.edit {
            putStringSet(
                "favorite_tips",
                favorites.map { it.toString() }.toSet()
            )
        }
    }

    override fun getFavoriteTrafficSigns(): Set<String> {
        return sharedPreferences
            .getStringSet("favorite_traffic_signs", emptySet())
            .orEmpty()
            .toSet()
    }

    override fun setFavoriteTrafficSigns(ids: Set<String>) {
        sharedPreferences.edit {
            putStringSet("favorite_traffic_signs", ids.toSet())
        }
    }

    override fun getDailyQuestionAnsweredDate(): String? {
        return sharedPreferences.getString(
            "daily_question_answered_date",
            null
        )
    }

    override fun getDailyQuestionSelectedAnswers(): Set<String> {
        return sharedPreferences.getStringSet(
            "daily_question_selected_answers",
            emptySet()
        )?.toSet().orEmpty()
    }

    override fun saveDailyQuestionAnswer(
        date: String,
        answers: Set<String>
    ) {
        sharedPreferences.edit {
            putString("daily_question_answered_date", date)
                .putStringSet("daily_question_selected_answers", answers)
        }
    }

}