package com.example.roketappui.resester

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit



// Helper functions
fun generateOtp(phone: String): String {
    // Simple OTP generation (6 digits)
    val random = java.util.Random()
    return (100000 + random.nextInt(900000)).toString()
}


@Composable
fun OtpVerifyScreen(
    navController: NavHostController,
    realOtp: String,
    phone: String
) {
    var otpInput by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var isSuccess by remember { mutableStateOf(false) }
    var timeLeft by remember { mutableStateOf("05:00") }
    var isExpired by remember { mutableStateOf(false) }
    var expiryTime by remember { mutableStateOf(0L) }
    val scope = rememberCoroutineScope()
    val maskedPhone = maskPhone(phone)
    val context = LocalContext.current

    // Get the shared verified numbers list
    val verifiedNumbers = remember { mutableStateListOf<VerifiedNumber>() }

    // Initialize expiry time
    LaunchedEffect(Unit) {
        expiryTime = System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(5)
    }

    // Timer
    LaunchedEffect(Unit) {
        while (true) {
            val remaining = expiryTime - System.currentTimeMillis()
            if (remaining <= 0) {
                timeLeft = "Expired"
                isExpired = true
                if (message.isEmpty()) {
                    message = "OTP has expired. Please request a new one."
                }
                break
            } else {
                val minutes = TimeUnit.MILLISECONDS.toMinutes(remaining)
                val seconds = TimeUnit.MILLISECONDS.toSeconds(remaining) % 60
                timeLeft = String.format("%02d:%02d", minutes, seconds)
            }
            delay(1000)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Verify OTP",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Sent to $maskedPhone",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier.padding(vertical = 8.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isExpired) MaterialTheme.colorScheme.errorContainer
                else MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Text(
                text = if (isExpired) "OTP Expired ⏰" else "Expires in: $timeLeft",
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                fontWeight = FontWeight.Medium,
                color = if (isExpired) MaterialTheme.colorScheme.onErrorContainer
                else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = otpInput,
            onValueChange = {
                otpInput = it.filter { char -> char.isDigit() }
                if (it.length == 6) {
                    scope.launch {
                        if (isExpired) {
                            message = "OTP has expired. Please request a new one."
                            isSuccess = false
                        } else {
                            val isValid = otpInput == realOtp
                            isSuccess = isValid

                            if (isValid) {
                                message = "Access Granted ✅"

                                // Update local list to mark as verified
                                val index = verifiedNumbers.indexOfFirst { it.phone == phone }
                                if (index != -1) {
                                    verifiedNumbers[index] = verifiedNumbers[index].copy(verified = true)
                                } else {
                                    verifiedNumbers.add(VerifiedNumber(phone, true))
                                }

                                // Navigate to verified numbers list after delay
                                delay(1000) // Show success message for 1 second
                                navController.navigate("verified_numbers") {
                                    popUpTo("phone_input") { inclusive = true }
                                }
                            } else {
                                message = "Wrong OTP ❌"
                            }
                        }
                    }
                }
            },
            label = { Text("Enter 6-digit OTP") },
            placeholder = { Text("123456") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            enabled = !isExpired
        )

        // Debug button to show OTP
        Button(
            onClick = {
                Toast.makeText(
                    context,
                    "OTP: $realOtp (For testing only)",
                    Toast.LENGTH_SHORT
                ).show()
            },
            modifier = Modifier.padding(top = 8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
        ) {
            Text("Show OTP (Debug)")
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (message.isNotEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (isSuccess) MaterialTheme.colorScheme.primaryContainer
                    else if (isExpired) MaterialTheme.colorScheme.errorContainer
                    else MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Text(
                    text = message,
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Medium,
                    color = if (isSuccess) MaterialTheme.colorScheme.onPrimaryContainer
                    else MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (isExpired) {
            Button(
                onClick = {
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Request New OTP")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}
