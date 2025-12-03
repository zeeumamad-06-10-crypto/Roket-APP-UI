package com.example.roketappui.nav

import MoreScreen
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


import com.example.roketappui.ui.sereen.HomeScreen
import com.example.roketappui.ui.sereen.RocketHeader


import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppDrawerWithBottomBar(navController: NavController) {

    val navController = rememberNavController()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val drawerItems = listOf(
        NavDataClass("Home", Routes.Home.route, Icons.Default.Home),

        NavDataClass("Balance", Routes.Scan.route, Icons.Default.Add),
        NavDataClass("Mini Statement", Routes.Scan.route, Icons.Default.Add),
        NavDataClass("Transaction Limits", Routes.Scan.route, Icons.Default.Add),
        NavDataClass("Service Charge", Routes.Scan.route, Icons.Default.Add),
        NavDataClass("My QR", Routes.Scan.route, Icons.Default.Add),
        NavDataClass("Store Location", Routes.SignUp.route, Icons.Default.LocationOn),
        NavDataClass("About Us", Routes.SignUp.route, Icons.Default.Lock),
        NavDataClass("Contact Us", Routes.SignUp.route, Icons.Default.Call),
        NavDataClass("Complain/ Feedback", Routes.SignUp.route, Icons.Default.Lock),
        NavDataClass("LogOUt", Routes.SignIn.route, Icons.Default.Lock),
        NavDataClass("Sign Up", Routes.SignUp.route, Icons.Default.Lock),


        )

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    "Navigation",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(16.dp)
                )
                drawerItems.forEach { item ->
                    NavigationDrawerItem(
                        label = { Text(item.title) },
                        selected = false,
                        icon = { Icon(item.icon, contentDescription = item.title) },
                        onClick = {
                            scope.launch { drawerState.close() }
                            navController.navigate(item.route) {
                                launchSingleTop = true
                            }
                        }
                    )
                }
            }
        }
    ) {


        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Welcome To Roket") },
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch { drawerState.open() }
                        }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    }
                )

                RocketHeader()
            },
            bottomBar = {
                BottomNavBar(navController)
            }
        ) { paddingValues ->

            NavHost(
                navController = navController,
                startDestination = Routes.Home.route,
                modifier = Modifier.padding(paddingValues)
            ) {

                composable(Routes.Home.route) {
                    HomeScreen(navController)
                }


                composable(Routes.Scan.route) {
                    ScanQR()
                }

                composable(Routes.SignIn.route) {
                    SigningInScreen(navController)
                }

                composable(Routes.SignUp.route) {
                    SignUpScreen(navController)
                }

                composable(Routes.More.route) {
                    MoreScreen(navController,drawerState)

                }

            }
        }
    }
}




