package com.example.mechanicserviceapp.ui.DetailScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mechanicserviceapp.data.MechanicRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel(private val repository: MechanicRepository = MechanicRepository()) : ViewModel() {

    private val _uiState = MutableStateFlow<DetailModel>(DetailModel.Loading)
    val uiState: StateFlow<DetailModel> = _uiState.asStateFlow()

    fun fetchMechanicDetails(mechanicId: String) {
        viewModelScope.launch {
            _uiState.value = DetailModel.Loading
            try {
                val mechanicDetails = repository.getMechanicById(mechanicId)
                if (mechanicDetails != null) {
                    _uiState.value = DetailModel.Success(mechanicDetails)
                } else {
                    _uiState.value = DetailModel.Error("Mechanic details not found.")
                }
            } catch (e: Exception) {
                _uiState.value = DetailModel.Error(
                    e.localizedMessage ?: "An error occurred while loading details."
                )
            }
        }
    }
}