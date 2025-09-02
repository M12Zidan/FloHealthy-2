package com.app.flohealthy.service

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

    private const val BASE_URL = "https://flohealthy.vercel.app/"

    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL) // Mengatur base URL
            .addConverterFactory(GsonConverterFactory.create()) // Menggunakan converter Gson
            .build()
            .create(ApiService::class.java) // Membuat implementasi ApiService
    }
}