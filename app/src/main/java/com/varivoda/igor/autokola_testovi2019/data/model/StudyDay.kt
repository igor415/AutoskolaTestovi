package com.varivoda.igor.autokola_testovi2019.data.model

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun studyDay(timestamp: Long): String =
    SimpleDateFormat("yyyy-MM-dd", Locale.ROOT).format(Date(timestamp))
