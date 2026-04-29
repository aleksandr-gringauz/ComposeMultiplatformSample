package com.example.composemultiplatformsample

import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.somefeature.DetailsScreen
import com.example.somefeature.HomeScreen
import com.example.somefeature.SettingsScreen

@Composable
fun App() {
    MaterialTheme {
        Surface(modifier = Modifier.safeContentPadding()) {
            val navController = rememberNavController()
            val greeting = remember { Greeting().greet() }

            NavHost(navController = navController, startDestination = "home") {
                composable("home") {
                    HomeScreen(
                        greeting = greeting,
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