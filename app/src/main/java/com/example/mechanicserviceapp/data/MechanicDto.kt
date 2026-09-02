package com.example.mechanicserviceapp.data

data class MechanicDto(
    val id: String,
    val name: String,
    val rating: Double,
    val distanceKm: Double,
    val location: String,
    val services: List<String>,
    val isOpen: Boolean,
    val address: String,
    val workingHours: String,
    val phoneNumber: String
)