package com.varivoda.igor.autokola_testovi2019.ui.crossroads

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CrossroadGridCard(
    question: CrossroadQuestion,
    number: Int,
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

    val statusText = when {
        question.isMastered -> "Savladano"
        question.isWrong -> "Potrebno ponoviti"
        question.isAnswered -> "U učenju"
        else -> "Nije riješeno"
    }

    val statusColor = when {
        question.isMastered -> ListGreen
        question.isWrong -> ListRed
        question.isAnswered -> ListOrange
        else -> ListSecondary
    }

    val statusIcon = when {
        question.isMastered -> Icons.Outlined.CheckCircle
        question.isWrong -> Icons.Outlined.ErrorOutline
        question.isAnswered -> Icons.Outlined.Schedule
        else -> Icons.Outlined.RadioButtonUnchecked
    }

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier.padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.4f)
                    .clip(RoundedCornerShape(10.dp))
                    .background(ListBackground),
                contentAlignment = Alignment.Center
            ) {

                if (imageId != 0) {

                    Image(
                        painter = painterResource(imageId),
                        contentDescription = "Raskrižje $number",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit
                    )

                } else {

                    Icon(
                        imageVector = Icons.Outlined.AltRoute,
                        contentDescription = null,
                        tint = ListSecondary,
                        modifier = Modifier.size(42.dp)
                    )
                }
            }

            Column(
                modifier = Modifier.padding(
                    horizontal = 4.dp,
                    vertical = 4.dp
                ),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "Raskrižje $number",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = ListPrimary,
                        modifier = Modifier.weight(1f)
                    )

                    Icon(
                        imageVector = statusIcon,
                        contentDescription = null,
                        tint = statusColor,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Text(
                    text = "Test ${question.testId} · " +
                            "Pitanje ${question.ordinalNumber}",
                    fontSize = 11.sp,
                    color = ListSecondary
                )

                Text(
                    text = statusText,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = statusColor
                )
            }
        }
    }
}

@Composable
fun CrossroadsEmptyState(
    filter: CrossroadsFilter
) {

    val title = when (filter) {
        CrossroadsFilter.ALL -> "Nema raskrižja"
        CrossroadsFilter.WRONG -> "Nema pogrešaka"
        CrossroadsFilter.MASTERED -> "Još nema savladanih raskrižja"
    }

    val description = when (filter) {

        CrossroadsFilter.ALL ->
            "Trenutno nema dostupnih pitanja."

        CrossroadsFilter.WRONG ->
            "Ovdje će se prikazati raskrižja " +
                    "na kojima si pogriješio."

        CrossroadsFilter.MASTERED ->
            "Odgovori točno jednom " +
                    "kako bi savladao raskrižje."
    }

    val icon = when (filter) {
        CrossroadsFilter.ALL -> Icons.Outlined.AltRoute
        CrossroadsFilter.WRONG -> Icons.Outlined.CheckCircle
        CrossroadsFilter.MASTERED -> Icons.Outlined.School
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
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (filter == CrossroadsFilter.WRONG)
                    ListGreen
                else
                    ListPrimary,
                modifier = Modifier.size(48.dp)
            )

            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = ListPrimary,
                textAlign =
                    androidx.compose.ui.text.style.TextAlign.Center
            )

            Text(
                text = description,
                fontSize = 14.sp,
                color = ListSecondary,
                lineHeight = 20.sp,
                textAlign =
                    androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}