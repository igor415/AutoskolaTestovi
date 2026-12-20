package com.varivoda.igor.autokola_testovi2019.ui.mistake.practise

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText
import com.varivoda.igor.autokola_testovi2019.ui.shared.PracticeGreen
import com.varivoda.igor.autokola_testovi2019.ui.shared.PracticeRed
import com.varivoda.igor.autokola_testovi2019.ui.shared.PracticeYellow

@Composable
fun PracticeResultScreen(
    correctCount: Int,
    incorrectCount: Int,
    onCloseClick: () -> Unit,
    onRetryClick: () -> Unit
) {

    val total = correctCount + incorrectCount

    val percentage = if (total > 0) {
        kotlin.math.round(
            correctCount.toFloat() / total * 100
        ).toInt()
    } else {
        0
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        Spacer(Modifier.height(12.dp))

        Box(
            modifier = Modifier
                .size(84.dp)
                .clip(RoundedCornerShape(50))
                .background(Color(0xFFDCFCE7)),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = Icons.Default.EmojiEvents,
                contentDescription = null,
                tint = PracticeGreen,
                modifier = Modifier.size(48.dp)
            )
        }

        Text(
            text = when {
                incorrectCount == 0 -> "Bravo! Sve si ispravio!"
                correctCount == 0 -> "Samo nastavi vježbati!"
                else -> "Odlično odrađeno!"
            },
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = AdvicePrimary,
            textAlign = TextAlign.Center
        )

        Text(
            text = "Završio si vježbanje pogrešnih pitanja.",
            fontSize = 14.sp,
            color = AdviceSecondaryText,
            textAlign = TextAlign.Center
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = AdvicePrimary
            )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment =
                    Alignment.CenterHorizontally,
                verticalArrangement =
                    Arrangement.spacedBy(16.dp)
            ) {

                Text(
                    text = "USPJEŠNOST VJEŽBANJA",
                    color = Color(0xFFCBD5E1),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )

                Box(
                    modifier = Modifier.size(140.dp),
                    contentAlignment = Alignment.Center
                ) {

                    CircularProgressIndicator(
                        progress = {
                            percentage / 100f
                        },
                        modifier = Modifier.fillMaxSize(),
                        color = PracticeYellow,
                        trackColor = Color(0xFF304665),
                        strokeWidth = 10.dp
                    )

                    Text(
                        text = "$percentage%",
                        color = Color.White,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = "$correctCount od $total " +
                            "ispravljenih pitanja",
                    color = Color.White,
                    fontSize = 14.sp
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            PracticeResultMetric(
                modifier = Modifier.weight(1f),
                value = correctCount,
                title = "Ispravljene pogreške",
                isPositive = true
            )

            PracticeResultMetric(
                modifier = Modifier.weight(1f),
                value = incorrectCount,
                title = "Za ponavljanje",
                isPositive = false
            )
        }

        if (incorrectCount > 0) {

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFF6CE)
                ),
                shape = RoundedCornerShape(14.dp)
            ) {

                Text(
                    text = "Nastavi vježbati preostala pitanja " +
                            "i usavrši svoje znanje.",
                    color = AdvicePrimary,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(16.dp)
                )
            }

            Button(
                onClick = onRetryClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AdvicePrimary
                )
            ) {

                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = null
                )

                Spacer(Modifier.width(8.dp))

                Text("Ponovi preostale pogreške")
            }
        }

        OutlinedButton(
            onClick = onCloseClick,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = AdvicePrimary
            )
        ) {

            Text("Povratak na moje pogreške")
        }
    }
}

@Composable
private fun PracticeResultMetric(
    modifier: Modifier = Modifier,
    value: Int,
    title: String,
    isPositive: Boolean
) {

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Icon(
                imageVector = if (isPositive) {
                    Icons.Default.CheckCircle
                } else {
                    Icons.Default.Cancel
                },
                contentDescription = null,
                tint = if (isPositive) {
                    PracticeGreen
                } else {
                    PracticeRed
                },
                modifier = Modifier.size(28.dp)
            )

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