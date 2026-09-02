package com.example.mechanicserviceapp.data

import com.example.mechanicserviceapp.ui.ServiceScreen.ServiceFormState
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

class MechanicRepository {

    // Dummy mock data acting as an API network response
    private val mockMechanics = listOf(
        MechanicDto(
            id = "1",
            name = "Speedy Auto Fix",
            rating = 4.8,
            distanceKm = 1.2,
            location = "Downtown",
            services = listOf("Oil Change", "Brake Repair", "Tire Replacement"),
            isOpen = true,
            address = "123 Main St, Downtown",
            workingHours = "08:00 AM - 07:00 PM",
            phoneNumber = "+1 555-0192"
        ),
        MechanicDto(
            id = "2",
            name = "Precision Mechanics",
            rating = 4.5,
            distanceKm = 3.5,
            location = "Westside",
            services = listOf("Engine Diagnostics", "AC Service", "Battery Check"),
            isOpen = true,
            address = "456 West Ave, Westside",
            workingHours = "09:00 AM - 06:00 PM",
            phoneNumber = "+1 555-0144"
        ),
        MechanicDto(
            id = "3",
            name = "Apex Garage",
            rating = 4.2,
            distanceKm = 5.0,
            location = "North End",
            services = listOf("Transmission", "Suspension", "Oil Change"),
            isOpen = false,
            address = "789 North Blvd, North End",
            workingHours = "08:30 AM - 05:00 PM",
            phoneNumber = "+1 555-0188"
        )
    )

    suspend fun getMechanics(): List<MechanicDto> {
        delay(800.milliseconds) // Simulates API network latency
        return mockMechanics
    }

    suspend fun getMechanicById(id: String): MechanicDto? {
        delay(400.milliseconds)
        return mockMechanics.find { it.id == id }
    }

    suspend fun submitRequest(mechanicId: String, formState: ServiceFormState): String {
        delay(1000.milliseconds)
        return "Booking successful for ${formState.customerName}! Request ID: REQ-${(1000..9999).random()}"
    }
}