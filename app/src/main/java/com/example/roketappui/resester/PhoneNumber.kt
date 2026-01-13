package com.example.roketappui.resester

import androidx.compose.material3.ExperimentalMaterial3Api

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.example.roketappui.nav.AppDrawerWithBottomBar


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VerifiedNumbersScreen(navController: NavHostController) {
    AppDrawerWithBottomBar(navController)
}


fun maskPhone(phone: String): String {
    if (phone.length < 4) return phone
    return "Roket-${phone.substring(phone.length - 4)}"
}