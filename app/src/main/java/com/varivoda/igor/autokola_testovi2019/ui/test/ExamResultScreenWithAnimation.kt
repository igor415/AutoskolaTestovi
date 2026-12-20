package com.varivoda.igor.autokola_testovi2019.ui.test


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.R
import com.varivoda.igor.autokola_testovi2019.ui.shared.*
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import kotlin.math.roundToInt
import kotlin.random.Random

@Composable
fun ExamResultScreenWithAnimation(
    uiState: TestUiState,
    onCloseClick: () -> Unit
) {

    val resultColor = if (uiState.isPassed) {
        ExamGreen
    } else {
        ExamRed
    }

    val resultAnimation = remember {
        Animatable(0f)
    }

    val trophyScale = remember(uiState.isPassed) {
        Animatable(
            if (uiState.isPassed) 0.4f else 1f
        )
    }

    LaunchedEffect(Unit) {
        resultAnimation.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = 1400,
                easing = FastOutSlowInEasing
            )
        )
    }

    LaunchedEffect(uiState.isPassed) {
        if (uiState.isPassed) {
            trophyScale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMediumLow
                )
            )
        }
    }

    val animatedPercentage = (
            uiState.percentage * resultAnimation.value
            ).roundToInt()

    val animatedCorrectCount = (
            uiState.correctCount * resultAnimation.value
            ).roundToInt()

    val animatedIncorrectCount = (
            uiState.incorrectCount * resultAnimation.value
            ).roundToInt()

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            ExamTitle(
                title = "Rezultat ispita",
                onCloseClick = onCloseClick
            )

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
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    // ANIMIRANI TROFEJ

                    Box(
                        modifier = Modifier
                            .size(88.dp)
                            .graphicsLayer {
                                scaleX = trophyScale.value
                                scaleY = trophyScale.value
                            }
                            .clip(CircleShape)
                            .background(
                                if (uiState.isPassed)
                                    Color(0xFFFEF3C7)
                                else
                                    ExamRedLight
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (uiState.isPassed)
                                Icons.Default.EmojiEvents
                            else
                                Icons.Default.Cancel,
                            contentDescription = null,
                            tint = if (uiState.isPassed)
                                Color(0xFFD97706)
                            else
                                ExamRed,
                            modifier = Modifier.size(48.dp)
                        )
                    }

                    Text(
                        text = if (uiState.isPassed)
                            "Ispit je položen!"
                        else
                            "Ispit nije položen",
                        color = resultColor,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = if (uiState.isPassed)
                            "Čestitamo! Odlično si savladao prometne propise."
                        else
                            "Nastavi vježbati i pokušaj ponovno.",
                        color = AdviceSecondaryText,
                        fontSize = 14.sp,
                        lineHeight = 20.sp,
                        textAlign = TextAlign.Center
                    )

                    // ANIMIRANI KRUŽNI GRAFIKON

                    Box(
                        modifier = Modifier.size(170.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            progress = {
                                (
                                        uiState.percentage / 100f *
                                                resultAnimation.value
                                        ).coerceIn(0f, 1f)
                            },
                            modifier = Modifier.fillMaxSize(),
                            color = resultColor,
                            trackColor = ExamBorder,
                            strokeWidth = 12.dp,
                            strokeCap = StrokeCap.Round
                        )

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "$animatedPercentage%",
                                color = AdvicePrimary,
                                fontSize = 38.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "$animatedCorrectCount / ${uiState.totalQuestions}",
                                color = AdviceSecondaryText,
                                fontSize = 15.sp
                            )
                        }
                    }
                }
            }

            // ANIMIRANI BROJEVI ODGOVORA

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ExamResultMetric(
                    modifier = Modifier.weight(1f),
                    value = animatedCorrectCount,
                    title = "Točnih odgovora",
                    icon = Icons.Default.CheckCircle,
                    color = ExamGreen
                )

                ExamResultMetric(
                    modifier = Modifier.weight(1f),
                    value = animatedIncorrectCount,
                    title = "Netočnih odgovora",
                    icon = Icons.Default.Cancel,
                    color = ExamRed
                )
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = if (uiState.crossroadFailed)
                    ExamRedLight
                else
                    ExamGreenLight
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = if (uiState.crossroadFailed)
                            Icons.Default.Warning
                        else
                            Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = if (uiState.crossroadFailed)
                            ExamRed
                        else
                            ExamGreen
                    )

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Text(
                            text = "Raskrižja",
                            fontWeight = FontWeight.Bold,
                            color = AdvicePrimary,
                            fontSize = 16.sp
                        )

                        Text(
                            text = if (uiState.crossroadFailed)
                                "Ispit nije položen zbog pogrešnog odgovora na raskrižju."
                            else
                                "Sva raskrižja točno su riješena.",
                            color = if (uiState.crossroadFailed)
                                ExamRed
                            else
                                ExamGreen,
                            fontSize = 13.sp,
                            lineHeight = 19.sp
                        )
                    }
                }
            }
        }

        // KONFETI PREKO CIJELOG EKRANA

        if (uiState.isPassed) {
            ExamConfetti(
                modifier = Modifier.matchParentSize()
            )
        }
    }
}

private data class ConfettiParticle(
    val x: Float,
    val delay: Float,
    val drift: Float,
    val rotation: Float,
    val size: Float,
    val color: Color
)

@Composable
fun ExamConfetti(
    modifier: Modifier = Modifier
) {
    val animation = remember {
        Animatable(0f)
    }

    var isVisible by remember {
        mutableStateOf(true)
    }

    val colors = remember {
        listOf(
            Color(0xFFFDE047),
            Color(0xFF22C55E),
            Color(0xFF3B82F6),
            Color(0xFFEF4444),
            Color(0xFFA855F7),
            Color(0xFFF97316)
        )
    }

    val particles = remember {
        val random = Random(42)

        List(75) {
            ConfettiParticle(
                x = random.nextFloat(),
                delay = random.nextFloat() * 0.35f,
                drift = random.nextFloat() * 0.2f - 0.1f,
                rotation = random.nextFloat() * 360f,
                size = 6f + random.nextFloat() * 7f,
                color = colors[random.nextInt(colors.size)]
            )
        }
    }

    LaunchedEffect(Unit) {
        animation.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = 2000,
                easing = LinearEasing
            )
        )

        isVisible = false
    }

    if (isVisible) {
        Canvas(modifier = modifier) {

            val progress = animation.value

            particles.forEach { particle ->

                if (progress >= particle.delay) {

                    val localProgress = (
                            (progress - particle.delay) /
                                    (1f - particle.delay)
                            ).coerceIn(0f, 1f)

                    val x = size.width * (
                            particle.x +
                                    particle.drift * localProgress
                            )

                    val y = size.height * (
                            -0.1f + localProgress * 1.2f
                            )

                    val alpha = (
                            (1f - localProgress) * 5f
                            ).coerceIn(0f, 1f)

                    val particleSize = particle.size.dp.toPx()

                    rotate(
                        degrees = particle.rotation +
                                localProgress * 720f,
                        pivot = Offset(x, y)
                    ) {
                        drawRect(
                            color = particle.color.copy(
                                alpha = alpha
                            ),
                            topLeft = Offset(x, y),
                            size = Size(
                                particleSize,
                                particleSize * 1.6f
                            )
                        )
                    }
                }
            }
        }
    }
}