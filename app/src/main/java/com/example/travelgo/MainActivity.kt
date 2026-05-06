package com.example.travelgo

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "get_started") {

        composable("get_started") {
            GetStartedScreen(
                onNavigateToLogin = { navController.navigate("login") }
            )
        }

        // Rute Login kita perbarui
        composable("login") {
            LoginScreen(
                onNavigateToRegister = { navController.navigate("register") },
                onNavigateToHome = { navController.navigate("home") }
            )
        }

        // Siapkan rute kosong untuk Register yang akan kita buat nanti
        composable("register") {
            // Nanti RegisterScreen() taruh sini
        }

        // Siapkan rute kosong untuk Home yang akan kita buat nanti
        composable("home") {
            // Nanti HomeScreen() taruh sini
        }
    }
}