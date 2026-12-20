package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceBackground
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlin.coroutines.cancellation.CancellationException

@Composable
fun TrafficSignsScreen(
    onCategoryClick: (TrafficSignCategory) -> Unit = {},
    onSignClick: (TrafficSign) -> Unit = {},
    onFavoritesClick: () -> Unit = {},
    onQuizClick: () -> Unit = {},
    favoriteIds: Set<String> = emptySet(),
    onFavoriteClick: (String) -> Unit = {},
    onBack: () -> Unit = {}
) {

    val context = LocalContext.current


    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    var signs by remember {
        mutableStateOf<List<TrafficSign>>(emptyList())
    }

    var isLoading by remember {
        mutableStateOf(true)
    }

    var loadingError by remember {
        mutableStateOf(false)
    }

    var retryCount by remember {
        mutableIntStateOf(0)
    }

    LaunchedEffect(context, retryCount) {

        isLoading = true
        loadingError = false

        try {
            signs = withContext(Dispatchers.IO) {
                TrafficSignsData.load(context.applicationContext)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            loadingError = true
            //Log.e("TrafficSigns", "Failed to load catalog", e)
        } finally {
            isLoading = false
        }
    }

    val categories = TrafficSignCategory.entries

    val categoryCounts = remember(signs) {
        signs.groupingBy { it.category }.eachCount()
    }
    val categoryImages = remember(signs) {
        signs.groupBy { it.category }
            .mapValues { (_, categorySigns) ->
                categorySigns.first().imageResource
            }
    }


    val filteredSigns = remember(signs, searchQuery) {

        val query = searchQuery.trim()

        val regex = Regex(
            "\\b${Regex.escape(query)}\\b",
            RegexOption.IGNORE_CASE
        )

        signs.filter { sign ->
            query.isBlank() ||
                    sign.title.contains(query, ignoreCase = true) ||
                    sign.code.contains(query, ignoreCase = true) ||
                    regex.containsMatchIn(sign.meaning)
        }
    }

    Scaffold(
        containerColor = AdviceBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { paddingValues ->

        when {

            isLoading -> {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = AdvicePrimary
                    )
                }
            }

            loadingError -> {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    Text(
                        text = "Nije moguće učitati prometne znakove.",
                        color = AdvicePrimary,
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(16.dp))

                    Button(
                        onClick = {
                            retryCount++
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = AdvicePrimary
                        )
                    ) {
                        Text("Pokušaj ponovno")
                    }
                }
            }

            else -> {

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
                        span = { GridItemSpan(maxLineSpan) }
                    ) {

                        TrafficSignsTitle(
                            onFavoritesClick = onFavoritesClick,
                            onBack = onBack
                        )
                    }

                    item(
                        span = { GridItemSpan(maxLineSpan) }
                    ) {

                        TrafficSignsHeaderCard(
                            totalSigns = signs.size,
                            onQuizClick = onQuizClick
                        )
                    }

                    item(
                        span = { GridItemSpan(maxLineSpan) }
                    ) {

                        TrafficSignsSearchField(
                            searchQuery = searchQuery,
                            onSearchQueryChanged = {
                                searchQuery = it
                            }
                        )
                    }

                    if (searchQuery.isBlank()) {

                        item(
                            span = { GridItemSpan(maxLineSpan) }
                        ) {

                            Text(
                                text = "Kategorije znakova",
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold,
                                color = AdvicePrimary
                            )
                        }

                        items(
                            items = categories,
                            key = { it.prefix }
                        ) { category ->

                            TrafficSignCategoryCard(
                                category = category,
                                signsCount = categoryCounts[category] ?: 0,
                                imageResource = categoryImages[category].orEmpty(),
                                onClick = {
                                    onCategoryClick(category)
                                }
                            )
                        }

                    } else {

                        item(
                            span = { GridItemSpan(maxLineSpan) }
                        ) {

                            Text(
                                text = "Rezultati pretraživanja " +
                                        "(${filteredSigns.size})",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = AdvicePrimary
                            )
                        }

                        if (filteredSigns.isEmpty()) {

                            item(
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
        }
    }
}