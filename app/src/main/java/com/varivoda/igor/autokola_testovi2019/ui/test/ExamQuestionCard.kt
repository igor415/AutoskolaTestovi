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
fun ExamQuestionCard(
    uiState: TestUiState
) {

    val context = LocalContext.current

    val imageId = remember(uiState.imageResource, context) {

        if (
            uiState.imageResource.isBlank() ||
            uiState.imageResource == "null"
        ) {

            0

        } else {

            context.resources.getIdentifier(
                uiState.imageResource,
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
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Text(
                text = if (uiState.currentQuestionNumber in 20..23)
                    "RASKRIŽJA"
                else
                    "ISPITNO PITANJE",

                color = AdviceSecondaryText,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.8.sp
            )

            Text(
                text = uiState.questionText,
                color = AdvicePrimary,
                fontSize = 20.sp,
                lineHeight = 28.sp,
                fontWeight = FontWeight.Bold
            )

            if (imageId != 0) {

//                Image(
//                    painter = painterResource(imageId),
//                    contentDescription = "Slika ispitnog pitanja",
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .heightIn(max = 280.dp)
//                        .clip(RoundedCornerShape(12.dp)),
//                    contentScale = ContentScale.Fit
//                )
//                val painter = painterResource(imageId)
//
//                Image(
//                    painter = painter,
//                    contentDescription = "Slika ispitnog pitanja",
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .aspectRatio(
//                            painter.intrinsicSize.width /
//                                    painter.intrinsicSize.height
//                        )
//                        .clip(RoundedCornerShape(8.dp)),
//                    contentScale = ContentScale.Fit
//                )
                ExpandableQuestionImage(
                    imageId = imageId,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}