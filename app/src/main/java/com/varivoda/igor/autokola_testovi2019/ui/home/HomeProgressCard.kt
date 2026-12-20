package com.varivoda.igor.autokola_testovi2019.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceYellow
import com.varivoda.igor.autokola_testovi2019.ui.shared.AnimatedLearningProgress

@Composable
fun HomeProgressCard(
    uiState: HomeUiState,
    onStartTestClick: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = AdvicePrimary
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text(
                text = "TVOJ NAPREDAK",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFFCBD5E1)
            )

            Text(
                text = "${uiState.progressPercentage}% savladano",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

//            LinearProgressIndicator(
//                progress = { uiState.progress },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(8.dp),
//                color = AdviceYellow,
//                trackColor = Color(0xFF304763),
//                strokeCap = androidx.compose.ui.graphics.StrokeCap.Round,
//                gapSize = 0.dp,
//                drawStopIndicator = {}
//            )
            AnimatedLearningProgress(
                progress = uiState.progress
            )

            Text(
                text = "${uiState.masteredQuestions} od " +
                        "${uiState.totalQuestions} pitanja",
                fontSize = 13.sp,
                color = Color(0xFFCBD5E1)
            )

            Button(
                onClick = onStartTestClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AdviceYellow,
                    contentColor = AdvicePrimary
                )
            ) {

                Text(
                    text = "Započni test",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}