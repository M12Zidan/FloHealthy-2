package com.app.flohealthy.model.request

data class RegisterRequest(
    val username: String,
    val password: String,
    val fullName: String,
    val gender: String,
    val email: String,
    val dateOfBirth: String
)