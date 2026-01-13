package com.example.roketappui.ui.screen.service_screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.google.accompanist.systemuicontroller.rememberSystemUiController

// Reusable wrapper for full-screen purple background + status bar
@Composable
fun FullScreenPurple(content: @Composable () -> Unit) {
    val systemUiController = rememberSystemUiController()
    val purpleColor = Color(0xFF89298D)

    // Set the status bar color to purple
    systemUiController.setStatusBarColor(
        color = purpleColor,
        darkIcons = false // light icons for dark purple
    )

    // Full screen purple background
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(purpleColor)
    ) {
        content()
    }
}

@Composable
fun MobileRechargeScreen(
    navController: NavController
) {
    FullScreenPurple {
        // Centered content inside the purple background
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Mobile Recharge",
                color = Color.White // readable on purple
            )
        }
    }
}
