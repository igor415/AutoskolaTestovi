package com.varivoda.igor.autokola_testovi2019.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    uiState: HomeUiState = HomeUiState(),
    onTestsClick: () -> Unit = {},
    onTrafficSignsClick: () -> Unit = {},
    onMistakesClick: () -> Unit = {},
    onCrossroadsClick: () -> Unit = {},
    onStatisticsClick: () -> Unit = {},
    onAdviceClick: () -> Unit = {},
    onDailyQuestionClick: (Int) -> Unit = {},
    onFirstAidClick: () -> Unit,
) {

    val menuItems = listOf(

        HomeMenuItem(
            id = "tests",
            title = "Ispitni testovi",
            description = "${uiState.totalTests} testova",
            icon = Icons.Outlined.Assignment,
            iconColor = Color(0xFF2563EB),
            iconBackground = Color(0xFFDBEAFE),
            onClick = onTestsClick
        ),

        HomeMenuItem(
            id = "traffic_signs",
            title = "Prometni znakovi",
            description = "Uči i prepoznaj",
            icon = Icons.Outlined.WarningAmber,
            iconColor = Color(0xFFD97706),
            iconBackground = Color(0xFFFEF3C7),
            onClick = onTrafficSignsClick
        ),

        HomeMenuItem(
            id = "mistakes",
            title = "Moje pogreške",
            description = "${uiState.wrongQuestions} za ponavljanje",
            icon = Icons.Outlined.Cancel,
            iconColor = Color(0xFFDC2626),
            iconBackground = Color(0xFFFEE2E2),
            onClick = onMistakesClick
        ),

        HomeMenuItem(
            id = "crossroads",
            title = "Raskrižja",
            description = "Prednost prolaska",
            icon = Icons.Outlined.Signpost,
            iconColor = Color(0xFF9333EA),
            iconBackground = Color(0xFFF3E8FF),
            onClick = onCrossroadsClick
        ),

        HomeMenuItem(
            id = "statistics",
            title = "Statistika",
            description = "Prati svoj napredak",
            icon = Icons.Outlined.TrendingUp,
            iconColor = Color(0xFF16A34A),
            iconBackground = Color(0xFFDCFCE7),
            onClick = onStatisticsClick
        ),

        HomeMenuItem(
            id = "advice",
            title = "Savjeti",
            description = "${uiState.totalAdvice} korisnih savjeta",
            icon = Icons.Outlined.Lightbulb,
            iconColor = Color(0xFFCA8A04),
            iconBackground = Color(0xFFFEF9C3),
            onClick = onAdviceClick
        )
    )
    val gridState = rememberLazyGridState()

    LaunchedEffect(Unit) {
        gridState.scrollToItem(0)
    }

    Scaffold(
        containerColor = HomeBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { paddingValues ->

        LazyVerticalGrid(
            state = gridState,
            columns = GridCells.Adaptive(minSize = 155.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item(
                key = "header",
                span = { GridItemSpan(maxLineSpan) }
            ) {

                HomeHeader(
                )
            }

            item(
                key = "progress",
                span = { GridItemSpan(maxLineSpan) }
            ) {

                HomeProgressCard(
                    uiState = uiState,
                    onStartTestClick = onTestsClick
                )
            }

            items(
                items = menuItems,
                key = { it.id }
            ) { menuItem ->

                HomeMenuCard(
                    item = menuItem
                )
            }

            item(
                span = { GridItemSpan(maxLineSpan) }
            ) {
                HomeFirstAidCard(
                    onClick = onFirstAidClick
                )
            }

            uiState.dailyQuestion?.let { question ->

                item(
                    key = "daily_question",
                    span = { GridItemSpan(maxLineSpan) }
                ) {



                    HomeDailyQuestionCard(
                        question = question,
                        onClick = {
                            onDailyQuestionClick(question.id)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeFirstAidCard(
    onClick: () -> Unit
) {

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(
                        color = Color(0xFFFEE2E2),
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Outlined.MedicalServices,
                    contentDescription = null,
                    tint = Color(0xFFDC2626),
                    modifier = Modifier.size(28.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {

                Text(
                    text = "Prva pomoć",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = HomePrimary
                )

                Text(
                    text = "Ispitna pitanja, postupci i kviz znanja",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF64748B)
                )
            }

            Icon(
                imageVector = Icons.Outlined.ChevronRight,
                contentDescription = null,
                tint = Color(0xFF94A3B8)
            )
        }
    }
}