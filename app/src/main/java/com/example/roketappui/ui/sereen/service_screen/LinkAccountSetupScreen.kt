package com.example.roketappui.ui.sereen.service_screen

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.roketappui.ui.sereen.Home.Camara.CamaraScreen
import com.example.roketappui.ui.sereen.Home.Camara.CameraCaptureScreen

@Composable
fun LinkAccountSetupScreen(navController: NavController) {
    CameraCaptureScreen(navController = navController)
}
