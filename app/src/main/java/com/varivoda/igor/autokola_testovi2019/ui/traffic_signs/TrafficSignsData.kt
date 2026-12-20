package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs

import android.content.Context
import org.json.JSONArray

object TrafficSignsData {

    private const val CATALOG_PATH =
        "traffic_signs/catalog.json"

    private var cachedSigns: List<TrafficSign>? = null

    @Synchronized
    fun load(context: Context): List<TrafficSign> {

        cachedSigns?.let { return it }

        val json = context.assets
            .open(CATALOG_PATH)
            .bufferedReader(Charsets.UTF_8)
            .use { it.readText() }

        val jsonArray = JSONArray(json)

        val signs = buildList {

            for (index in 0 until jsonArray.length()) {

                val item = jsonArray.getJSONObject(index)

                val code = item.getString("code")

                val category =
                    TrafficSignCategory.fromCode(code)
                        ?: continue

                val variantsArray =
                    item.optJSONArray("variants")

                val variants = buildList<String> {
                    if (variantsArray != null) {
                        for (i in 0 until variantsArray.length()) {
                            add(variantsArray.getString(i))
                        }
                    }
                }

                add(
                    TrafficSign(
                        code = code,
                        title = item.getString("title"),
                        meaning = item.getString("meaning"),
                        imageResource = item.getString("image"),
                        category = category,
                        placement = item.optString("placement", ""),
                        variants = variants
                    )
                )
            }
        }

        cachedSigns = signs

        return signs
    }
}