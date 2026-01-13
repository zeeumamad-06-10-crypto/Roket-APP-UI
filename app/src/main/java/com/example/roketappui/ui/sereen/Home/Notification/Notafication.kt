package com.example.roketappui.ui.sereen.Home.Notification
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

/**
 * NotificationButton Composable
 * @param onClick lambda for click action
 * @param notificationCount optional badge count
 * @param modifier optional Modifier
 */
@Composable
fun NotificationButton(
    onClick: () -> Unit,
    navController: NavController,
    notificationCount: Int =0 ,
    modifier: Modifier = Modifier,
    iconSize: Dp = 24.dp
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.TopEnd
    ) {
        IconButton(
            onClick = onClick
        ) {
            Icon(
                imageVector = Icons.Default.Notifications, contentDescription = "Notifications",
                tint = Color.White,
                modifier = Modifier.size(iconSize)
            )
        }

        // Badge for unread notifications
        if (notificationCount > 0) {
            Box(
                modifier = Modifier
                    .size(16.dp)
                    .clip(CircleShape)
                    .background(Color.Red)
                    .align(Alignment.TopEnd),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (notificationCount > 99) "99+" else "$notificationCount",
                    color = Color.White,
                    fontSize = 10.sp
                )
            }
        }
    }
}

