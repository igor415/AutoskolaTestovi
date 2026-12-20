package com.varivoda.igor.autokola_testovi2019.ui.firstaid


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private val TipsBackground = Color(0xFFF4F6F9)
private val TipsPrimary = Color(0xFF0C2345)
private val TipsSecondary = Color(0xFF64748B)
private val TipsYellow = Color(0xFFFDE047)

@Composable
fun FirstAidTipsScreen(
    onBackClick: () -> Unit,
    onQuestionsClick: () -> Unit
) {

    Scaffold(
        containerColor = TipsBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item {
                FirstAidTipsTitle(
                    onBackClick = onBackClick
                )
            }

            item {
                FirstAidTipsHeader()
            }

            FirstAidTipCategory.entries.forEach { category ->

                item {

                    Text(
                        text = category.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = TipsPrimary,
                        modifier = Modifier.padding(
                            top = 6.dp,
                            bottom = 2.dp
                        )
                    )
                }

                items(
                    items = FirstAidTipsData.tips.filter {
                        it.category == category
                    },
                    key = { it.id }
                ) { tip ->

                    FirstAidTipCard(tip = tip)
                }
            }

            item {
                FirstAidTipsReminder()
            }

            item {

                Button(
                    onClick = onQuestionsClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 54.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = TipsYellow,
                        contentColor = TipsPrimary
                    )
                ) {

                    Text(
                        text = "Ponovi ispitna pitanja",
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.width(8.dp))

                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun FirstAidTipsTitle(
    onBackClick: () -> Unit
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        IconButton(onClick = onBackClick) {

            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Natrag",
                tint = TipsPrimary
            )
        }

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = "Savjeti za polaganje",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = TipsPrimary
            )

            Text(
                text = "Pripremi se za ispit prve pomoći",
                style = MaterialTheme.typography.bodyMedium,
                color = TipsSecondary
            )
        }
    }
}

@Composable
private fun FirstAidTipsHeader() {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = TipsPrimary
        )
    ) {

        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Box(
                modifier = Modifier
                    .size(54.dp)
                    .background(
                        color = Color.White.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(14.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Outlined.Lightbulb,
                    contentDescription = null,
                    tint = TipsYellow,
                    modifier = Modifier.size(30.dp)
                )
            }

            Text(
                text = "Na ispit bez stresa",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Text(
                text = "Uz dobru pripremu i redovito vježbanje na ispit ćeš doći s više samopouzdanja.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFCBD5E1)
            )
        }
    }
}

@Composable
private fun FirstAidTipCard(
    tip: FirstAidTip
) {

    val icon = when (tip.id) {

        1 -> Icons.Outlined.Assignment
        2 -> Icons.Outlined.MenuBook
        3 -> Icons.Outlined.MedicalServices
        4 -> Icons.Outlined.Quiz
        5 -> Icons.Outlined.Schedule
        6 -> Icons.Outlined.Hearing
        7 -> Icons.Outlined.ChatBubbleOutline
        8 -> Icons.Outlined.FormatListNumbered
        9 -> Icons.Outlined.Security
        10 -> Icons.Outlined.SentimentSatisfied
        11 -> Icons.Outlined.Refresh
        12 -> Icons.Outlined.School

        else -> Icons.Outlined.Lightbulb
    }

    val iconColor = when (tip.category) {

        FirstAidTipCategory.PREPARATION ->
            Color(0xFF2563EB)

        FirstAidTipCategory.EXAM ->
            Color(0xFF16A34A)

        FirstAidTipCategory.AFTER_EXAM ->
            Color(0xFF7C3AED)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {

            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(
                        color = iconColor.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(25.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {

                Text(
                    text = tip.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = TipsPrimary
                )

                Text(
                    text = tip.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TipsSecondary
                )
            }
        }
    }
}

@Composable
private fun FirstAidTipsReminder() {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFEF3C7)
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Icon(
                    imageVector = Icons.Outlined.Lightbulb,
                    contentDescription = null,
                    tint = Color(0xFFD97706)
                )

                Text(
                    text = "Zapamti",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF92400E)
                )
            }

            Text(
                text = "Prvu pomoć ne učiš samo zbog ispita. Jednog dana tvoje znanje može nekome spasiti život.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF92400E)
            )
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
private fun FirstAidTipsScreenPreview() {

    MaterialTheme {

        FirstAidTipsScreen(
            onBackClick = {},
            onQuestionsClick = {}
        )
    }
}