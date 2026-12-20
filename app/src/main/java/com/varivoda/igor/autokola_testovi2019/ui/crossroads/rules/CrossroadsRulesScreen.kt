package com.varivoda.igor.autokola_testovi2019.ui.crossroads.rules


import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.ExpandableQuestionImage

val RulesBackground = Color(0xFFF4F6F9)
val RulesPrimary = Color(0xFF0C2345)
val RulesYellow = Color(0xFFFDE047)
val RulesSecondary = Color(0xFF64748B)

@Composable
fun CrossroadsRulesScreen(
    onBackClick: () -> Unit,
    onPracticeClick: () -> Unit
) {

    var expandedIds by rememberSaveable {
        mutableStateOf(arrayListOf<Int>())
    }

    Scaffold(
        containerColor = RulesBackground,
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
                CrossroadsRulesTitle(onBackClick)
            }

            item {
                CrossroadsRulesHeader()
            }

            items(
                items = CrossroadsRulesData.rules,
                key = { it.id }
            ) { rule ->

                CrossroadsRuleCard(
                    rule = rule,
                    isExpanded = rule.id in expandedIds,
                    onClick = {

                        expandedIds = ArrayList(
                            if (rule.id in expandedIds) {
                                expandedIds - rule.id
                            } else {
                                expandedIds + rule.id
                            }
                        )
                    }
                )
            }

            item {

                Button(
                    onClick = onPracticeClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RulesYellow,
                        contentColor = RulesPrimary
                    )
                ) {

                    Icon(
                        imageVector = Icons.Outlined.PlayArrow,
                        contentDescription = null
                    )

                    Spacer(Modifier.width(8.dp))

                    Text(
                        text = "Vježbaj raskrižja",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun CrossroadsRulesTitle(
    onBackClick: () -> Unit
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        IconButton(onClick = onBackClick) {

            Icon(
                imageVector =
                    Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Natrag",
                tint = RulesPrimary
            )
        }

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = "Pravila prednosti prolaska",
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = RulesPrimary
            )

            Text(
                text = "Nauči najvažnija pravila raskrižja",
                fontSize = 13.sp,
                color = RulesSecondary
            )
        }
    }
}

@Composable
private fun CrossroadsRulesHeader() {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = RulesPrimary
        )
    ) {

        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Icon(
                imageVector = Icons.Outlined.MenuBook,
                contentDescription = null,
                tint = RulesYellow,
                modifier = Modifier.size(36.dp)
            )

            Text(
                text = "Tko ima prednost?",
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Savladaj osnovna pravila i sigurnije " +
                        "rješavaj prometne situacije.",
                color = Color(0xFFCBD5E1),
                fontSize = 14.sp,
                lineHeight = 21.sp
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Icon(
                    imageVector = Icons.Outlined.Layers,
                    contentDescription = null,
                    tint = RulesYellow,
                    modifier = Modifier.size(20.dp)
                )

                Text(
                    text = "${CrossroadsRulesData.rules.size} " +
                            "najvažnijih pravila",
                    color = RulesYellow,
                    fontWeight = FontWeight.Medium,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
private fun CrossroadsRuleCard(
    rule: CrossroadsRule,
    isExpanded: Boolean,
    onClick: () -> Unit
) {

    val icon: ImageVector = when (rule.id) {
        1 -> Icons.Outlined.ArrowForward
        2 -> Icons.Outlined.TurnLeft
        3 -> Icons.Outlined.WarningAmber
        4 -> Icons.Outlined.Traffic
        5 -> Icons.Outlined.Refresh
        6 -> Icons.Outlined.PanTool
        else -> Icons.Outlined.Info
    }

    val iconColor = when (rule.id) {
        1 -> Color(0xFF2563EB)
        2 -> Color(0xFF7C3AED)
        3 -> Color(0xFFDC2626)
        4 -> Color(0xFF16A34A)
        5 -> Color(0xFFD97706)
        6 -> Color(0xFF0891B2)
        else -> RulesPrimary
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Surface(
            onClick = onClick,
            color = Color.White
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            color = iconColor.copy(alpha = 0.12f),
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

                Spacer(Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {

                    Text(
                        text = rule.title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = RulesPrimary
                    )

                    Text(
                        text = rule.subtitle,
                        fontSize = 12.sp,
                        lineHeight = 17.sp,
                        color = RulesSecondary
                    )
                }

                Icon(
                    imageVector = if (isExpanded) {
                        Icons.Outlined.ExpandLess
                    } else {
                        Icons.Outlined.ExpandMore
                    },
                    contentDescription = if (isExpanded) {
                        "Zatvori pravilo"
                    } else {
                        "Pročitaj pravilo"
                    },
                    tint = RulesSecondary
                )
            }
        }

        AnimatedVisibility(
            visible = isExpanded
        ) {

            CrossroadsRuleContent(rule)
        }
    }
}

@Composable
private fun CrossroadsRuleContent(
    rule: CrossroadsRule
) {

    val context = LocalContext.current

    val imageId = remember(rule.imageResource, context) {

        rule.imageResource?.let { resource ->

            context.resources.getIdentifier(
                resource,
                "drawable",
                context.packageName
            )

        } ?: 0
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                start = 16.dp,
                end = 16.dp,
                bottom = 16.dp
            ),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {

        HorizontalDivider(
            color = Color(0xFFE2E8F0)
        )

        Text(
            text = rule.description,
            fontSize = 15.sp,
            lineHeight = 23.sp,
            color = RulesPrimary
        )

        if (imageId != 0) {

            ExpandableQuestionImage(
                imageId = imageId,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Text(
            text = "Zapamti",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = RulesPrimary
        )

        rule.keyPoints.forEach { point ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                Icon(
                    imageVector = Icons.Outlined.CheckCircle,
                    contentDescription = null,
                    tint = Color(0xFF16A34A),
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .size(18.dp)
                )

                Text(
                    text = point,
                    modifier = Modifier.weight(1f),
                    color = RulesPrimary,
                    fontSize = 14.sp,
                    lineHeight = 21.sp
                )
            }
        }

        CrossroadsRuleTip(rule.tip)
    }
}

@Composable
private fun CrossroadsRuleTip(
    tip: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color(0xFFFFF7D6),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(14.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Top
    ) {

        Icon(
            imageVector = Icons.Outlined.Lightbulb,
            contentDescription = null,
            tint = Color(0xFFD97706),
            modifier = Modifier.size(24.dp)
        )

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {

            Text(
                text = "Važno za ispit",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = RulesPrimary
            )

            Text(
                text = tip,
                fontSize = 13.sp,
                lineHeight = 20.sp,
                color = RulesPrimary
            )
        }
    }
}