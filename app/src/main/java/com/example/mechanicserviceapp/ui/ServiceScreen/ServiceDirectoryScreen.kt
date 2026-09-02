package com.example.mechanicserviceapp.ui.ServiceScreen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServiceDirectoryScreen(
    mechanicId: String,
    viewModel: ServiceViewModel = viewModel(),
    onRequestSuccess: () -> Unit
) {
    val formState by viewModel.formState.collectAsState()
    val submissionState by viewModel.submissionState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Request Service") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Vehicle & Customer Details",
                style = MaterialTheme.typography.titleMedium
            )

            // Customer Name
            OutlinedTextField(
                value = formState.customerName,
                onValueChange = { viewModel.onCustomerNameChanged(it) },
                label = { Text("Customer Name *") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Phone Number
            OutlinedTextField(
                value = formState.phoneNumber,
                onValueChange = { viewModel.onPhoneNumberChanged(it) },
                label = { Text("Phone Number *") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Vehicle Registration Number
            OutlinedTextField(
                value = formState.vehicleNumber,
                onValueChange = { viewModel.onVehicleNumberChanged(it) },
                label = { Text("Vehicle Number *") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Selected Service Type
            OutlinedTextField(
                value = formState.selectedService,
                onValueChange = { viewModel.onServiceSelected(it) },
                label = { Text("Select Service *") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Problem Description
            OutlinedTextField(
                value = formState.problemDescription,
                onValueChange = { viewModel.onProblemDescriptionChanged(it) },
                label = { Text("Problem Description (Optional)") },
                minLines = 3,
                maxLines = 5,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Submit Button
            Button(
                onClick = { viewModel.submitServiceRequest(mechanicId) },
                enabled = formState.isFormValid && submissionState !is ServiceUiState.Submitting,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (submissionState is ServiceUiState.Submitting) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.onPrimary,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text("Submit Booking Request")
                }
            }

            // Handle Submission Alerts and Errors
            when (val state = submissionState) {
                is ServiceUiState.Error -> {
                    Text(
                        text = state.message,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                is ServiceUiState.Success -> {
                    AlertDialog(
                        onDismissRequest = { },
                        confirmButton = {
                            TextButton(
                                onClick = {
                                    viewModel.resetSubmissionState()
                                    onRequestSuccess()
                                }
                            ) {
                                Text("Done")
                            }
                        },
                        title = { Text("Request Confirmed") },
                        text = { Text(state.confirmationMessage) }
                    )
                }
                else -> {}
            }
        }
    }
}