package com.example.model

import androidx.annotation.DrawableRes
import com.example.localization.LocalizedText

data class Ingredient(
    val name: LocalizedText,
    val quantity: LocalizedText
)

data class Recipe(
    val id: String,
    val title: LocalizedText,
    val shortDescription: LocalizedText,
    val category: RecipeCategory,
    val state: IndianState,
    @DrawableRes val imageRes: Int? = null,
    val prepTimeMinutes: Int,
    val cookTimeMinutes: Int,
    val servings: Int,
    val isVegetarian: Boolean = true,
    val ingredients: List<Ingredient>,
    val steps: List<LocalizedText>,
    val isFeatured: Boolean = false
) {
    val dietarySection: DietarySection
        get() = if (isVegetarian) DietarySection.VEG else DietarySection.NON_VEG
}
