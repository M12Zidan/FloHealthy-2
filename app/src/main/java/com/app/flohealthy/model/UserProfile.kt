package com.app.flohealthy.model

// Data class untuk user profile
data class UserProfile(
    val uuid : String,
    val username: String,
    val fullName: String,
    val email: String,
    val dateOfBirth: String,
    val gender: String,
    val profileImageRes: Int? = null
)