package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs

import androidx.compose.ui.graphics.Color

internal val SignsBorder = Color(0xFFE2E8F0)
internal val SignsYellow = Color(0xFFFDE047)

internal fun formatSignsCount(count: Int): String {
    val suffix = if (count % 100 in 11..14) "znakova" else when (count % 10) {
        1 -> "znak"
        2, 3, 4 -> "znaka"
        else -> "znakova"
    }
    return "$count $suffix"
}
