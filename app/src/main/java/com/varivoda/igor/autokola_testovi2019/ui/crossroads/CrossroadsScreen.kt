package com.varivoda.igor.autokola_testovi2019.ui.crossroads

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

val CrossroadsBackground = Color(0xFFF4F6F9)
val CrossroadsPrimary = Color(0xFF0C2345)
val CrossroadsYellow = Color(0xFFFDE047)
val CrossroadsSecondary = Color(0xFF64748B)
val CrossroadsGreen = Color(0xFF16A34A)
val CrossroadsRed = Color(0xFFDC2626)


@Composable
fun CrossroadsScreen(
    uiState: CrossroadsUiState,
    onBackClick: () -> Unit,
    onStartPracticeClick: () -> Unit,
    onAllCrossroadsClick: () -> Unit,
    onQuickQuizClick: () -> Unit,
    onMistakesClick: () -> Unit,
    onRulesClick: () -> Unit,
    onRetryClick: () -> Unit
) {

    Scaffold(
        containerColor = CrossroadsBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            item {
                CrossroadsTitle(onBackClick)
            }

            when {

                uiState.isLoading -> {

                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(250.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                color = CrossroadsPrimary
                            )
                        }
                    }
                }

                uiState.errorMessage != null -> {

                    item {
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
                                color = CrossroadsRed
                            )

                            Button(onClick = onRetryClick) {
                                Text("Pokušaj ponovno")
                            }
                        }
                    }
                }

                else -> {

                    item {
                        CrossroadsProgressCard(
                            uiState = uiState,
                            onClick = onStartPracticeClick
                        )
                    }

                    item {
                        CrossroadsStatisticsRow(uiState)
                    }

                    item {
                        Text(
                            text = "Načini vježbanja",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = CrossroadsPrimary,
                            modifier = Modifier.padding(top = 6.dp)
                        )
                    }

                    item {
                        CrossroadsMenuCard(
                            title = "Sva raskrižja",
                            description =
                                "Pregledaj i vježbaj sva pitanja",
                            icon = Icons.Outlined.Layers,
                            iconColor = Color(0xFF2563EB),
                            iconBackground = Color(0xFFDBEAFE),
                            enabled = uiState.totalQuestions > 0,
                            onClick = onAllCrossroadsClick
                        )
                    }

                    item {
                        CrossroadsMenuCard(
                            title = "Brzi kviz",
                            description =
                                "Do 10 nasumičnih raskrižja",
                            icon = Icons.Outlined.Bolt,
                            iconColor = Color(0xFF7C3AED),
                            iconBackground = Color(0xFFEDE9FE),
                            enabled = uiState.totalQuestions > 0,
                            onClick = onQuickQuizClick
                        )
                    }

                    item {
                        CrossroadsMenuCard(
                            title = "Moje pogreške",
                            description = if (
                                uiState.wrongQuestions > 0
                            ) {
                                "Za ponavljanje: ${uiState.wrongQuestions}"
                            } else {
                                "Trenutno nema pogrešaka"
                            },
                            icon = Icons.Outlined.ErrorOutline,
                            iconColor = CrossroadsRed,
                            iconBackground = Color(0xFFFEE2E2),
                            enabled = uiState.wrongQuestions > 0,
                            onClick = onMistakesClick
                        )
                    }

                    item {
                        CrossroadsMenuCard(
                            title = "Pravila prednosti prolaska",
                            description =
                                "Ponovi najvažnija prometna pravila",
                            icon = Icons.Outlined.MenuBook,
                            iconColor = Color(0xFFD97706),
                            iconBackground = Color(0xFFFEF3C7),
                            enabled = true,
                            onClick = onRulesClick
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CrossroadsTitle(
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
                tint = CrossroadsPrimary
            )
        }

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = "Raskrižja",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = CrossroadsPrimary
            )

            Text(
                text = "Savladaj pravila prednosti prolaska",
                fontSize = 13.sp,
                color = CrossroadsSecondary
            )
        }
    }
}