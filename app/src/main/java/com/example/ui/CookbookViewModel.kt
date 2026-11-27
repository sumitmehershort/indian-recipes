package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.RecipeRepository
import com.example.localization.AppLanguage
import com.example.model.DietarySection
import com.example.model.IndianState
import com.example.model.Recipe
import com.example.model.RecipeCategory
import com.example.model.RecipeReview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CookbookUiState(
    val language: AppLanguage = AppLanguage.ENGLISH,
    val searchQuery: String = "",
    val selectedSection: DietarySection = DietarySection.ALL,
    val selectedCategory: RecipeCategory? = null,
    val selectedState: IndianState? = null,
    val allRecipes: List<Recipe> = emptyList(),
    val favoriteIds: Set<String> = emptySet(),
    val reviewsByRecipeId: Map<String, List<RecipeReview>> = emptyMap(),
    val viewCountsByRecipeId: Map<String, Int> = emptyMap()
) {
    val availableCategories: List<RecipeCategory>
        get() = RecipeCategory.categoriesForSection(selectedSection)

    val sectionRecipes: List<Recipe>
        get() = when (selectedSection) {
            DietarySection.ALL -> allRecipes
            DietarySection.VEG -> allRecipes.filter { it.isVegetarian }
            DietarySection.NON_VEG -> allRecipes.filter { !it.isVegetarian }
        }

    val homeRecipes: List<Recipe>
        get() {
            val trimmed = searchQuery.trim()
            return sectionRecipes.filter { recipe ->
                val matchesCategory = selectedCategory == null || recipe.category == selectedCategory
                val matchesSearch = trimmed.isEmpty() || recipe.title.matchesQuery(trimmed)
                matchesCategory && matchesSearch
            }
        }

    val stateRecipes: List<Recipe>
        get() = sectionRecipes.filter { recipe ->
            selectedState == null || recipe.state == selectedState
        }

    val favoriteRecipes: List<Recipe>
        get() = allRecipes.filter { it.id in favoriteIds }

    val availableStates: List<IndianState>
        get() = IndianState.entries.filter { state ->
            allRecipes.any { it.state == state }
        }

    val topRatedRecipes: List<Recipe>
        get() = sectionRecipes
            .filter { reviewCount(it.id) > 0 }
            .sortedWith(
                compareByDescending<Recipe> { averageRating(it.id) ?: 0.0 }
                    .thenByDescending { reviewCount(it.id) }
                    .thenByDescending { viewCount(it.id) }
            )
            .take(8)

    val trendingRecipes: List<Recipe>
        get() = sectionRecipes
            .filter { activityScore(it) > 0 }
            .sortedWith(
                compareByDescending<Recipe> { activityScore(it) }
                    .thenByDescending { viewCount(it.id) }
                    .thenByDescending { averageRating(it.id) ?: 0.0 }
            )
            .take(8)

    fun countForState(state: IndianState): Int =
        sectionRecipes.count { it.state == state }

    fun reviewsFor(recipeId: String): List<RecipeReview> =
        reviewsByRecipeId[recipeId].orEmpty()

    fun reviewCount(recipeId: String): Int =
        reviewsByRecipeId[recipeId]?.size ?: 0

    fun averageRating(recipeId: String): Double? {
        val reviews = reviewsByRecipeId[recipeId].orEmpty()
        if (reviews.isEmpty()) return null
        return reviews.sumOf { it.rating }.toDouble() / reviews.size
    }

    fun viewCount(recipeId: String): Int =
        viewCountsByRecipeId[recipeId] ?: 0

    fun activityScore(recipe: Recipe): Int {
        val views = viewCount(recipe.id)
        val favBonus = if (recipe.id in favoriteIds) 3 else 0
        val reviews = reviewCount(recipe.id)
        val ratingBonus = if ((averageRating(recipe.id) ?: 0.0) >= 4.0) 2 else 0
        return views + favBonus + (reviews * 2) + ratingBonus
    }
}

class CookbookViewModel(
    private val repository: RecipeRepository
) : ViewModel() {

    private val searchQuery = MutableStateFlow("")
    private val selectedSection = MutableStateFlow(DietarySection.ALL)
    private val selectedCategory = MutableStateFlow<RecipeCategory?>(null)
    private val selectedState = MutableStateFlow<IndianState?>(null)
    private val allRecipes = repository.getAllRecipes()

    private data class FilterInputs(
        val query: String,
        val section: DietarySection,
        val category: RecipeCategory?,
        val state: IndianState?
    )

    private val filterFlow = combine(
        searchQuery,
        selectedSection,
        selectedCategory,
        selectedState
    ) { query, section, category, state ->
        FilterInputs(query, section, category, state)
    }

    val uiState: StateFlow<CookbookUiState> = combine(
        repository.selectedLanguage,
        repository.favoriteIds,
        repository.reviewsByRecipeId,
        repository.viewCountsByRecipeId,
        filterFlow
    ) { language, favorites, reviews, viewCounts, filters ->
        CookbookUiState(
            language = language,
            searchQuery = filters.query,
            selectedSection = filters.section,
            selectedCategory = filters.category,
            selectedState = filters.state,
            allRecipes = allRecipes,
            favoriteIds = favorites,
            reviewsByRecipeId = reviews,
            viewCountsByRecipeId = viewCounts
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = CookbookUiState(allRecipes = allRecipes)
    )

    fun onSearchQueryChange(query: String) {
        searchQuery.value = query
    }

    fun selectSection(section: DietarySection) {
        selectedSection.value = section
        val currentCat = selectedCategory.value
        if (currentCat != null && currentCat !in RecipeCategory.categoriesForSection(section)) {
            selectedCategory.value = null
        }
    }

    fun selectCategory(category: RecipeCategory?) {
        selectedCategory.value = category
    }

    fun selectState(state: IndianState?) {
        selectedState.value = state
    }

    fun resetHomeFilters() {
        searchQuery.value = ""
        selectedSection.value = DietarySection.ALL
        selectedCategory.value = null
    }

    fun toggleFavorite(recipeId: String) {
        viewModelScope.launch {
            repository.toggleFavorite(recipeId)
        }
    }

    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch {
            repository.setLanguage(language)
        }
    }

    fun recordRecipeView(recipeId: String) {
        viewModelScope.launch {
            repository.incrementViewCount(recipeId)
        }
    }

    fun submitReview(
        recipeId: String,
        authorName: String,
        rating: Int,
        comment: String
    ) {
        val clampedRating = rating.coerceIn(1, 5)
        val cleanAuthor = authorName.trim().ifEmpty { "Home Cook" }
        val cleanComment = comment.trim()
        val now = System.currentTimeMillis()
        val review = RecipeReview(
            id = "${recipeId}_${now}",
            recipeId = recipeId,
            authorName = cleanAuthor,
            rating = clampedRating,
            comment = cleanComment,
            timestampMillis = now
        )
        viewModelScope.launch {
            repository.addReview(review)
        }
    }

    fun getRecipeById(recipeId: String): Recipe? = repository.getRecipeById(recipeId)

    class Factory(
        private val repository: RecipeRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(CookbookViewModel::class.java)) {
                return CookbookViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
