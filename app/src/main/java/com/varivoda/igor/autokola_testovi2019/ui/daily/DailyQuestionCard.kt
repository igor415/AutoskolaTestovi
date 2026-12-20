package com.varivoda.igor.autokola_testovi2019.ui.daily

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText
import com.varivoda.igor.autokola_testovi2019.ui.shared.ExpandableQuestionImage

@Composable
fun DailyQuestionCard(
    uiState: DailyQuestionUiState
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
            modifier = Modifier.padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Column(
                modifier = Modifier.padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Text(
                    text = "ISPITNO PITANJE",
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
            }

            if (imageId != 0) {

                ExpandableQuestionImage(
                    imageId = imageId,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}