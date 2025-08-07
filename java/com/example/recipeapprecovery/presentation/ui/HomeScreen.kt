package com.example.recipeapprecovery.presentation.ui

import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.runtime.Composable
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.BottomAppBar
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToDetail: () -> Unit,
    onNavigateToFavorites: () -> Unit,
    viewModel: RecipeViewModel = viewModel()
) {

    val recipes = viewModel.recipes.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Recipe App") })
        },
        bottomBar = {
            BottomAppBar {
                Button(onClick = onNavigateToFavorites, modifier = Modifier.weight(1f)) {
                    Text("Favorites")
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            items(recipes.value) { recipe ->
                RecipeCard(
                    title = recipe.title,
                    imageUrl = recipe.imageUrl,
                    onClick = onNavigateToDetail
                )
            }
        }
    }
}

