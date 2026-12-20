package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.quiz

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceBackground
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceYellow
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignImage
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignsLoading
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignsMessage

@Composable
internal fun TrafficSignsQuizAnswerCard(
    index: Int,
    answer: String,
    isSelected: Boolean,
    isCorrect: Boolean,
    isConfirmed: Boolean,
    onClick: () -> Unit
) {

    val backgroundColor = when {

        isConfirmed && isCorrect ->
            Color(0xFFDCFCE7)

        isConfirmed && isSelected ->
            Color(0xFFFEE2E2)

        else -> Color.White
    }

    val borderColor = when {

        isConfirmed && isCorrect ->
            Color(0xFF16A34A)

        isConfirmed && isSelected ->
            Color(0xFFDC2626)

        else -> Color(0xFFE2E8F0)
    }

    Surface(
        onClick = onClick,
        enabled = !isConfirmed,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = backgroundColor,
        border = BorderStroke(1.dp, borderColor)
    ) {

        Row(
            modifier = Modifier
                .heightIn(min = 68.dp)
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFF1F5F9)),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = ('A' + index).toString(),
                    color = AdvicePrimary,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = answer,
                color = AdvicePrimary,
                fontSize = 15.sp,
                lineHeight = 21.sp,
                modifier = Modifier.weight(1f)
            )

            if (isConfirmed && isCorrect) {

                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Točan odgovor",
                    tint = Color(0xFF16A34A)
                )

            } else if (isConfirmed && isSelected) {

                Icon(
                    imageVector = Icons.Default.Cancel,
                    contentDescription = "Netočan odgovor",
                    tint = Color(0xFFDC2626)
                )
            }
        }
    }
}