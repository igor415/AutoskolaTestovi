package com.varivoda.igor.autokola_testovi2019.ui.statistics


import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceBackground
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceText
import com.varivoda.igor.autokola_testovi2019.ui.shared.AnimatedStatisticsProgress
import com.varivoda.igor.autokola_testovi2019.ui.shared.ScreenTopBar

private val StatisticsYellow = Color(0xFFFDE047)
private val StatisticsGreen = Color(0xFF22C55E)
private val StatisticsRed = Color(0xFFEF4444)
private val StatisticsOrange = Color(0xFFD97706)
private val StatisticsBlue = Color(0xFF2563EB)
private val StatisticsPurple = Color(0xFF9333EA)
private val StatisticsGray = Color(0xFFE2E8F0)

@Composable
fun StatisticsScreen(
    onBackClick: () -> Unit,
    uiState: StatisticsUiState = StatisticsUiState(),
    onPracticeWrongQuestions: () -> Unit = {},
    onTestClick: (Int) -> Unit = {},
    onResetStatistics: () -> Unit = {}
) {

    var showResetDialog by rememberSaveable {
        mutableStateOf(false)
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),

        containerColor = AdviceBackground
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
                    Arrangement.spacedBy(16.dp)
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
                            text = "Moja statistika",
                            fontSize = 23.sp,
                            fontWeight = FontWeight.Bold,
                            color = AdvicePrimary,
                            modifier = Modifier.weight(1f)
                        )

                        //Spacer(Modifier.weight(1f))

                        Icon(
                            imageVector = Icons.Default.BarChart,
                            contentDescription = null,
                            tint = AdvicePrimary,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                item {
                    LearningProgressCard(
                        masteredQuestions =
                            uiState.masteredQuestions,

                        totalQuestions =
                            uiState.totalQuestions
                    )
                }

                item {
                    StatisticsOverview(
                        completedTests =
                            uiState.completedTests,

                        passedTests =
                            uiState.passedTests,

                        accuracy =
                            uiState.accuracy,

                        learningTime =
                            uiState.learningTime
                    )
                }

                item {
                    StatisticsSectionTitle(
                        "Pregled znanja"
                    )
                }

                item {
                    KnowledgeOverviewCard(
                        mastered =
                            uiState.masteredQuestions,

                        learning =
                            uiState.learningQuestions,

                        needsPractice =
                            uiState.wrongQuestions,

                        unanswered =
                            uiState.unansweredQuestions
                    )
                }

                item {
                    StatisticsSectionTitle(
                        "Aktivnost učenja"
                    )
                }

                item {
                    LearningActivityCard(
                        uiState = uiState
                    )
                }

                if (uiState.wrongQuestions > 0) {
                    item {
                        LearningRecommendationCard(
                            wrongQuestions =
                                uiState.wrongQuestions,

                            onClick =
                                onPracticeWrongQuestions
                        )
                    }
                }

                item {
                    StatisticsSectionTitle(
                        "Uspješnost po testovima"
                    )
                }

                item {
                    TestPerformanceCard(
                        results = uiState.testResults,
                        onTestClick = onTestClick
                    )
                }

                item {
                    StatisticsSectionTitle(
                        "Posljednji pokušaji"
                    )
                }

                item {

                    if (uiState.recentAttempts.isEmpty()) {

                        StatisticsCard {

                            Icon(
                                imageVector =
                                    Icons.Default.Assignment,

                                contentDescription = null,
                                tint = AdviceSecondaryText,

                                modifier = Modifier
                                    .size(36.dp)
                                    .align(
                                        Alignment.CenterHorizontally
                                    )
                            )

                            Spacer(Modifier.height(12.dp))

                            Text(
                                text = "Još nema riješenih testova.",
                                color = AdvicePrimary,
                                fontWeight = FontWeight.Medium,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth()
                            )

                            Spacer(Modifier.height(6.dp))

                            Text(
                                text = "Riješi svoj prvi test i " +
                                        "prati svoj napredak.",
                                color = AdviceSecondaryText,
                                fontSize = 13.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                    } else {

                        RecentAttemptsCard(
                            attempts =
                                uiState.recentAttempts
                        )
                    }
                }


            }
        }
    }


}

// ------------------------------------------------
// ZAJEDNIČKE KOMPONENTE
// ------------------------------------------------

@Composable
fun StatisticsSectionTitle(
    title: String
) {
    Text(
        text = title,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = AdvicePrimary
    )
}

