package com.example.recipeapprecovery.di

import android.app.Application
import androidx.room.Room
import com.example.recipeapprecovery.data.RecipeDao
import com.example.recipeapprecovery.data.RecipeDatabase
import com.example.recipeapprecovery.domain.repository.RecipeRepository
import com.example.recipeapprecovery.data.RecipeRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(app: Application): RecipeDatabase {
        return Room.databaseBuilder(
            app,
            RecipeDatabase::class.java,
            "recipe_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideDao(db: RecipeDatabase): RecipeDao {
        return db.recipeDao()
    }

    @Provides
    @Singleton
    fun provideRepository(dao: RecipeDao): RecipeRepository {
        return RecipeRepositoryImpl(dao)
    }
}
