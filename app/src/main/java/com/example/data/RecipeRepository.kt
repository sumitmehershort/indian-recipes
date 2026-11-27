package com.example.data

import com.example.localization.AppLanguage
import com.example.model.Recipe
import com.example.model.RecipeReview
import kotlinx.coroutines.flow.Flow

interface RecipeRepository {
    fun getAllRecipes(): List<Recipe>
    fun getRecipeById(id: String): Recipe?
    val favoriteIds: Flow<Set<String>>
    val selectedLanguage: Flow<AppLanguage>
    val reviewsByRecipeId: Flow<Map<String, List<RecipeReview>>>
    val viewCountsByRecipeId: Flow<Map<String, Int>>
    suspend fun toggleFavorite(recipeId: String)
    suspend fun setLanguage(language: AppLanguage)
    suspend fun addReview(review: RecipeReview)
    suspend fun incrementViewCount(recipeId: String)
}

class LocalRecipeRepository(
    private val preferencesStore: UserPreferencesStore,
    private val dataSource: LocalRecipeDataSource = LocalRecipeDataSource
) : RecipeRepository {

    override fun getAllRecipes(): List<Recipe> = dataSource.allRecipes

    override fun getRecipeById(id: String): Recipe? = dataSource.getRecipeById(id)

    override val favoriteIds: Flow<Set<String>> = preferencesStore.favoriteRecipeIds

    override val selectedLanguage: Flow<AppLanguage> = preferencesStore.selectedLanguage

    override val reviewsByRecipeId: Flow<Map<String, List<RecipeReview>>> =
        preferencesStore.reviewsByRecipeId

    override val viewCountsByRecipeId: Flow<Map<String, Int>> =
        preferencesStore.viewCountsByRecipeId

    override suspend fun toggleFavorite(recipeId: String) {
        preferencesStore.toggleFavorite(recipeId)
    }

    override suspend fun setLanguage(language: AppLanguage) {
        preferencesStore.setLanguage(language)
    }

    override suspend fun addReview(review: RecipeReview) {
        preferencesStore.addReview(review)
    }

    override suspend fun incrementViewCount(recipeId: String) {
        preferencesStore.incrementViewCount(recipeId)
    }
}
