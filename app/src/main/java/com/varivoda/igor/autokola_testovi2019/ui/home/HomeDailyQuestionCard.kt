package com.varivoda.igor.autokola_testovi2019.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceYellow
import com.varivoda.igor.autokola_testovi2019.ui.shared.ExpandableQuestionImage

@Composable
fun HomeDailyQuestionCard(
    question: DailyQuestion,
    onClick: () -> Unit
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
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .background(
                            color = if (question.isAnswered)
                                Color(0xFFDCFCE7)
                            else
                                Color(0xFFFEF3C7),
                            shape = RoundedCornerShape(13.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = if (question.isAnswered)
                            Icons.Outlined.CheckCircle
                        else
                            Icons.Outlined.CalendarToday,

                        contentDescription = null,

                        tint = if (question.isAnswered)
                            HomeGreen
                        else
                            Color(0xFFD97706),

                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {

                    Text(
                        text = "Pitanje dana",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = HomePrimary
                    )

                    Text(
                        text = if (question.isAnswered)
                            "Današnje pitanje riješeno"
                        else
                            "Provjeri svoje znanje",

                        color = if (question.isAnswered)
                            HomeGreen
                        else
                            Color(0xFF64748B),

                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            HorizontalDivider(
                color = HomeBorder
            )

            Text(
                text = question.questionText,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = HomePrimary,
                lineHeight = 23.sp
            )

            if (imageId != 0) {

                ExpandableQuestionImage(
                    imageId = imageId,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Button(
                onClick = onClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp),

                shape = RoundedCornerShape(12.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = if (question.isAnswered)
                        Color(0xFFE8EFF8)
                    else
                        AdviceYellow,

                    contentColor = HomePrimary
                )
            ) {

                Text(
                    text = if (question.isAnswered)
                        "Pogledaj odgovor"
                    else
                        "Odgovori na pitanje",

                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = Icons.Outlined.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            }

            if (question.isAnswered) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Outlined.Schedule,
                        contentDescription = null,
                        tint = Color(0xFF64748B),
                        modifier = Modifier.size(15.dp)
                    )

                    Spacer(Modifier.width(6.dp))

                    Text(
                        text = "Novo pitanje dostupno je sutra",
                        fontSize = 12.sp,
                        color = Color(0xFF64748B)
                    )
                }
            }
        }
    }
}