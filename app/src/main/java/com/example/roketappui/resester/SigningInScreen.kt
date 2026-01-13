package com.example.roketappui.resester

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun SigningInScreen() {

    val navController = rememberNavController()

    androidx.compose.foundation.layout.Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFFFF)) // ✅ background color
    ) {
        NavHost(
            navController = navController,
            startDestination = "phone_input"
        ) {
            composable("phone_input") {
                PhoneInputScreenWithPermission(navController)
            }
            composable("otp_verify/{otp}/{phone}") { backStackEntry ->
                val otp = backStackEntry.arguments?.getString("otp") ?: ""
                val phone = backStackEntry.arguments?.getString("phone") ?: ""
                OtpVerifyScreen(navController, otp, phone)
            }
            composable("verified_numbers") {
                VerifiedNumbersScreen(navController)
            }
        }
    }
}
