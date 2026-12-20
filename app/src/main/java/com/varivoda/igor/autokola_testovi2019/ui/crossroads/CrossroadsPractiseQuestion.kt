package com.varivoda.igor.autokola_testovi2019.ui.crossroads

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.ExpandableQuestionImage

@Composable
fun CrossroadsPracticeQuestion(
    question: CrossroadQuestion
) {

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
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier.padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Column(
                modifier = Modifier.padding(8.dp),
                verticalArrangement =
                    Arrangement.spacedBy(8.dp)
            ) {

                Text(
                    text = "TEST ${question.testId} · " +
                            "PITANJE ${question.ordinalNumber}",

                    color = PracticeSecondary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = question.questionText,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = PracticePrimary,
                    lineHeight = 25.sp
                )
            }

            if (imageId != 0) {

                ExpandableQuestionImage(
                    imageId = imageId,
                    modifier = Modifier.fillMaxWidth()
                )

                Text(
                    text = "Dodirni sliku za povećavanje",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    color = PracticeSecondary,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun CrossroadsPracticeEmpty(
    message: String,
    isError: Boolean,
    onRetryClick: () -> Unit,
    onBackClick: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(28.dp),

            horizontalAlignment = Alignment.CenterHorizontally,

            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {

            Icon(
                imageVector = if (isError) {
                    Icons.Outlined.ErrorOutline
                } else {
                    Icons.Outlined.CheckCircle
                },

                contentDescription = null,

                tint = if (isError) {
                    PracticeRed
                } else {
                    PracticeGreen
                },

                modifier = Modifier.size(54.dp)
            )

            Text(
                text = message,
                fontSize = 16.sp,
                color = PracticePrimary,
                textAlign = TextAlign.Center
            )

            Button(
                onClick = if (isError) {
                    onRetryClick
                } else {
                    onBackClick
                },

                colors = ButtonDefaults.buttonColors(
                    containerColor = PracticeYellow,
                    contentColor = PracticePrimary
                )
            ) {

                Text(
                    text = if (isError) {
                        "Pokušaj ponovno"
                    } else {
                        "Povratak"
                    }
                )
            }
        }
    }
}