package com.varivoda.igor.autokola_testovi2019.ui.advice

data class DrivingTip(
    val id: Int,
    val title: String,
    val description: String,
    val category: TipCategory
)

enum class TipCategory(val title: String) {
    PREPARATION("Priprema"),
    TRAFFIC_RULES("Propisi"),
    DRIVING("Vožnja"),
    COMMON_MISTAKES("Pogreške"),
    EXAM_DAY("Dan ispita")
}