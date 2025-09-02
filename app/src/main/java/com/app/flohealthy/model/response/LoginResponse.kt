package com.app.flohealthy.model.response

import com.google.gson.Gson
import okhttp3.ResponseBody

data class LoginResponse(
    val message: String? = null,
    val token: String? = null,
    val user: UserData? = null,
    val error: String? = null
)

data class UserData(
    val uuid: String,
    val username: String,
    val fullName: String,
    val email: String,
    val gender: String,
    val dateOfBirth: String
)



fun parseErrorBody(errorBody: ResponseBody?): LoginResponse? {
    return try {
        val gson = Gson()
        gson.fromJson(errorBody?.charStream(), LoginResponse::class.java)
    } catch (e: Exception) {
        null
    }
}