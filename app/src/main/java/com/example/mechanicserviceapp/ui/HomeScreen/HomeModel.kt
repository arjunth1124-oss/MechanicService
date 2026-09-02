package com.example.mechanicserviceapp.ui.HomeScreen

import com.example.mechanicserviceapp.data.MechanicDto

sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(val mechanics: List<MechanicDto>) : HomeUiState()
    data class Error(val message: String) : HomeUiState()
}