@Composable
fun StatisticsCard(
    modifier: Modifier = Modifier,
    backgroundColor: Color = Color.White,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = backgroundColor
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            content = content
        )
    }
}


// ------------------------------------------------
// NAPREDAK UČENJA
// ------------------------------------------------

@Composable
fun LearningProgressCard(
    masteredQuestions: Int,
    totalQuestions: Int
) {
    val progress = if (totalQuestions > 0) {
        (masteredQuestions.toFloat() / totalQuestions)
            .coerceIn(0f, 1f)
    } else {
        0f
    }

    StatisticsCard(
        backgroundColor = AdvicePrimary
    ) {

        Text(
            text = "TVOJ NAPREDAK",
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFFCBD5E1),
            letterSpacing = 1.sp
        )

        Spacer(Modifier.height(18.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            val animatedProgress = remember {
                Animatable(0f)
            }

            LaunchedEffect(progress) {
                animatedProgress.animateTo(
                    targetValue = progress.coerceIn(0f, 1f),
                    animationSpec = tween(
                        durationMillis = 1200,
                        easing = FastOutSlowInEasing
                    )
                )
            }

            Box(
                modifier = Modifier.size(116.dp),
                contentAlignment = Alignment.Center
            ) {

                Canvas(
                    modifier = Modifier.fillMaxSize()
                ) {
                    val strokeWidth = 10.dp.toPx()

                    val arcSize = Size(
                        size.width - strokeWidth,
                        size.height - strokeWidth
                    )

                    val arcOffset = Offset(
                        strokeWidth / 2,
                        strokeWidth / 2
                    )

                    drawArc(
                        color = Color(0xFF304665),
                        startAngle = -90f,
                        sweepAngle = 360f,
                        useCenter = false,
                        topLeft = arcOffset,
                        size = arcSize,
                        style = Stroke(
                            width = strokeWidth,
                            cap = StrokeCap.Round
                        )
                    )

                    drawArc(
                        color = StatisticsYellow,
                        startAngle = -90f,
                        sweepAngle = animatedProgress.value * 360f,                        useCenter = false,
                        topLeft = arcOffset,
                        size = arcSize,
                        style = Stroke(
                            width = strokeWidth,
                            cap = StrokeCap.Round
                        )
                    )
                }

                Column(
                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "${(animatedProgress.value * 100).toInt()}%",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Text(
                        text = "Savladano",
                        fontSize = 11.sp,
                        color = Color(0xFFCBD5E1)
                    )
                }
            }

            Spacer(Modifier.width(18.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = when {
                        progress >= 1f ->
                            "Bravo, uspio si!"

                        progress >= 0.7f ->
                            "Na dobrom si putu!"

                        progress >= 0.3f ->
                            "Samo tako nastavi!"

                        else ->
                            "Krenimo s učenjem!"
                    },
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    text = "Savladao si $masteredQuestions " +
                            "od ukupno $totalQuestions pitanja.",
                    fontSize = 13.sp,
                    color = Color(0xFFCBD5E1),
                    lineHeight = 19.sp
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    text = "Još ${
                        (totalQuestions - masteredQuestions)
                            .coerceAtLeast(0)
                    } pitanja do cilja.",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = StatisticsYellow
                )
            }
        }
    }
}


// ------------------------------------------------
// ČETIRI KARTICE STATISTIKE
// ------------------------------------------------

@Composable
fun StatisticsOverview(
    completedTests: Int,
    passedTests: Int,
    accuracy: Int,
    learningTime: String
) {

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            StatisticsMetricCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.Assignment,
                value = completedTests.toString(),
                label = "Riješena testa",
                iconColor = StatisticsBlue,
                iconBackground = Color(0xFFE8F0FF)
            )

            StatisticsMetricCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.EmojiEvents,
                value = passedTests.toString(),
                label = "Položenih testova",
                iconColor = Color(0xFF16A34A),
                iconBackground = Color(0xFFE8F5EC)
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            StatisticsMetricCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.TrackChanges,
                value = "$accuracy%",
                label = "Točnost odgovora",
                iconColor = StatisticsPurple,
                iconBackground = Color(0xFFF3E8FF)
            )

            StatisticsMetricCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.Schedule,
                value = learningTime,
                label = "Vrijeme učenja",
                iconColor = StatisticsOrange,
                iconBackground = Color(0xFFFFF3D6)
            )
        }
    }
}

@Composable
fun StatisticsMetricCard(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    value: String,
    label: String,
    iconColor: Color,
    iconBackground: Color
) {

    StatisticsCard(
        modifier = modifier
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
            text = value,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = AdvicePrimary
        )

        Spacer(Modifier.height(4.dp))

        Text(
            text = label,
            fontSize = 12.sp,
            color = AdviceSecondaryText
        )
    }
}


