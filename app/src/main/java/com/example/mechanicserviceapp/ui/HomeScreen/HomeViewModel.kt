package com.example.mechanicserviceapp.ui.HomeScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mechanicserviceapp.data.MechanicDto
import com.example.mechanicserviceapp.data.MechanicRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: MechanicRepository = MechanicRepository()) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private var masterMechanicsList: List<MechanicDto> = emptyList()

    init {
        fetchMechanics()
    }

    fun fetchMechanics() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            try {
                // Fetch data using repository
                val list = repository.getMechanics()
                masterMechanicsList = list
                _uiState.value = HomeUiState.Success(list)
            } catch (e: Exception) {
                _uiState.value = HomeUiState.Error(e.localizedMessage ?: "Failed to load mechanics")
            }
        }
    }

    fun onSearchQueryChanged(newQuery: String) {
        _searchQuery.value = newQuery
        if (newQuery.isBlank()) {
            _uiState.value = HomeUiState.Success(masterMechanicsList)
        } else {
            val filteredList = masterMechanicsList.filter { mechanic ->
                mechanic.name.contains(newQuery, ignoreCase = true) ||
                        mechanic.location.contains(newQuery, ignoreCase = true) ||
                        mechanic.services.any { it.contains(newQuery, ignoreCase = true) }
            }
            _uiState.value = HomeUiState.Success(filteredList)
        }
    }
}