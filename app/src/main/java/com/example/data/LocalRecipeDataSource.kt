package com.example.data

import com.example.model.Recipe

/**
 * Local in-memory source of bundled Indian recipes covering all 28 States and 8 Union Territories
 * across both Vegetarian and Non-Vegetarian sections.
 */
object LocalRecipeDataSource {
    val allRecipes: List<Recipe> by lazy {
        breakfastAndSnacksRecipes +
            lunchAndDinnerRecipes +
            sweetsAndDrinksRecipes +
            vegRegionalAndSpecialRecipes +
            nonVegNorthAndWestRecipes +
            nonVegEastSouthAndIslandRecipes
    }

    fun getRecipeById(id: String): Recipe? = allRecipes.firstOrNull { it.id == id }
}