// ------------------------------------------------
// PREGLED ZNANJA
// ------------------------------------------------

@Composable
fun KnowledgeOverviewCard(
    mastered: Int,
    learning: Int,
    needsPractice: Int,
    unanswered: Int
) {

    val total = mastered + learning +
            needsPractice + unanswered

    StatisticsCard {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(StatisticsGray)
        ) {

            if (total > 0) {

                if (mastered > 0) {
                    Box(
                        modifier = Modifier
                            .weight(mastered.toFloat())
                            .fillMaxHeight()
                            .background(StatisticsGreen)
                    )
                }

                if (learning > 0) {
                    Box(
                        modifier = Modifier
                            .weight(learning.toFloat())
                            .fillMaxHeight()
                            .background(StatisticsYellow)
                    )
                }

                if (needsPractice > 0) {
                    Box(
                        modifier = Modifier
                            .weight(needsPractice.toFloat())
                            .fillMaxHeight()
                            .background(StatisticsRed)
                    )
                }

                if (unanswered > 0) {
                    Box(
                        modifier = Modifier
                            .weight(unanswered.toFloat())
                            .fillMaxHeight()
                            .background(StatisticsGray)
                    )
                }
            }
        }

        Spacer(Modifier.height(18.dp))

        KnowledgeLegendItem(
            "Savladana pitanja",
            mastered,
            StatisticsGreen
        )

        Spacer(Modifier.height(12.dp))

        KnowledgeLegendItem(
            "Potrebno ponoviti",
            needsPractice,
            StatisticsRed
        )

        Spacer(Modifier.height(12.dp))

        KnowledgeLegendItem(
            "Neodgovorena pitanja",
            unanswered,
            StatisticsGray
        )
    }
}

@Composable
fun KnowledgeLegendItem(
    title: String,
    count: Int,
    color: Color
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(11.dp)
                .clip(RoundedCornerShape(50))
                .background(color)
        )

        Spacer(Modifier.width(10.dp))

        Text(
            text = title,
            fontSize = 14.sp,
            color = AdviceText,
            modifier = Modifier.weight(1f)
        )

        Text(
            text = count.toString(),
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = AdvicePrimary
        )
    }
}


// ------------------------------------------------
// AKTIVNOST UČENJA
// ------------------------------------------------


@Composable
fun PeriodSelector(
    title: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(9.dp))
            .background(
                if (selected) AdvicePrimary
                else Color.Transparent
            )
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = title,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = if (selected) {
                Color.White
            } else {
                AdviceSecondaryText
            }
        )
    }
}

@Composable
fun ActivityBarChart(
    values: List<Int>,
    labels: List<String>
) {

    val maxValue = (values.maxOrNull() ?: 1)
        .coerceAtLeast(1)

    val highlightedIndex = values.indexOf(maxValue)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(125.dp)
    ) {

        Canvas(
            modifier = Modifier.fillMaxSize()
        ) {

            repeat(5) { index ->

                val y = size.height / 4f * index

                drawLine(
                    color = StatisticsGray,
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = 1.dp.toPx()
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.Bottom
        ) {

            values.forEachIndexed { index, value ->

                val fraction =
                    value.toFloat() / maxValue

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.BottomCenter
                ) {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.7f)
                            .height(
                                (125f * fraction)
                                    .coerceAtLeast(0f).dp
                            )
                            .clip(
                                RoundedCornerShape(
                                    topStart = 6.dp,
                                    topEnd = 6.dp
                                )
                            )
                            .background(
                                if (index == highlightedIndex) {
                                    StatisticsYellow
                                } else {
                                    AdvicePrimary
                                }
                            )
                    )
                }
            }
        }
    }

    Spacer(Modifier.height(8.dp))

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        labels.forEach { label ->

            Text(
                text = label,
                modifier = Modifier.weight(1f),
                fontSize = 10.sp,
                color = AdviceSecondaryText,
                textAlign = TextAlign.Center
            )
        }
    }
}


// ------------------------------------------------
// PREPORUKA ZA UČENJE
// ------------------------------------------------

