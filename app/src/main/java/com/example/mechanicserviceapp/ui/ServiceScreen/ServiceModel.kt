package com.example.mechanicserviceapp.ui.ServiceScreen

data class ServiceFormState(
    val customerName: String = "",
    val phoneNumber: String = "",
    val vehicleNumber: String = "",
    val selectedService: String = "",
    val problemDescription: String = "",
    val isFormValid: Boolean = false
)