package com.example.roketappui.ui.sereen.Home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.roketappui.R
@Composable
fun HomeScreen(navController: NavController, drawerState: DrawerState) {

    LaunchedEffect(Unit) {
        drawerState.close()
    }

    Scaffold(
//        floatingActionButton = {
//            FloatingActionButton(
//                onClick = {
//                    navController.navigate("scan")
//                },
//                containerColor = MaterialTheme.colorScheme.primary
//            ) {
//                Image(
//                    painter = painterResource(id = R.drawable.img_1),
//                    contentDescription = "QR",
//                    modifier = Modifier.size(28.dp)
//                )
//            }
//        },
//        floatingActionButtonPosition = FabPosition.Center,
//        containerColor = Color.Transparent,
    ) { paddingValues ->

        // 🔹 Screen background
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF7B1FA2))
                .padding(paddingValues)
        ) {

            Card(
                shape = RoundedCornerShape(
                    topStart = 26.dp,
                    topEnd = 26.dp,
                    bottomStart = 0.dp,
                    bottomEnd = 0.dp
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Service",
                    modifier = Modifier.padding(start = 16.dp),
                    style = MaterialTheme.typography.titleMedium
                )

                RocketHomeScreen(navController)
            }
        }
    }
}

