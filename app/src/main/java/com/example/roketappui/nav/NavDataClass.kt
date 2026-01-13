package com.example.roketappui.nav

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class NavDataClass(
    val title: String,
    val route: String,
    val icon: ImageVector? = null,
    val color: Color = Color.Green // Jetpack Compose Color
)
