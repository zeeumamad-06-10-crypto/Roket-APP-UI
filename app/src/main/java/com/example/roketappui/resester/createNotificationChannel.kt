package com.example.roketappui.resester




// Data class for storing verified numbers
data class VerifiedNumber(
    val phone: String,
    val verified: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)