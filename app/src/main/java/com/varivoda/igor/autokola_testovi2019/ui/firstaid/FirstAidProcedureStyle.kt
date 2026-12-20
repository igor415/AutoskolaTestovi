package com.varivoda.igor.autokola_testovi2019.ui.firstaid


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

internal data class FirstAidProcedureStyle(
    val icon: ImageVector,
    val color: Color
)

internal fun getProcedureStyle(
    icon: String
): FirstAidProcedureStyle {

    return when (icon) {

        "PHONE" -> FirstAidProcedureStyle(
            Icons.Outlined.Phone,
            Color(0xFF0891B2)
        )

        "CAR" -> FirstAidProcedureStyle(
            Icons.Outlined.DirectionsCar,
            Color(0xFF2563EB)
        )

        "HEART" -> FirstAidProcedureStyle(
            Icons.Outlined.FavoriteBorder,
            Color(0xFFDC2626)
        )

        "AED" -> FirstAidProcedureStyle(
            Icons.Outlined.Bolt,
            Color(0xFF16A34A)
        )

        "PERSON" -> FirstAidProcedureStyle(
            Icons.Outlined.Person,
            Color(0xFF2563EB)
        )

        "BLOOD" -> FirstAidProcedureStyle(
            Icons.Outlined.WaterDrop,
            Color(0xFFDC2626)
        )

        "WIND" -> FirstAidProcedureStyle(
            Icons.Outlined.Air,
            Color(0xFF7C3AED)
        )

        "FIRE" -> FirstAidProcedureStyle(
            Icons.Outlined.LocalFireDepartment,
            Color(0xFFEA580C)
        )

        "BONE" -> FirstAidProcedureStyle(
            Icons.Outlined.AccessibilityNew,
            Color(0xFFD97706)
        )

        "BANDAGE" -> FirstAidProcedureStyle(
            Icons.Outlined.Healing,
            Color(0xFF16A34A)
        )

        "WARNING" -> FirstAidProcedureStyle(
            Icons.Outlined.WarningAmber,
            Color(0xFFD97706)
        )

        else -> FirstAidProcedureStyle(
            Icons.Outlined.MedicalServices,
            Color(0xFFDC2626)
        )
    }
}