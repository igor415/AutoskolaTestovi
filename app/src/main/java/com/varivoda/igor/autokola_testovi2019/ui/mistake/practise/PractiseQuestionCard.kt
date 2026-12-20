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

@Composable
fun PracticeQuestionCard(
    question: PracticeQuestion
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
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Test ${question.testId} · " +
                            "Pitanje ${question.ordinalNumber}",
                    color = AdviceSecondaryText,
                    fontSize = 11.sp,
                    modifier = Modifier.weight(1f)
                )

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(Color(0xFFFEE2E2))
                        .padding(
                            horizontal = 10.dp,
                            vertical = 6.dp
                        )
                ) {

                    Text(
                        text = "${question.incorrectCount}× pogrešno",
                        color = Color(0xFFB91C1C),
                        fontSize = 11.sp
                    )
                }
            }

            Text(
                text = question.questionText,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = AdvicePrimary
            )

            if (imageId != 0) {

                Image(
                    painter = painterResource(imageId),
                    contentDescription = "Slika pitanja",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 260.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
            }
        }
    }
}