package com.example.roketappui.ui.sereen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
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
                containerColor = MaterialTheme.colorScheme.primary // optional
            ) {
                // Background image inside FAB
                Image(
                    painter = painterResource(id = R.drawable.img_1),
                    contentDescription = "QR",
                    modifier = Modifier
                        .size(56.dp) // same as FAB size
                )
            }
        },
        floatingActionButtonPosition = FabPosition.Center
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            Text("Home Screen")
        }
    }
}
