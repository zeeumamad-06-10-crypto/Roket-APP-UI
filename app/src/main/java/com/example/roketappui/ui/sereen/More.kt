import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.DrawerState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun MoreScreen(navController: NavController, drawerState: DrawerState) {
    // Open the drawer when this screen is shown
    LaunchedEffect(Unit) {
        drawerState.open()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable {
                navController.navigate("home") {
                    popUpTo("more") { inclusive = true }
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Text(text = "Tap Anywhere to Continue")
    }
}
