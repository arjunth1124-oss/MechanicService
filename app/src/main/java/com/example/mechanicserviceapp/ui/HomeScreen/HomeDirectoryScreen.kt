package com.example.mechanicserviceapp.ui.HomeScreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mechanicserviceapp.data.MechanicDto
import com.example.mechanicserviceapp.BuildConfig
import com.example.mechanicserviceapp.ui.ads.AdBanner

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeDirectoryScreen(
    viewModel: HomeViewModel = viewModel(),
    onMechanicClick: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Mechanic Directory") })
        },
        bottomBar = {
            // MS-1: banner ad pinned to the bottom, never covers the mechanic list
            AdBanner(adUnitId = BuildConfig.BANNER_AD_UNIT_ID)
        }

    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Search Bar Input
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.onSearchQueryChanged(it) },
                label = { Text("Search by garage, location, or service") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            )

            // Render Content based on state
            when (val state = uiState) {
                is HomeUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
                is HomeUiState.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Error: ${state.message}",
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
                is HomeUiState.Success -> {
                    if (state.mechanics.isEmpty()) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("No mechanics found matching your search.")
                        }
                    } else {
                        // Efficient Scrollable List using LazyColumn
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(
                                items = state.mechanics,
                                key = { mechanic -> mechanic.id }
                            ) { mechanic ->
                                MechanicCardItem(
                                    mechanic = mechanic,
                                    onClick = { onMechanicClick(mechanic.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MechanicCardItem(
    mechanic: MechanicDto,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = mechanic.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = if (mechanic.isOpen) "OPEN" else "CLOSED",
                    color = if (mechanic.isOpen) Color(0xFF2E7D32) else Color.Red,
                    style = MaterialTheme.typography.labelMedium
                )
            }

            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "⭐ ${mechanic.rating}  •  ${mechanic.distanceKm} km away",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Location: ${mechanic.location}",
                style = MaterialTheme.typography.bodySmall
            )

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Services: ${mechanic.services.joinToString(", ")}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}