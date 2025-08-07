package com.example.recipeapprecovery.data

import com.example.recipeapprecovery.domain.repository.RecipeRepository
import com.example.recipeapprecovery.data.RecipeDao
import com.example.recipeapprecovery.data.Recipe
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class RecipeRepositoryImpl @Inject constructor(
    private val dao: RecipeDao
) : RecipeRepository {

    override fun getAllRecipes(): Flow<List<Recipe>> {
        return dao.getAllRecipes()
    }

    override suspend fun insertRecipe(recipe: Recipe) {
        dao.insert(recipe)
    }

    override suspend fun deleteRecipe(recipe: Recipe) {
        dao.delete(recipe)
    }
}
