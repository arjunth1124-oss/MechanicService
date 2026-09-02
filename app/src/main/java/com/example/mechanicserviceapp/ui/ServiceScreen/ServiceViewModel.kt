package com.example.mechanicserviceapp.ui.ServiceScreen


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mechanicserviceapp.data.MechanicRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// Data model representing the form payload


// UI State sealed class to handle submission workflow
sealed class ServiceUiState {
    object Idle : ServiceUiState()
    object Submitting : ServiceUiState()
    data class Success(val confirmationMessage: String) : ServiceUiState()
    data class Error(val message: String) : ServiceUiState()
}

class ServiceViewModel(private val repository: MechanicRepository = MechanicRepository()) : ViewModel() {

    // 1. Form Input State
    private val _formState = MutableStateFlow(ServiceFormState())
    val formState: StateFlow<ServiceFormState> = _formState.asStateFlow()

    // 2. Submission Response State
    private val _submissionState = MutableStateFlow<ServiceUiState>(ServiceUiState.Idle)
    val submissionState: StateFlow<ServiceUiState> = _submissionState.asStateFlow()

    fun onCustomerNameChanged(name: String) {
        _formState.value = _formState.value.copy(customerName = name)
        validateForm()
    }

    fun onPhoneNumberChanged(phone: String) {
        _formState.value = _formState.value.copy(phoneNumber = phone)
        validateForm()
    }

    fun onVehicleNumberChanged(vehicle: String) {
        _formState.value = _formState.value.copy(vehicleNumber = vehicle)
        validateForm()
    }

    fun onServiceSelected(service: String) {
        _formState.value = _formState.value.copy(selectedService = service)
        validateForm()
    }

    fun onProblemDescriptionChanged(desc: String) {
        _formState.value = _formState.value.copy(problemDescription = desc)
        validateForm()
    }

    private fun validateForm() {
        val state = _formState.value
        val isValid = state.customerName.isNotBlank() &&
                state.phoneNumber.isNotBlank() &&
                state.vehicleNumber.isNotBlank() &&
                state.selectedService.isNotBlank()

        _formState.value = _formState.value.copy(isFormValid = isValid)
    }

    fun submitServiceRequest(mechanicId: String) {
        if (!_formState.value.isFormValid) return

        viewModelScope.launch {
            _submissionState.value = ServiceUiState.Submitting
            try {
                // Call repository function to submit the form
                val resultMessage = repository.submitRequest(
                    mechanicId = mechanicId,
                    formState = _formState.value
                )
                _submissionState.value = ServiceUiState.Success(resultMessage)
            } catch (e: Exception) {
                _submissionState.value = ServiceUiState.Error(
                    e.localizedMessage ?: "Failed to submit request. Please try again."
                )
            }
        }
    }

    fun resetSubmissionState() {
        _submissionState.value = ServiceUiState.Idle
    }
}