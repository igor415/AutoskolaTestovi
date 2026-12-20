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

@Composable
fun PracticeAnswerCard(
    answer: String,
    isSelected: Boolean,
    isCorrect: Boolean,
    isConfirmed: Boolean,
    isSaving: Boolean,
    onClick: () -> Unit
) {

    val backgroundColor = when {

        isConfirmed && isCorrect ->
            Color(0xFFDCFCE7)

        isConfirmed && isSelected && !isCorrect ->
            Color(0xFFFEE2E2)

        isSelected ->
            Color(0xFFE8EFF8)

        else ->
            Color.White
    }

    val borderColor = when {

        isConfirmed && isCorrect ->
            PracticeGreen

        isConfirmed && isSelected && !isCorrect ->
            PracticeRed

        isSelected ->
            AdvicePrimary

        else ->
            Color(0xFFE2E8F0)
    }

    val icon = when {

        isConfirmed && isCorrect ->
            Icons.Default.CheckCircle

        isConfirmed && isSelected && !isCorrect ->
            Icons.Default.Cancel

        isSelected ->
            Icons.Default.CheckBox

        else ->
            Icons.Default.CheckBoxOutlineBlank
    }

    Surface(
        onClick = onClick,
        enabled = !isConfirmed && !isSaving,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = backgroundColor,
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = borderColor
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 64.dp)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = borderColor.takeIf {
                    isSelected || isConfirmed && isCorrect
                } ?: AdviceSecondaryText,
                modifier = Modifier.size(24.dp)
            )

            Spacer(Modifier.width(12.dp))

            Text(
                text = answer,
                color = AdvicePrimary,
                fontSize = 15.sp,
                modifier = Modifier.weight(1f)
            )
        }
    }
}