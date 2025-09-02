package com.app.flohealthy.model.response

data class RegisterResponse(
    val message: String,
    val user: RegisteredUser? = null,
    val error: String? = null
)

data class RegisteredUser(
    val uuid: String,
    val username: String,
    val fullName: String,
    val email: String,
    val gender: String
)