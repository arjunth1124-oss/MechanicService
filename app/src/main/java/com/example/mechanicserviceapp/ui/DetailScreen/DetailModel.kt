package com.example.mechanicserviceapp.ui.DetailScreen

import com.example.mechanicserviceapp.data.MechanicDto

sealed class DetailModel {
    object Loading : DetailModel()
    data class Success(val mechanic: MechanicDto) : DetailModel()
    data class Error(val message: String) : DetailModel()
}