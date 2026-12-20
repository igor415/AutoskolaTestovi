package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceBackground
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary

@Composable
fun TrafficSignCategoryScreen(
    category: TrafficSignCategory,
    signs: List<TrafficSign>,
    favoriteIds: Set<String> = emptySet(),
    onFavoriteClick: (String) -> Unit = {},
    onSignClick: (TrafficSign) -> Unit = {},
    onBackClick: () -> Unit = {}
) {

    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    val categorySigns = remember(signs, category) {
        signs.filter {
            it.category == category
        }
    }

    val filteredSigns = remember(
        categorySigns,
        searchQuery
    ) {

        val query = searchQuery.trim()

        categorySigns.filter { sign ->

            query.isBlank() ||
                    sign.title.contains(query, ignoreCase = true) ||
                    sign.code.contains(query, ignoreCase = true) ||
                    sign.meaning.contains(query, ignoreCase = true)
        }
    }

    Scaffold(
        containerColor = AdviceBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { paddingValues ->

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 150.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            item(
                key = "title",
                span = { GridItemSpan(maxLineSpan) }
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    IconButton(onClick = onBackClick) {

                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Natrag",
                            tint = AdvicePrimary
                        )
                    }

                    Text(
                        text = category.title,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = AdvicePrimary
                    )
                }
            }

            item(
                key = "header",
                span = { GridItemSpan(maxLineSpan) }
            ) {

                TrafficSignCategoryHeader(
                    category = category,
                    signsCount = categorySigns.size
                )
            }

            item(
                key = "search",
                span = { GridItemSpan(maxLineSpan) }
            ) {

                TrafficSignsSearchField(
                    searchQuery = searchQuery,
                    onSearchQueryChanged = {
                        searchQuery = it
                    }
                )
            }

            if (filteredSigns.isEmpty()) {

                item(
                    key = "empty",
                    span = { GridItemSpan(maxLineSpan) }
                ) {

                    TrafficSignsEmptyState(
                        onClearSearch = {
                            searchQuery = ""
                        }
                    )
                }

            } else {

                items(
                    items = filteredSigns,
                    key = { it.code }
                ) { sign ->

                    TrafficSignCard(
                        sign = sign,
                        isFavorite = sign.code in favoriteIds,
                        onFavoriteClick = {
                            onFavoriteClick(sign.code)
                        },
                        onClick = {
                            onSignClick(sign)
                        }
                    )
                }
            }
        }
    }
}