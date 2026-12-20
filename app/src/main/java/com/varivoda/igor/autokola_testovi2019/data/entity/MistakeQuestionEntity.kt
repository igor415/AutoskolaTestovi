package com.varivoda.igor.autokola_testovi2019.data.entity

data class MistakeQuestionEntity(
    val questionId: Int,
    val testId: Int,
    val ordinalNumber: Int,
    val questionText: String,
    val imageResource: String,
    val choices: String,
    val correctAnswer: String,
    val incorrectCount: Int,
    val lastAnsweredAt: Long
)