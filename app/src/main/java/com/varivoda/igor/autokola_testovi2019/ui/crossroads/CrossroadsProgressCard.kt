package com.varivoda.igor.autokola_testovi2019.ui.crossroads

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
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

@Composable
internal fun CrossroadsProgressCard(
    uiState: CrossroadsUiState,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = CrossroadsPrimary
        )
    ) {

        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Outlined.AltRoute,
                    contentDescription = null,
                    tint = CrossroadsYellow,
                    modifier = Modifier.size(32.dp)
                )

                Spacer(Modifier.weight(1f))

                Text(
                    text = "TVOJ NAPREDAK",
                    color = CrossroadsYellow,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            }

            Text(
                text = "Raskrižja bez pogreške",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Vježbaj prometne situacije i pripremi se za ispit.",
                color = Color(0xFFCBD5E1),
                fontSize = 14.sp,
                lineHeight = 20.sp
            )

            Text(
                text = "${uiState.percentage}% savladano",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            LinearProgressIndicator(
                progress = { uiState.progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(9.dp),
                color = CrossroadsYellow,
                trackColor = Color(0xFF304763),
        drawStopIndicator = {}
            )

            Text(
                text = "${uiState.masteredQuestions} od " +
                        "${uiState.totalQuestions} pitanja savladano",
                color = Color(0xFFCBD5E1),
                fontSize = 13.sp
            )

            Button(
                onClick = onClick,
                enabled = uiState.totalQuestions > 0,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CrossroadsYellow,
                    contentColor = CrossroadsPrimary
                )
            ) {

                Icon(
                    imageVector = Icons.Outlined.PlayArrow,
                    contentDescription = null
                )

                Spacer(Modifier.width(8.dp))

                Text(
                    text = "Započni vježbanje",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }
    }
}