@Composable
private fun LearningRecommendationCard(
    wrongQuestions: Int,
    onClick: () -> Unit
) {

    if (wrongQuestions <= 0) return

    StatisticsCard(
        backgroundColor = Color(0xFFFFF6CE)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Default.Lightbulb,
                contentDescription = null,
                tint = Color(0xFFA16207),
                modifier = Modifier.size(26.dp)
            )

            Spacer(Modifier.width(10.dp))

            Text(
                text = "Preporuka za tebe",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = AdvicePrimary
            )
        }

        Spacer(Modifier.height(12.dp))

        Text(
            text = "Imaš $wrongQuestions pitanja na koja si " +
                    "posljednji put pogrešno odgovorio. " +
                    "Ponovi ih i poboljšaj svoje znanje.",
            fontSize = 14.sp,
            lineHeight = 21.sp,
            color = Color(0xFF475569)
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = onClick,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AdvicePrimary
            )
        ) {

            Icon(
                imageVector = Icons.Default.PlayArrow,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )

            Spacer(Modifier.width(6.dp))

            Text(
                text = "Vježbaj pogrešna pitanja",
                fontWeight = FontWeight.Medium
            )
        }
    }
}


// ------------------------------------------------
// USPJEŠNOST PO TESTOVIMA
// ------------------------------------------------

@Composable
private fun TestPerformanceCard(
    results: List<Int?>,
    onTestClick: (Int) -> Unit
) {

    StatisticsCard {

        Text(
            text = "Najbolji ostvareni rezultat",
            fontSize = 12.sp,
            color = AdviceSecondaryText
        )

        Spacer(Modifier.height(16.dp))

        results.forEachIndexed { index, result ->

            TestPerformanceItem(
                testId = index + 1,
                result = result,
                onClick = {
                    onTestClick(index + 1)
                }
            )

            if (index < results.lastIndex) {

                Spacer(Modifier.height(12.dp))

                HorizontalDivider(
                    color = Color(0xFFF1F5F9)
                )

                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun TestPerformanceItem(
    testId: Int,
    result: Int?,
    onClick: () -> Unit
) {

    val resultColor = when {
        result == null -> Color(0xFF94A3B8)
        result >= 90 -> Color(0xFF16A34A)
        result >= 80 -> StatisticsOrange
        else -> StatisticsRed
    }

    val iconBackground = when {
        result == null -> Color(0xFFF1F5F9)
        result >= 90 -> Color(0xFFE8F5EC)
        else -> Color(0xFFFFF3D6)
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(iconBackground),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = if (
                    result != null && result >= 90
                ) {
                    Icons.Default.CheckCircle
                } else {
                    Icons.Default.Assignment
                },
                contentDescription = null,
                tint = resultColor,
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Test $testId",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = AdviceText,
                    modifier = Modifier.weight(1f)
                )

                Text(
                    text = result?.let { "$it%" }
                        ?: "Nije riješen",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = resultColor
                )
            }

            Spacer(Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFFE9EDF2))
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth(
                            ((result ?: 0) / 100f)
                                .coerceIn(0f, 1f)
                        )
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(20.dp))
                        .background(resultColor)
                )
            }
        }

        Spacer(Modifier.width(8.dp))

        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = null,
            tint = Color(0xFF94A3B8)
        )
    }
}


// ------------------------------------------------
// POSLJEDNJI POKUŠAJI
// ------------------------------------------------



@Composable
private fun RecentAttemptsCard(
    attempts: List<TestAttempt>
) {

    StatisticsCard {

        attempts.forEachIndexed { index, attempt ->

            RecentAttemptItem(attempt)

            if (index < attempts.lastIndex) {

                Spacer(Modifier.height(12.dp))

                HorizontalDivider(
                    color = Color(0xFFF1F5F9)
                )

                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun RecentAttemptItem(
    attempt: TestAttempt
) {

    val statusColor = if (attempt.passed) {
        Color(0xFF16A34A)
    } else {
        Color(0xFFDC2626)
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(
                    if (attempt.passed) {
                        Color(0xFFE8F5EC)
                    } else {
                        Color(0xFFFEE2E2)
                    }
                ),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = if (attempt.passed) {
                    Icons.Default.Check
                } else {
                    Icons.Default.Close
                },
                contentDescription = null,
                tint = statusColor
            )
        }

        Spacer(Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = "Test ${attempt.testId}",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = AdviceText
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = attempt.date,
                fontSize = 12.sp,
                color = AdviceSecondaryText
            )
        }

        Column(
            horizontalAlignment = Alignment.End
        ) {

            Text(
                text = "${attempt.percentage}%",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = AdvicePrimary
            )

            Text(
                text = if (attempt.passed) {
                    "Položen"
                } else {
                    "Nije položen"
                },
                fontSize = 11.sp,
                color = statusColor
            )
        }
    }
}