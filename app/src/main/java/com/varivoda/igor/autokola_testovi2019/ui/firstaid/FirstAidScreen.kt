package com.varivoda.igor.autokola_testovi2019.ui.firstaid

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.outlined.Assignment
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private val FirstAidBackground = Color(0xFFF4F6F9)
private val FirstAidPrimary = Color(0xFF0C2345)
private val FirstAidYellow = Color(0xFFFDE047)
private val FirstAidSecondary = Color(0xFF64748B)
private val FirstAidRed = Color(0xFFDC2626)

@Composable
fun FirstAidScreen(
    onBackClick: () -> Unit,
    onQuestionsClick: () -> Unit,
    onProceduresClick: () -> Unit,
    onQuizClick: () -> Unit,
    onTipsClick: () -> Unit
) {

    Scaffold(
        containerColor = FirstAidBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            item {
                FirstAidTitle(
                    onBackClick = onBackClick
                )
            }

            item {
                FirstAidHeroCard(
                    onStartClick = onQuestionsClick
                )
            }

            item {
                Text(
                    text = "Učenje i vježbanje",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = FirstAidPrimary
                )
            }

            item {
                FirstAidMenuCard(
                    title = "Ispitna pitanja",
                    subtitle = "Pitanja i odgovori za polaganje",
                    icon = Icons.Outlined.Assignment,
                    iconColor = Color(0xFF2563EB),
                    iconBackground = Color(0xFFDBEAFE),
                    onClick = onQuestionsClick
                )
            }

            item {
                FirstAidMenuCard(
                    title = "Praktični postupci",
                    subtitle = "Nauči pravilno pružiti prvu pomoć",
                    icon = Icons.Outlined.MedicalServices,
                    iconColor = FirstAidRed,
                    iconBackground = Color(0xFFFEE2E2),
                    onClick = onProceduresClick
                )
            }

            item {
                FirstAidMenuCard(
                    title = "Kviz znanja",
                    subtitle = "10 nasumičnih pitanja",
                    icon = Icons.Outlined.Quiz,
                    iconColor = Color(0xFF7C3AED),
                    iconBackground = Color(0xFFEDE9FE),
                    onClick = onQuizClick
                )
            }

            item {
                FirstAidMenuCard(
                    title = "Savjeti za polaganje",
                    subtitle = "Pripremi se za ispit prve pomoći",
                    icon = Icons.Outlined.Lightbulb,
                    iconColor = Color(0xFFD97706),
                    iconBackground = Color(0xFFFEF3C7),
                    onClick = onTipsClick
                )
            }

            item {
                FirstAidEmergencyCard()
            }
        }
    }
}

@Composable
private fun FirstAidTitle(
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
                tint = FirstAidPrimary
            )
        }

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = "Prva pomoć",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = FirstAidPrimary
            )

            Text(
                text = "Znanje koje spašava život",
                style = MaterialTheme.typography.bodyMedium,
                color = FirstAidSecondary
            )
        }
    }
}

@Composable
private fun FirstAidHeroCard(
    onStartClick: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = FirstAidPrimary
        )
    ) {

        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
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
                    imageVector = Icons.Outlined.FavoriteBorder,
                    contentDescription = null,
                    tint = Color(0xFFFCA5A5),
                    modifier = Modifier.size(30.dp)
                )
            }

            Text(
                text = "Budi spreman pomoći",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Text(
                text = "Nauči osnove prve pomoći i pripremi se za polaganje ispita.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFCBD5E1)
            )

            Button(
                onClick = onStartClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = FirstAidYellow,
                    contentColor = FirstAidPrimary
                )
            ) {

                Text(
                    text = "Započni učenje",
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

@Composable
private fun FirstAidMenuCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    iconColor: Color,
    iconBackground: Color,
    onClick: () -> Unit
) {

    Card(
        onClick = onClick,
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
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        color = iconBackground,
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(26.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {

                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = FirstAidPrimary
                )

                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = FirstAidSecondary
                )
            }

            Icon(
                imageVector = Icons.Outlined.ChevronRight,
                contentDescription = null,
                tint = Color(0xFF94A3B8)
            )
        }
    }
}

@Composable
private fun FirstAidEmergencyCard() {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFEE2E2)
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Icon(
                imageVector = Icons.Outlined.Phone,
                contentDescription = null,
                tint = FirstAidRed,
                modifier = Modifier.size(28.dp)
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = "Hitne službe",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF991B1B)
                )

                Text(
                    text = "Jedinstveni broj za hitne slučajeve",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF991B1B)
                )
            }

            Text(
                text = "112",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = FirstAidRed
            )
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
private fun FirstAidScreenPreview() {

    MaterialTheme {

        FirstAidScreen(
            onBackClick = {},
            onQuestionsClick = {},
            onProceduresClick = {},
            onQuizClick = {},
            onTipsClick = {}
        )
    }
}