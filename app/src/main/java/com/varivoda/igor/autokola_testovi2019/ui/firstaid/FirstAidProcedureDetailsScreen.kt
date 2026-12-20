package com.varivoda.igor.autokola_testovi2019.ui.firstaid

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.varivoda.igor.autokola_testovi2019.ui.shared.ExpandableQuestionImage

private val DetailsBackground = Color(0xFFF4F6F9)
private val DetailsPrimary = Color(0xFF0C2345)
private val DetailsSecondary = Color(0xFF64748B)
private val DetailsYellow = Color(0xFFFDE047)

@Composable
fun FirstAidProcedureDetailsScreen(
    procedure: FirstAidProcedure,
    onBackClick: () -> Unit
) {

    val context = LocalContext.current

    val imageId = remember(
        procedure.imageResource,
        context
    ) {

        procedure.imageResource?.let { resourceName ->

            context.resources.getIdentifier(
                resourceName,
                "drawable",
                context.packageName
            )

        } ?: 0
    }

    Scaffold(
        containerColor = DetailsBackground,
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

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    IconButton(onClick = onBackClick) {

                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Natrag",
                            tint = DetailsPrimary
                        )
                    }

                    Text(
                        text = "Praktični postupak",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = DetailsPrimary
                    )
                }
            }

            item {
                ProcedureDetailsHeader(procedure)
            }

            if (imageId != 0) {

                item {

                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {

                        ExpandableQuestionImage(
                            imageId = imageId,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp)
                        )
                    }
                }
            }

            item {

                Text(
                    text = "Korak po korak",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = DetailsPrimary
                )
            }

            itemsIndexed(
                items = procedure.steps
            ) { index, step ->

                ProcedureStepCard(
                    number = index + 1,
                    step = step
                )
            }

            if (procedure.warning.isNotBlank()) {

                item {

                    ProcedureWarningCard(
                        warning = procedure.warning
                    )
                }
            }

            item {

                Text(
                    text = "Sadržaj je namijenjen učenju i ne zamjenjuje praktičnu obuku prve pomoći. U hitnom slučaju nazovi 112 i slijedi upute dispečera.",
                    style = MaterialTheme.typography.bodySmall,
                    color = DetailsSecondary,
                    modifier = Modifier.padding(4.dp)
                )
            }
        }
    }
}

@Composable
private fun ProcedureDetailsHeader(
    procedure: FirstAidProcedure
) {

    val style = getProcedureStyle(procedure.icon)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = DetailsPrimary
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
                    imageVector = style.icon,
                    contentDescription = null,
                    tint = DetailsYellow,
                    modifier = Modifier.size(30.dp)
                )
            }

            Text(
                text = procedure.title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Text(
                text = procedure.description,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFCBD5E1)
            )
        }
    }
}

@Composable
private fun ProcedureStepCard(
    number: Int,
    step: String
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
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
                    .size(36.dp)
                    .background(
                        color = DetailsPrimary,
                        shape = RoundedCornerShape(10.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = number.toString(),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {

                Text(
                    text = "KORAK $number",
                    style = MaterialTheme.typography.labelSmall,
                    color = DetailsSecondary
                )

                Text(
                    text = step,
                    style = MaterialTheme.typography.bodyMedium,
                    color = DetailsPrimary
                )
            }
        }
    }
}

@Composable
private fun ProcedureWarningCard(
    warning: String
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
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
                    imageVector = Icons.Outlined.WarningAmber,
                    contentDescription = null,
                    tint = Color(0xFFD97706)
                )

                Text(
                    text = "Važno",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF92400E)
                )
            }

            Text(
                text = warning,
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
private fun FirstAidProcedureDetailsScreenPreview() {

    MaterialTheme {

        FirstAidProcedureDetailsScreen(
            procedure = FirstAidProcedure(
                id = 1,
                title = "Pozivanje hitne pomoći",
                icon = "PHONE",
                description = "Pravodobno obavijesti hitne službe.",
                steps = listOf(
                    "Procijeni opasnosti.",
                    "Nazovi 112.",
                    "Opiši mjesto i okolnosti nesreće.",
                    "Slijedi upute dispečera."
                ),
                warning = "Nemoj prekidati poziv bez upute dispečera."
            ),
            onBackClick = {}
        )
    }
}