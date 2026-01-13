package com.example.roketappui.ui.sereen.Home

import androidx.compose.foundation.layout.*

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.roketappui.ui.sereen.Home.Camara.UpdateProfileButton
import com.example.roketappui.ui.sereen.service_screen.AllService


@Composable
fun RocketHomeScreen(navController: NavController){


    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()) // vertical scroll for the whole screen
            .padding(16.dp)
    ) {

        // 3×4 Grid with fixed height
        AllService(gridHeight = 400.dp,navController = navController) // <-- fixed height

        Spacer(modifier = Modifier.height(24.dp))

        // Update Profile button
        UpdateProfileButton( navController = navController)

        Spacer(modifier = Modifier.height(16.dp))

        // Horizontal banner slider
        RocketBannerSlider()
    }
}


