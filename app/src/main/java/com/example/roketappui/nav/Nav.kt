package com.example.roketappui.nav

import MoreScreen
import ScanQRScreen
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.roketappui.resester.SignUpScreen
import com.example.roketappui.ui.screen.service_screen.MobileRechargeScreen
import com.example.roketappui.ui.sereen.Home.Camara.CamaraScreen
import com.example.roketappui.ui.sereen.Home.Camara.CameraCaptureScreen
import com.example.roketappui.ui.sereen.Home.HomeScreen
import com.example.roketappui.ui.sereen.Home.Notification.NotificationListScreen
import com.example.roketappui.ui.sereen.Home.RocketHeader
import com.example.roketappui.ui.sereen.service_screen.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppDrawerWithBottomBar(rootNavController: NavController) {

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

    Scaffold(
        topBar = {
            if (!drawerState.isOpen) {
                RocketHeader(navController, drawerState, scope)
            } else {
                Profile(navController, drawerState, scope)
            }
        },
        bottomBar = {
            BottomNavBar(navController)
        }
    ) { paddingValues ->

        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {

                // ✅ SCROLLABLE DRAWER
                ModalDrawerSheet {
                    val scrollState = rememberScrollState()

                    Column(
                        modifier = Modifier
                            .fillMaxHeight()
                            .verticalScroll(scrollState)
                            .background(Color(0xFFFCFBFC))
                            .padding(vertical = 12.dp)
                    ) {

                        Text(
                            text = "Menu",
                            modifier = Modifier.padding(16.dp),
                            color = Color.White,
                            style = MaterialTheme.typography.titleMedium
                        )

                        drawerItems.forEach { item ->
                            NavigationDrawerItem(
                                label = {
                                    Text(
                                        text = item.title,
                                        color = Color.White
                                    )
                                },
                                selected = false,
                                icon = {
                                    item.icon?.let { icon ->
                                        Icon(
                                            icon,
                                            contentDescription = item.title,
                                            tint = Color.White
                                        )
                                    }
                                },
                                onClick = {
                                    scope.launch { drawerState.close() }
                                    navController.navigate(item.route) {
                                        launchSingleTop = true
                                    }
                                },
                                colors = NavigationDrawerItemDefaults.colors(
                                    selectedContainerColor = Color.White.copy(alpha = 0.15f),
                                    unselectedContainerColor = Color.Transparent
                                ),
                                modifier = Modifier
                                    .padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }
        ) {

            NavHost(
                navController = navController,
                startDestination = Routes.Home.route,
                modifier = Modifier.padding(paddingValues)
            ) {

                composable(Routes.Home.route) {
                    HomeScreen(navController, drawerState)
                }

                composable(Routes.Scan.route) {
                    ScanQRScreen(navController, drawerState)
                }

                composable(Routes.SignUp.route) {
                    SignUpScreen(navController)
                }

                composable(Routes.More.route) {
                    MoreScreen(navController, drawerState)
                }

                composable(Routes.Notification.route) {
                    NotificationListScreen(navController, notifications = emptyList())
                }

                composable(Routes.SendMoney.route) {
                    RocketSendMoneyScreen(navController)
                }

                composable(Routes.MobileRecharge.route) {
                    MobileRechargeScreen(navController)
                }

                composable(Routes.CashOut.route) {
                    CashOutScreen(navController)
                }

                composable(Routes.MerchantPay.route) {
                    MerchantPayScreen(navController)
                }

                composable(Routes.AddMoney.route) {
                    AddMoneyScreen(navController)
                }

                composable(Routes.BillPay.route) {
                    BillPayScreen(navController)
                }

                composable(Routes.FundTransfer.route) {
                    FundTransferScreen(navController)
                }

                composable(Routes.LinkAccountSetup.route) {
                    LinkAccountSetupScreen(navController)
                }

                composable(Routes.LoanEMI.route) {
                    LoanEmiScreen(navController)
                }

                composable(Routes.EToll.route) {
                    ETollScreen(navController)
                }

                composable(Routes.MetroRail.route) {
                    MetroRailScreen(navController)
                }

                composable(Routes.InsurancePlan.route) {
                    InsurancePlanScreen(navController)
                }

                composable(Routes.Binimoy.route) {
                    BinimoyScreen(navController)
                }

                composable(Routes.Donation.route) {
                    DonationScreen(navController)
                }

                composable(Routes.Pension.route) {
                    PensionScreen(navController)
                }

                composable("camera") {
                    CamaraScreen(navController)
                }

                composable("camera_capture") {
                    CameraCaptureScreen(navController)
                }
            }
        }
    }
}
