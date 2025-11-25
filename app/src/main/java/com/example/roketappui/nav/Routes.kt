package com.example.roketappui.nav

sealed class Routes(val route: String) {
    object Home : Routes("home")
    object SignIn : Routes("sign_in")
    object SignUp : Routes("sign_up")
    object More : Routes("more")

    object Scan : Routes("scan")
}
