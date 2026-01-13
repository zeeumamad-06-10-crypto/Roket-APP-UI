package com.example.roketappui.nav
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.roketappui.R // Make sure your R import is correct

@Composable
fun BottomNavBar(navController: NavHostController) {



    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clip(RoundedCornerShape(1.dp))
    ) {
        // Background image
        Image(
            painter = painterResource(id = R.drawable.buttomnav),
            contentDescription = "BottomNav Background",
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(0.dp)),
            contentScale = androidx.compose.ui.layout.ContentScale.Crop // Fill the box
        )

        NavigationBar(
            containerColor = Color.Transparent,
            tonalElevation = 0.dp,          // ✅ remove shadow
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(25.dp))
        ) {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            items.forEach { item ->
                NavigationBarItem(
                    selected = currentRoute == item.route,
                    onClick = {
                        if (currentRoute != item.route) {
                            navController.navigate(item.route) {
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                    icon = {
                        item.icon?.let { icon ->
                            Icon(icon, contentDescription = item.title)
                        }
                    },
                    label = { Text(item.title) },

                    // 🔥 IMPORTANT PART
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = Color.Transparent, // ❌ remove selected background
                        selectedIconColor = Color.White,
                        unselectedIconColor = Color.White.copy(alpha = 0.7f),
                        selectedTextColor = Color.White,
                        unselectedTextColor = Color.White.copy(alpha = 0.7f)
                    )
                )
            }
        }

    }
}
