package com.example.model

data class RecipeReview(
    val id: String,
    val recipeId: String,
    val authorName: String,
    val rating: Int,
    val comment: String,
    val timestampMillis: Long
)
