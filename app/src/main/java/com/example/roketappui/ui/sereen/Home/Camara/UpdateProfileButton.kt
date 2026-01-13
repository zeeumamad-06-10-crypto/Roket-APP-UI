package com.example.roketappui.ui.sereen.Home.Camara

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.roketappui.nav.Routes
@Composable
fun UpdateProfileButton(navController: NavController) {
    Button(
        onClick = {
            navController.navigate("camera_capture") // correct route
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 5.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
        shape = RoundedCornerShape(10.dp)
    ) {
        Text(
            text = "UPDATE YOUR PROFILE",
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}
