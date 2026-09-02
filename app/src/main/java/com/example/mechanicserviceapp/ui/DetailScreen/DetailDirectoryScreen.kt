package com.example.mechanicserviceapp.ui.DetailScreen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailDirectoryScreen(
    mechanicId: String,
    viewModel: DetailViewModel = viewModel(),
    onRequestServiceClick: (String) -> Unit
) {
    // Fetch details whenever mechanicId is updated
    LaunchedEffect(mechanicId) {
        viewModel.fetchMechanicDetails(mechanicId)
    }

    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Mechanic Profile") })
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            when (val state = uiState) {
                is DetailModel.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                is DetailModel.Error -> {
                    Text(
                        text = "Error: ${state.message}",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                is DetailModel.Success -> {
                    val mechanic = state.mechanic

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                    ) {
                        // Header section
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = mechanic.name,
                                style = MaterialTheme.typography.headlineMedium
                            )
                            Text(
                                text = if (mechanic.isOpen) "OPEN NOW" else "CLOSED",
                                color = if (mechanic.isOpen) Color(0xFF2E7D32) else Color.Red,
                                style = MaterialTheme.typography.labelLarge
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "⭐ Rating: ${mechanic.rating} / 5.0",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Divider(modifier = Modifier.padding(vertical = 16.dp))

                        // Details list
                        Text(
                            text = "Garage Address:",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = mechanic.address,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )

                        Text(
                            text = "Working Hours:",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = mechanic.workingHours,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )

                        Text(
                            text = "Contact Phone:",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = mechanic.phoneNumber,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )

                        Text(
                            text = "Available Services:",
                            style = MaterialTheme.typography.titleSmall
                        )
                        mechanic.services.forEach { service ->
                            Text(
                                text = "• $service",
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(start = 8.dp, top = 2.dp)
                            )
                        }

                        Spacer(modifier = Modifier.weight(1f))
                        Spacer(modifier = Modifier.height(24.dp))

                        // Request Service Navigation Button
                        Button(
                            onClick = { onRequestServiceClick(mechanic.id) },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Request Vehicle Service")
                        }
                    }
                }
            }
        }
    }
}