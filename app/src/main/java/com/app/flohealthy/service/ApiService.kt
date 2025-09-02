package com.app.flohealthy.service

import com.app.flohealthy.model.request.LoginRequest
import com.app.flohealthy.model.request.RegisterRequest
import com.app.flohealthy.model.response.LoginResponse
import com.app.flohealthy.model.response.RegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<RegisterResponse>

    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>
}