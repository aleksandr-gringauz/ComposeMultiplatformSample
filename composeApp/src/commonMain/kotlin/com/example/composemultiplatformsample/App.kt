package com.example.composemultiplatformsample

import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.composemultiplatformsample.navigation.DetailsScreen
import com.example.composemultiplatformsample.navigation.HomeScreen
import com.example.composemultiplatformsample.navigation.SettingsScreen

@Composable
fun App() {
    MaterialTheme {
        Surface(modifier = Modifier.safeContentPadding()) {
            val navController = rememberNavController()

            NavHost(navController = navController, startDestination = "home") {
                composable("home") {
                    HomeScreen(
                        onNavigateToDetails = { navController.navigate("details") },
                        onNavigateToSettings = { navController.navigate("settings") }
                    )
                }
                composable("details") {
                    DetailsScreen(onBack = { navController.popBackStack() })
                }
                composable("settings") {
                    SettingsScreen(onBack = { navController.popBackStack() })
                }
            }
        }
    }
}