package com.example.recipeapprecovery.presentation.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.recipeapprecovery.presentation.ui.HomeScreen
import com.example.recipeapprecovery.presentation.ui.DetailScreen


@Composable
fun RecipeAppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onNavigateToDetail = { navController.navigate("detail") },
                onNavigateToFavorites = { /* implement if needed */ }
            )
        }
        composable("detail") {
            DetailScreen()
        }
    }
}
