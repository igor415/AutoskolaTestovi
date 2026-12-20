package com.varivoda.igor.autokola_testovi2019.ui.crossroads


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

val ListBackground = Color(0xFFF4F6F9)
val ListPrimary = Color(0xFF0C2345)
val ListSecondary = Color(0xFF64748B)
val ListGreen = Color(0xFF16A34A)
val ListRed = Color(0xFFDC2626)
val ListOrange = Color(0xFFD97706)

enum class CrossroadsFilter(val title: String) {
    ALL("Sva"),
    WRONG("Pogreške"),
    MASTERED("Savladana")
}

@Composable
fun CrossroadsListScreen(
    uiState: CrossroadsUiState,
    onBackClick: () -> Unit,
    onQuestionClick: (Int) -> Unit,
    onRetryClick: () -> Unit
) {

    var selectedFilter by rememberSaveable {
        mutableStateOf(CrossroadsFilter.ALL)
    }

    val filteredQuestions = remember(
        uiState.questions,
        selectedFilter
    ) {

        when (selectedFilter) {

            CrossroadsFilter.ALL ->
                uiState.questions

            CrossroadsFilter.WRONG ->
                uiState.questions.filter { it.isWrong }

            CrossroadsFilter.MASTERED ->
                uiState.questions.filter { it.isMastered }
        }
    }

    val questionNumbers = remember(uiState.questions) {

        uiState.questions.mapIndexed { index, question ->
            question.id to index + 1
        }.toMap()
    }

    val gridState = rememberLazyGridState()

    Scaffold(
        containerColor = ListBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { paddingValues ->

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 155.dp),
            state = gridState,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item(span = { GridItemSpan(maxLineSpan) }) {

                CrossroadsListTitle(
                    onBackClick = onBackClick
                )
            }

            when {

                uiState.isLoading -> {

                    item(span = {
                        GridItemSpan(maxLineSpan)
                    }) {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(250.dp),
                            contentAlignment = Alignment.Center
                        ) {

                            CircularProgressIndicator(
                                color = ListPrimary
                            )
                        }
                    }
                }

                uiState.errorMessage != null -> {

                    item(span = {
                        GridItemSpan(maxLineSpan)
                    }) {

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment =
                                Alignment.CenterHorizontally,
                            verticalArrangement =
                                Arrangement.spacedBy(12.dp)
                        ) {

                            Text(
                                text = uiState.errorMessage,
                                color = ListRed
                            )

                            Button(onClick = onRetryClick) {
                                Text("Pokušaj ponovno")
                            }
                        }
                    }
                }

                else -> {

                    item(span = {
                        GridItemSpan(maxLineSpan)
                    }) {

                        CrossroadsFilterRow(
                            selectedFilter = selectedFilter,
                            onFilterSelected = {
                                selectedFilter = it
                            }
                        )
                    }

                    item(span = {
                        GridItemSpan(maxLineSpan)
                    }) {

                        Text(
                            text = "Broj raskrižja: " +
                                    filteredQuestions.size,
                            color = ListSecondary,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    if (filteredQuestions.isEmpty()) {

                        item(span = {
                            GridItemSpan(maxLineSpan)
                        }) {

                            CrossroadsEmptyState(
                                filter = selectedFilter
                            )
                        }

                    } else {

                        items(
                            items = filteredQuestions,
                            key = { it.id }
                        ) { question ->

                            CrossroadGridCard(
                                question = question,
                                number = questionNumbers[
                                    question.id
                                ] ?: 0,
                                onClick = {
                                    onQuestionClick(question.id)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CrossroadsListTitle(
    onBackClick: () -> Unit
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        IconButton(onClick = onBackClick) {

            Icon(
                imageVector =
                    Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Natrag",
                tint = ListPrimary
            )
        }

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = "Sva raskrižja",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = ListPrimary
            )

            Text(
                text = "Odaberi raskrižje za vježbanje",
                fontSize = 13.sp,
                color = ListSecondary
            )
        }
    }
}

@Composable
private fun CrossroadsFilterRow(
    selectedFilter: CrossroadsFilter,
    onFilterSelected: (CrossroadsFilter) -> Unit
) {

    val filters = CrossroadsFilter.entries

    SingleChoiceSegmentedButtonRow(
        modifier = Modifier.fillMaxWidth()
    ) {

        filters.forEachIndexed { index, filter ->

            SegmentedButton(
                selected = selectedFilter == filter,

                onClick = {
                    onFilterSelected(filter)
                },

                shape = SegmentedButtonDefaults.itemShape(
                    index = index,
                    count = filters.size
                ),

                colors = SegmentedButtonDefaults.colors(
                    activeContainerColor = ListPrimary,
                    activeContentColor = Color.White,
                    activeBorderColor = ListPrimary,
                    inactiveContainerColor = Color.White,
                    inactiveContentColor = ListSecondary,
                    inactiveBorderColor = Color(0xFFE2E8F0)
                ),

                icon = {}
            ) {

                Text(
                    text = filter.title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}