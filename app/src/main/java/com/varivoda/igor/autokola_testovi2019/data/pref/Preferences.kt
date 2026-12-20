package com.varivoda.igor.autokola_testovi2019.data.pref

interface Preferences {
    fun saveToastDesign(string: String)
    fun getToastDesign(): String
    fun saveSoundSwitch(boolean: Boolean)
    fun getSoundSwitch(): Boolean
    fun getExam13Changes(): Boolean
    fun setExam13Changes(boolean: Boolean)
    fun getFavoriteTips(): Set<Int>
    fun setFavoriteTips(favorites: Set<Int>)
    fun getFavoriteTrafficSigns(): Set<String>

    fun setFavoriteTrafficSigns(ids: Set<String>)

    fun getDailyQuestionAnsweredDate(): String?

    fun getDailyQuestionSelectedAnswers(): Set<String>

    fun saveDailyQuestionAnswer(
        date: String,
        answers: Set<String>
    )
}