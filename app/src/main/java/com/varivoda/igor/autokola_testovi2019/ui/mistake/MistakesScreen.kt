package com.varivoda.igor.autokola_testovi2019.ui.mistake

import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceBackground
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText


import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Dodaj importe za postojeće Advice boje.

private val MistakesRed = Color(0xFFEF4444)
private val MistakesGreen = Color(0xFF16A34A)
private val MistakesYellow = Color(0xFFFDE047)

@Composable
fun MistakesScreen(
    onBackClick: () -> Unit,
    uiState: MistakesUiState = MistakesUiState(),
    onPracticeClick: () -> Unit = {}
) {

    var selectedFilter by rememberSaveable {
        mutableStateOf(MistakesFilter.ALL)
    }

    val filteredQuestions = remember(
        uiState.questions,
        selectedFilter
    ) {
        when (selectedFilter) {

            MistakesFilter.ALL ->
                uiState.questions.sortedWith(
                    compareBy<MistakeQuestion> { it.testId }
                        .thenBy { it.ordinalNumber }
                )

            MistakesFilter.FREQUENT ->
                uiState.questions.sortedByDescending {
                    it.incorrectCount
                }

            MistakesFilter.RECENT ->
                uiState.questions.sortedByDescending {
                    it.lastAnsweredAt
                }
        }
    }

    Scaffold(
        containerColor = AdviceBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { paddingValues ->

        if (uiState.isLoading) {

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

        } else {

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement =
                    Arrangement.spacedBy(14.dp)
            ) {

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Natrag",
                                tint = AdvicePrimary
                            )
                        }

                        Text(
                            text = "Moje pogreške",
                            fontSize = 23.sp,
                            fontWeight = FontWeight.Bold,
                            color = AdvicePrimary,
                            modifier = Modifier.weight(1f)
                        )

                        Icon(
                            imageVector = Icons.Default.AssignmentLate,
                            contentDescription = null,
                            tint = AdvicePrimary,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                item {
                    MistakesHeaderCard(
                        wrongQuestions = uiState.questions.size,
                        onPracticeClick = onPracticeClick
                    )
                }

                item {
                    MistakesOverview(
                        wrongQuestions = uiState.questions.size,
                        correctedQuestions =
                            uiState.correctedQuestions
                    )
                }

                if (uiState.questions.isNotEmpty()) {

                    item {
                        MistakesTipCard()
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment =
                                Alignment.CenterVertically
                        ) {

                            Text(
                                text = "Pogrešna pitanja",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = AdvicePrimary,
                                modifier = Modifier.weight(1f)
                            )

                            Text(
                                text = "${filteredQuestions.size} pitanja",
                                fontSize = 13.sp,
                                color = AdviceSecondaryText
                            )
                        }
                    }

                    item {
                        MistakesFilterSelector(
                            selectedFilter = selectedFilter,
                            onFilterSelected = {
                                selectedFilter = it
                            }
                        )
                    }

                    items(
                        items = filteredQuestions,
                        key = { it.questionId }
                    ) { question ->

                        MistakeQuestionCard(
                            question = question
                        )
                    }

                } else {

                    item {
                        MistakesEmptyState(
                            hasCorrectedQuestions =
                                uiState.correctedQuestions > 0
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MistakesHeaderCard(
    wrongQuestions: Int,
    onPracticeClick: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = AdvicePrimary
        )
    ) {

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "PITANJA ZA PONAVLJANJE",
                        color = Color(0xFFCBD5E1),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        letterSpacing = 0.8.sp
                    )

                    Spacer(Modifier.height(6.dp))

                    Text(
                        text = wrongQuestions.toString(),
                        fontSize = 42.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Spacer(Modifier.height(6.dp))

                    Text(
                        text = if (wrongQuestions > 0) {
                            "Uči iz svojih pogrešaka i povećaj " +
                                    "šanse za prolazak ispita."
                        } else {
                            "Trenutno nemaš pitanja za ponavljanje."
                        },
                        fontSize = 13.sp,
                        color = Color(0xFFCBD5E1)
                    )
                }

                Spacer(Modifier.width(16.dp))

                Box(
                    modifier = Modifier
                        .size(68.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Color(0xFF304665)),
                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = Icons.Default.TrackChanges,
                        contentDescription = null,
                        tint = MistakesYellow,
                        modifier = Modifier.size(38.dp)
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            Button(
                onClick = onPracticeClick,
                enabled = wrongQuestions > 0,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MistakesYellow,
                    contentColor = AdvicePrimary,
                    disabledContainerColor = Color(0xFF304665),
                    disabledContentColor = Color(0xFF94A3B8)
                )
            ) {

                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = null
                )

                Spacer(Modifier.width(8.dp))

                Text(
                    text = "Vježbaj sve pogreške",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }
    }
}

@Composable
private fun MistakesOverview(
    wrongQuestions: Int,
    correctedQuestions: Int
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        MistakesMetricCard(
            modifier = Modifier.weight(1f),
            value = wrongQuestions,
            title = "Za ponavljanje",
            icon = Icons.Default.Cancel,
            iconColor = MistakesRed,
            iconBackground = Color(0xFFFEE2E2)
        )

        MistakesMetricCard(
            modifier = Modifier.weight(1f),
            value = correctedQuestions,
            title = "Ispravljene pogreške",
            icon = Icons.Default.CheckCircle,
            iconColor = MistakesGreen,
            iconBackground = Color(0xFFDCFCE7)
        )
    }
}

@Composable
private fun MistakesMetricCard(
    modifier: Modifier = Modifier,
    value: Int,
    title: String,
    icon: ImageVector,
    iconColor: Color,
    iconBackground: Color
) {

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconBackground),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(23.dp)
                )
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = value.toString(),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = AdvicePrimary
            )

            Text(
                text = title,
                fontSize = 12.sp,
                color = AdviceSecondaryText
            )
        }
    }
}

