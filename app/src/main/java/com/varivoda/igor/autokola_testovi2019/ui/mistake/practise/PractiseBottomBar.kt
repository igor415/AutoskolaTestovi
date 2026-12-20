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

@Composable
fun PracticeBottomBar(
    isAnswerConfirmed: Boolean,
    isLastQuestion: Boolean,
    isSaving: Boolean,
    hasSelectedAnswers: Boolean,
    onConfirmClick: () -> Unit,
    onNextClick: () -> Unit
) {

    Surface(
        color = Color.White,
        shadowElevation = 4.dp
    ) {

        Button(
            onClick = {

                if (isAnswerConfirmed) {
                    onNextClick()
                } else {
                    onConfirmClick()
                }
            },
            enabled = !isSaving &&
                    (isAnswerConfirmed || hasSelectedAnswers),
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AdvicePrimary,
                contentColor = Color.White
            )
        ) {

            if (isSaving) {

                CircularProgressIndicator(
                    modifier = Modifier.size(22.dp),
                    strokeWidth = 2.dp
                )

            } else {

                Text(
                    text = when {

                        !isAnswerConfirmed ->
                            "Potvrdi odgovor"

                        isLastQuestion ->
                            "Završi vježbanje"

                        else ->
                            "Sljedeće pitanje"
                    },
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.width(10.dp))

                Icon(
                    imageVector = if (
                        !isAnswerConfirmed || isLastQuestion
                    ) {
                        Icons.Default.Check
                    } else {
                        Icons.Default.ArrowForward
                    },
                    contentDescription = null
                )
            }
        }
    }
}