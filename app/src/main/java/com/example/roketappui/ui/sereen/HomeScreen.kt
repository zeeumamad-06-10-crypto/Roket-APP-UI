package com.example.roketappui.ui.sereen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.roketappui.R

@Composable
fun HomeScreen(navController: NavController) {

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate("notes")
                },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_1),
                    contentDescription = "QR",
                    modifier = Modifier.size(56.dp)
                )
            }
        },
        floatingActionButtonPosition = FabPosition.Center
    ) { innerPadding ->

        // Place your RocketHomeScreen inside Scaffold content
        Box(modifier = Modifier.padding(innerPadding)) {
            RocketHomeScreen()
        }
    }
}
