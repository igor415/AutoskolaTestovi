package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs

data class TrafficSign(
    val code: String,
    val title: String,
    val meaning: String,
    val imageResource: String,
    val category: TrafficSignCategory,
    val placement: String = "",
    val variants: List<String> = emptyList()
) {
    val id: String
        get() = code

    val description: String
        get() = meaning

    val allImages: List<String>
        get() = (listOf(imageResource) + variants).distinct()
}