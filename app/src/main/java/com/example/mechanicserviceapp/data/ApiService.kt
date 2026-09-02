package com.example.mechanicserviceapp.data

import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<MechanicDto>
}