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

@Composable
fun ExamAnswerCard(
    answer: String,
    index: Int,
    isSelected: Boolean,
    isCorrect: Boolean,
    isConfirmed: Boolean,
    enabled: Boolean,
    onClick: () -> Unit
) {

    val backgroundColor = when {

        isConfirmed && isCorrect ->
            ExamGreenLight

        isConfirmed && isSelected && !isCorrect ->
            ExamRedLight

        isSelected ->
            ExamSelected

        else ->
            Color.White
    }

    val borderColor = when {

        isConfirmed && isCorrect ->
            ExamGreen

        isConfirmed && isSelected && !isCorrect ->
            ExamRed

        isSelected ->
            AdvicePrimary

        else ->
            ExamBorder
    }

    val iconColor = when {

        isConfirmed && isCorrect ->
            ExamGreen

        isConfirmed && isSelected && !isCorrect ->
            ExamRed

        isSelected ->
            AdvicePrimary

        else ->
            Color(0xFF94A3B8)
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
        modifier = Modifier
            .fillMaxWidth()
            .toggleable(
                value = isSelected,
                enabled = enabled && !isConfirmed,
                role = Role.Checkbox,
                onValueChange = { onClick() }
            ),

        shape = RoundedCornerShape(14.dp),
        color = backgroundColor,

        border = BorderStroke(
            width = 1.dp,
            color = borderColor
        )
    ) {

        Row(
            modifier = Modifier
                .heightIn(min = 68.dp)
                .padding(14.dp),

            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier.size(26.dp)
            )

            Text(
                text = "${index + 1}. $answer",
                modifier = Modifier.weight(1f),
                color = AdvicePrimary,
                fontSize = 15.sp,
                lineHeight = 22.sp
            )
        }
    }
}