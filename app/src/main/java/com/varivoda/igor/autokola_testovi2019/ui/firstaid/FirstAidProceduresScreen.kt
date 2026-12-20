package com.varivoda.igor.autokola_testovi2019.ui.firstaid


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private val ProceduresBackground = Color(0xFFF4F6F9)
private val ProceduresPrimary = Color(0xFF0C2345)
private val ProceduresYellow = Color(0xFFFDE047)
private val ProceduresSecondary = Color(0xFF64748B)

@Composable
fun FirstAidProceduresScreen(
    procedures: List<FirstAidProcedure>,
    onProcedureClick: (Int) -> Unit,
    onBackClick: () -> Unit
) {

    Scaffold(
        containerColor = ProceduresBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { paddingValues ->

        LazyVerticalGrid(
            columns = GridCells.Adaptive(155.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item(
                span = { GridItemSpan(maxLineSpan) }
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    IconButton(onClick = onBackClick) {

                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Natrag",
                            tint = ProceduresPrimary
                        )
                    }

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {

                        Text(
                            text = "Praktični postupci",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = ProceduresPrimary
                        )

                        Text(
                            text = "Nauči pružiti prvu pomoć",
                            style = MaterialTheme.typography.bodyMedium,
                            color = ProceduresSecondary
                        )
                    }
                }
            }

            item(
                span = { GridItemSpan(maxLineSpan) }
            ) {
                ProceduresHeader()
            }

            item(
                span = { GridItemSpan(maxLineSpan) }
            ) {

                Text(
                    text = "${procedures.size} praktičnih postupaka",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = ProceduresPrimary
                )
            }

            items(
                items = procedures,
                key = { it.id }
            ) { procedure ->

                FirstAidProcedureCard(
                    procedure = procedure,
                    onClick = {
                        onProcedureClick(procedure.id)
                    }
                )
            }
        }
    }
}

@Composable
private fun ProceduresHeader() {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = ProceduresPrimary
        )
    ) {

        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Icon(
                imageVector = Icons.Outlined.MedicalServices,
                contentDescription = null,
                tint = ProceduresYellow,
                modifier = Modifier.size(36.dp)
            )

            Text(
                text = "Od znanja do prakse",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Text(
                text = "Nauči najvažnije postupke kroz jednostavne upute korak po korak.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFCBD5E1)
            )
        }
    }
}

@Composable
private fun FirstAidProcedureCard(
    procedure: FirstAidProcedure,
    onClick: () -> Unit
) {

    val style = getProcedureStyle(procedure.icon)

    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 160.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        color = style.color.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = style.icon,
                    contentDescription = null,
                    tint = style.color,
                    modifier = Modifier.size(28.dp)
                )
            }

            Text(
                text = procedure.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = ProceduresPrimary
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "${procedure.steps.size} koraka",
                    style = MaterialTheme.typography.bodySmall,
                    color = ProceduresSecondary,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = Icons.Outlined.ChevronRight,
                    contentDescription = null,
                    tint = Color(0xFF94A3B8),
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
private fun FirstAidProceduresScreenPreview() {

    val titles = listOf(
        "Oživljavanje" to "HEART",
        "Bočni položaj" to "PERSON",
        "Zaustavljanje krvarenja" to "BLOOD",
        "Imobilizacija" to "BONE",
        "Gušenje" to "WIND",
        "Opekline" to "FIRE",
        "Pozivanje hitne pomoći" to "PHONE",
        "Uporaba AED uređaja" to "AED"
    )

    MaterialTheme {

        FirstAidProceduresScreen(
            procedures = titles.mapIndexed { index, item ->

                FirstAidProcedure(
                    id = index + 1,
                    title = item.first,
                    icon = item.second,
                    description = "",
                    steps = List(5) { "Korak ${it + 1}" },
                    warning = ""
                )
            },
            onProcedureClick = {},
            onBackClick = {}
        )
    }
}