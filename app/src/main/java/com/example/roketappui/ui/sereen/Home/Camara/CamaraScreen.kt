package com.example.roketappui.ui.sereen.Home.Camara

// CameraScreen.kt

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.roketappui.nav.Routes

@Composable
fun CameraButton(navController: NavController) {
    IconButton(
        onClick = {
            navController.navigate(Routes.CameraCapture.route) // ✅ correct
        }
    ) {
        Icon(
            imageVector = androidx.compose.material.icons.Icons.Default.AddCircle,
            contentDescription = "Open Camera",
            tint = Color.White
        )
    }
}

@Composable
fun CamaraScreen(navController: NavController) {
    val purpleColor = Color(0xFF89298D)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(purpleColor)
    ) {

        Text(
            text = "Camera Screen",
            color = Color.White,
            modifier = Modifier.align(Alignment.Center)
        )

        // Camera button (top-left)
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(16.dp)
        ) {
            CameraButton(navController)
        }
    }
}
