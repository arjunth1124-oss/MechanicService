package com.example.mechanicserviceapp

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.mechanicserviceapp.ui.DetailScreen.DetailDirectoryScreen
import com.example.mechanicserviceapp.ui.HomeScreen.HomeDirectoryScreen
import com.example.mechanicserviceapp.ui.ServiceScreen.ServiceDirectoryScreen

@Composable
fun AppScreen() {
    // Current screen state holder
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Home) }

    // Intercept hardware/gesture Back Button press when not on Home screen
    BackHandler(enabled = currentScreen !is Screen.Home) {
        currentScreen = when (currentScreen) {
            is Screen.Service -> Screen.Detail((currentScreen as Screen.Service).mechanicId)
            is Screen.Detail -> Screen.Home
            Screen.Home -> Screen.Home
        }
    }

    // Render screen dynamically based on state
    when (val screen = currentScreen) {
        is Screen.Home -> {
            HomeDirectoryScreen(
                onMechanicClick = { mechanicId ->
                    currentScreen = Screen.Detail(mechanicId)
                }
            )
        }
        is Screen.Detail -> {
            DetailDirectoryScreen(
                mechanicId = screen.mechanicId,
                onRequestServiceClick = { mechanicId ->
                    currentScreen = Screen.Service(mechanicId)
                }
            )
        }
        is Screen.Service -> {
            ServiceDirectoryScreen(
                mechanicId = screen.mechanicId,
                onRequestSuccess = {
                    // Navigate directly back to Home screen after success
                    currentScreen = Screen.Home
                }
            )
        }
    }
}

// Screens available in the ap
sealed class Screen {
    object Home : Screen()
    data class Detail(val mechanicId: String) : Screen()
    data class Service(val mechanicId: String) : Screen()
}