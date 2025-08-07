package com.example.recipeapprecovery.presentation.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class Recipe(
    val id: Int,
    val title: String,
    val imageUrl: String
)

class RecipeViewModel : ViewModel() {
    private val _recipes = MutableStateFlow(
        listOf(
            Recipe(1, "Spaghetti Bolognese", "https://source.unsplash.com/400x300/?spaghetti"),
            Recipe(2, "Chicken Stir Fry", "https://source.unsplash.com/400x300/?chicken"),
            Recipe(3, "Pancakes", "https://source.unsplash.com/400x300/?pancakes")
        )
    )
    val recipes: StateFlow<List<Recipe>> = _recipes
}
