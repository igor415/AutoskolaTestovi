package com.varivoda.igor.autokola_testovi2019.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceBackground
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceYellow

@Composable
fun SettingsScreen(
    toastDesign: String = "",
    soundEnabled: Boolean = true,
    appVersion: String = "",
    onToastDesignClick: () -> Unit = {},
    onSoundChanged: (Boolean) -> Unit = {},
    onRateClick: () -> Unit = {},
    onOtherAppsClick: () -> Unit = {},
    onPrivacyPolicyClick: () -> Unit = {},
    privacyOptionsRequired: Boolean = false,
    onPrivacyOptionsClick: () -> Unit = {},
    onBackClick: () -> Unit = {}
) {

    Scaffold(
        containerColor = AdviceBackground,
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

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {


                    Column {

                        Text(
                            text = "Postavke",
                            color = AdvicePrimary,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Prilagodi aplikaciju svojim željama",
                            color = AdviceSecondaryText,
                            fontSize = 13.sp
                        )
                    }
                }
            }

            item {
                SettingsHeaderCard(appVersion = appVersion)
            }

            item {
                SettingsSectionTitle("Personalizacija")
            }

            item {

                SettingsGroup {

                    SettingsItem(
                        title = "Dizajn obavijesti",
                        description = toastDesign,
                        icon = Icons.Default.Palette,
                        iconColor = Color(0xFF2563EB),
                        iconBackground = Color(0xFFDBEAFE),
                        onClick = onToastDesignClick
                    )

                    SettingsDivider()

                    SettingsSwitchItem(
                        title = "Zvučni signali",
                        description = if (soundEnabled)
                            "Uključeni tijekom ispita"
                        else
                            "Isključeni tijekom ispita",
                        icon = if (soundEnabled)
                            Icons.Default.VolumeUp
                        else
                            Icons.Default.VolumeOff,
                        iconColor = Color(0xFFD97706),
                        iconBackground = Color(0xFFFEF3C7),
                        checked = soundEnabled,
                        onCheckedChange = onSoundChanged
                    )
                }
            }

            item {
                SettingsSectionTitle("Podrška i informacije")
            }

            item {

                SettingsGroup {

                    SettingsItem(
                        title = "Ocijeni aplikaciju",
                        description = "Podrži daljnji razvoj aplikacije",
                        icon = Icons.Default.Star,
                        iconColor = Color(0xFFD97706),
                        iconBackground = Color(0xFFFEF3C7),
                        onClick = onRateClick
                    )

                    SettingsDivider()

                    SettingsItem(
                        title = "Ostale aplikacije",
                        description = "Istraži aplikacije razvojnog programera",
                        icon = Icons.Default.Apps,
                        iconColor = Color(0xFF16A34A),
                        iconBackground = Color(0xFFDCFCE7),
                        onClick = onOtherAppsClick
                    )

                    SettingsDivider()

                    if (privacyOptionsRequired) {
                        SettingsItem(
                            title = "Postavke privatnosti oglasa",
                            description = "Promijeni odabir privatnosti",
                            icon = Icons.Default.Shield,
                            iconColor = Color(0xFF9333EA),
                            iconBackground = Color(0xFFF3E8FF),
                            onClick = onPrivacyOptionsClick
                        )
                        SettingsDivider()
                    }

                    SettingsItem(
                        title = "Pravila privatnosti",
                        description = "Informacije o zaštiti podataka",
                        icon = Icons.Default.Shield,
                        iconColor = Color(0xFF9333EA),
                        iconBackground = Color(0xFFF3E8FF),
                        onClick = onPrivacyPolicyClick
                    )
                }
            }

            item {

                Text(
                    text = "Autoškola • Izrađeno za buduće vozače",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    color = Color(0xFF94A3B8),
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun SettingsHeaderCard(
    appVersion: String
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = AdvicePrimary
        )
    ) {

        Row(
            modifier = Modifier.padding(18.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFF304763)),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = null,
                    tint = AdviceYellow,
                    modifier = Modifier.size(36.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {

                Text(
                    text = "Autoškola",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Tvoj put do vozačke dozvole",
                    color = Color(0xFFCBD5E1),
                    fontSize = 13.sp
                )

                Text(
                    text = "Verzija $appVersion",
                    color = AdviceYellow,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
private fun SettingsGroup(
    content: @Composable ColumnScope.() -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 0.dp
        )
    ) {

        Column(
            modifier = Modifier.fillMaxWidth(),
            content = content
        )
    }
}

@Composable
private fun SettingsSectionTitle(
    title: String
) {

    Text(
        text = title.uppercase(),
        modifier = Modifier.padding(
            start = 4.dp,
            top = 6.dp
        ),
        color = AdviceSecondaryText,
        fontSize = 12.sp,
        fontWeight = FontWeight.SemiBold,
        letterSpacing = 0.8.sp
    )
}

@Composable
private fun SettingsDivider() {

    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 16.dp),
        thickness = 1.dp,
        color = Color(0xFFE2E8F0)
    )
}

@Composable
private fun SettingsItem(
    title: String,
    description: String,
    icon: ImageVector,
    iconColor: Color,
    iconBackground: Color,
    onClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {

        SettingsItemIcon(
            icon = icon,
            iconColor = iconColor,
            iconBackground = iconBackground
        )

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {

            Text(
                text = title,
                color = AdvicePrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = description,
                color = AdviceSecondaryText,
                fontSize = 13.sp,
                lineHeight = 18.sp
            )
        }

        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = null,
            tint = Color(0xFF94A3B8),
            modifier = Modifier.size(22.dp)
        )
    }
}

@Composable
private fun SettingsSwitchItem(
    title: String,
    description: String,
    icon: ImageVector,
    iconColor: Color,
    iconBackground: Color,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .toggleable(
                value = checked,
                role = Role.Switch,
                onValueChange = onCheckedChange
            )
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {

        SettingsItemIcon(
            icon = icon,
            iconColor = iconColor,
            iconBackground = iconBackground
        )

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {

            Text(
                text = title,
                color = AdvicePrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = description,
                color = AdviceSecondaryText,
                fontSize = 13.sp,
                lineHeight = 18.sp
            )
        }

        Switch(
            checked = checked,
            onCheckedChange = null,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = AdvicePrimary,
                checkedBorderColor = AdvicePrimary,
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = Color(0xFFCBD5E1),
                uncheckedBorderColor = Color.Transparent
            )
        )
    }
}

@Composable
private fun SettingsItemIcon(
    icon: ImageVector,
    iconColor: Color,
    iconBackground: Color
) {

    Box(
        modifier = Modifier
            .size(46.dp)
            .clip(RoundedCornerShape(13.dp))
            .background(iconBackground),
        contentAlignment = Alignment.Center
    ) {

        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconColor,
            modifier = Modifier.size(24.dp)
        )
    }
}