@Composable
private fun MistakesTipCard() {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFF6CE)
        )
    ) {

        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {

            Icon(
                imageVector = Icons.Default.Lightbulb,
                contentDescription = null,
                tint = Color(0xFFA16207),
                modifier = Modifier.size(26.dp)
            )

            Spacer(Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = "Svaka pogreška je prilika za učenje",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = AdvicePrimary
                )

                Spacer(Modifier.height(5.dp))

                Text(
                    text = "Točno odgovori na pitanje kako bi ga " +
                            "uklonio s popisa pogrešaka.",
                    fontSize = 13.sp,
                    color = AdviceSecondaryText
                )
            }
        }
    }
}

@Composable
private fun MistakesFilterSelector(
    selectedFilter: MistakesFilter,
    onFilterSelected: (MistakesFilter) -> Unit
) {

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        items(MistakesFilter.entries) { filter ->

            val selected = selectedFilter == filter

            Surface(
                modifier = Modifier.clickable {
                    onFilterSelected(filter)
                },
                shape = RoundedCornerShape(50),
                color = if (selected) {
                    AdvicePrimary
                } else {
                    Color.White
                }
            ) {

                Text(
                    text = filter.title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (selected) {
                        Color.White
                    } else {
                        AdvicePrimary
                    },
                    modifier = Modifier.padding(
                        horizontal = 14.dp,
                        vertical = 10.dp
                    )
                )
            }
        }
    }
}

@Composable
private fun MistakeQuestionCard(
    question: MistakeQuestion
) {

    var expanded by rememberSaveable(question.questionId) {
        mutableStateOf(false)
    }

    val context = LocalContext.current

    val imageId = remember(question.imageResource, context) {

        if (
            question.imageResource.isBlank() ||
            question.imageResource == "null"
        ) {
            0
        } else {
            context.resources.getIdentifier(
                question.imageResource,
                "drawable",
                context.packageName
            )
        }
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Test ${question.testId} · " +
                            "Pitanje ${question.ordinalNumber}",
                    fontSize = 11.sp,
                    color = AdviceSecondaryText,
                    modifier = Modifier.weight(1f)
                )

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(Color(0xFFFEE2E2))
                        .padding(
                            horizontal = 9.dp,
                            vertical = 5.dp
                        )
                ) {

                    Text(
                        text = "${question.incorrectCount}× pogrešno",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFFB91C1C)
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = question.questionText,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = AdvicePrimary
            )

            if (imageId != 0) {

                Spacer(Modifier.height(12.dp))

                Image(
                    painter = painterResource(imageId),
                    contentDescription = "Slika pitanja",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 200.dp)
                        .clip(RoundedCornerShape(10.dp))
                )
            }

            AnimatedVisibility(visible = expanded) {

                Column {

                    Spacer(Modifier.height(14.dp))

                    CorrectAnswersCard(
                        answers = question.correctAnswers
                    )
                }
            }

            Spacer(Modifier.height(14.dp))

            HorizontalDivider(
                color = Color(0xFFE2E8F0)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        expanded = !expanded
                    }
                    .padding(top = 12.dp, bottom = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = if (expanded) {
                        Icons.Default.VisibilityOff
                    } else {
                        Icons.Default.Visibility
                    },
                    contentDescription = null,
                    tint = AdviceSecondaryText,
                    modifier = Modifier.size(18.dp)
                )

                Spacer(Modifier.width(8.dp))

                Text(
                    text = if (expanded) {
                        "Sakrij odgovor"
                    } else {
                        "Prikaži odgovor"
                    },
                    color = AdvicePrimary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = if (expanded) {
                        Icons.Default.KeyboardArrowUp
                    } else {
                        Icons.Default.KeyboardArrowDown
                    },
                    contentDescription = null,
                    tint = AdviceSecondaryText
                )
            }
        }
    }
}

@Composable
private fun CorrectAnswersCard(
    answers: List<String>
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFDCFCE7))
            .padding(14.dp)
    ) {

        Text(
            text = if (answers.size == 1) {
                "TOČAN ODGOVOR"
            } else {
                "TOČNI ODGOVORI"
            },
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF166534)
        )

        Spacer(Modifier.height(10.dp))

        answers.forEach { answer ->

            Row(
                verticalAlignment = Alignment.Top
            ) {

                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = MistakesGreen,
                    modifier = Modifier.size(17.dp)
                )

                Spacer(Modifier.width(8.dp))

                Text(
                    text = answer,
                    fontSize = 13.sp,
                    color = Color(0xFF166534)
                )
            }

            Spacer(Modifier.height(6.dp))
        }
    }
}

@Composable
private fun MistakesEmptyState(
    hasCorrectedQuestions: Boolean
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Box(
                modifier = Modifier
                    .size(76.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color(0xFFDCFCE7)),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = MistakesGreen,
                    modifier = Modifier.size(42.dp)
                )
            }

            Spacer(Modifier.height(18.dp))

            Text(
                text = if (hasCorrectedQuestions) {
                    "Bravo! Nemaš više pogrešaka"
                } else {
                    "Još nemaš pogrešaka"
                },
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = AdvicePrimary,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = if (hasCorrectedQuestions) {
                    "Uspješno si ispravio sva pitanja " +
                            "na kojima si prethodno griješio."
                } else {
                    "Pitanja na koja pogrešno odgovoriš " +
                            "tijekom rješavanja testova " +
                            "automatski će se pojaviti ovdje."
                },
                fontSize = 14.sp,
                color = AdviceSecondaryText,
                textAlign = TextAlign.Center
            )
        }
    }
}