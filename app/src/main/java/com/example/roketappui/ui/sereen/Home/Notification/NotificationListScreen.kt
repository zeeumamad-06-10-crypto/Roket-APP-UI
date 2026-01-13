package com.example.roketappui.ui.sereen.Home.Notification
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.roketappui.ui.components.NotificationItem


@Composable
fun NotificationListScreen(navController: NavController, notifications: List<Notification>) {
    val purpleColor = Color(0xFF89298D)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(purpleColor)
    ) {
        if (notifications.isEmpty()) {
            // Show empty message
            Text(
                text = "No notifications",
                color = Color.White,
                modifier = Modifier.align(Alignment.Center)
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(vertical = 8.dp)
            ) {
                items(notifications) { notification ->
                    NotificationItem(notification = notification)
                }
            }
        }
    }
}
