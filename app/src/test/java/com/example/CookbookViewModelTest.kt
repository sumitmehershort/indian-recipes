package com.example

import com.example.data.LocalRecipeDataSource
import com.example.data.LocalRecipeRepository
import com.example.data.UserPreferencesStore
import com.example.localization.AppLanguage
import com.example.localization.stringsFor
import com.example.model.DietarySection
import com.example.model.IndianState
import com.example.model.RecipeCategory
import com.example.model.RecipeReview
import com.example.ui.CookbookViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

private class InMemoryPreferencesStore : UserPreferencesStore {
    private val _favoriteIds = MutableStateFlow<Set<String>>(emptySet())
    private val _language = MutableStateFlow(AppLanguage.ENGLISH)
    private val _reviews = MutableStateFlow<Map<String, List<RecipeReview>>>(emptyMap())
    private val _viewCounts = MutableStateFlow<Map<String, Int>>(emptyMap())

    override val favoriteRecipeIds: Flow<Set<String>> = _favoriteIds
    override val selectedLanguage: Flow<AppLanguage> = _language
    override val reviewsByRecipeId: Flow<Map<String, List<RecipeReview>>> = _reviews
    override val viewCountsByRecipeId: Flow<Map<String, Int>> = _viewCounts

    override suspend fun toggleFavorite(recipeId: String) {
        val current = _favoriteIds.value
        _favoriteIds.value = if (recipeId in current) current - recipeId else current + recipeId
    }

    override suspend fun setLanguage(language: AppLanguage) {
        _language.value = language
    }

    override suspend fun addReview(review: RecipeReview) {
        val updated = _reviews.value.toMutableMap()
        updated[review.recipeId] = listOf(review) + (updated[review.recipeId] ?: emptyList())
        _reviews.value = updated
    }

    override suspend fun incrementViewCount(recipeId: String) {
        val updated = _viewCounts.value.toMutableMap()
        updated[recipeId] = (updated[recipeId] ?: 0) + 1
        _viewCounts.value = updated
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class CookbookViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `all 28 states, 8 UTs, 12 VEG categories, and 12 NON-VEG categories have valid bilingual recipes`() {
        val recipes = LocalRecipeDataSource.allRecipes
        assertEquals(48, recipes.size)

        // All 36 Indian States and Union Territories are represented
        assertEquals(36, IndianState.entries.size)
        IndianState.entries.forEach { region ->
            assertTrue(
                "Expected at least one recipe for region $region",
                recipes.any { it.state == region }
            )
        }

        // All 12 VEG categories have at least one VEG recipe
        assertEquals(12, RecipeCategory.vegCategories.size)
        val vegRecipes = recipes.filter { it.isVegetarian }
        RecipeCategory.vegCategories.forEach { category ->
            assertTrue(
                "Expected VEG recipe for category $category",
                vegRecipes.any { it.category == category }
            )
        }

        // All 12 NON-VEG categories have at least one NON-VEG recipe
        assertEquals(12, RecipeCategory.nonVegCategories.size)
        val nonVegRecipes = recipes.filter { !it.isVegetarian }
        RecipeCategory.nonVegCategories.forEach { category ->
            assertTrue(
                "Expected NON-VEG recipe for category $category",
                nonVegRecipes.any { it.category == category }
            )
        }

        // All 48 recipes have bilingual titles, ingredients, steps, and valid timings
        recipes.forEach { recipe ->
            assertTrue(recipe.title.get(AppLanguage.ENGLISH).isNotBlank())
            assertTrue(recipe.title.get(AppLanguage.HINDI).isNotBlank())
            assertTrue(recipe.ingredients.isNotEmpty())
            assertTrue(recipe.steps.isNotEmpty())
            assertTrue(recipe.prepTimeMinutes >= 0)
            assertTrue(recipe.servings > 0)
        }
    }

    @Test
    fun `every assigned dish photo is unique and never reused across recipes`() {
        val recipes = LocalRecipeDataSource.allRecipes
        val assignedImages = recipes.mapNotNull { it.imageRes }
        assertEquals(47, assignedImages.size)
        assertEquals(assignedImages.size, assignedImages.distinct().size)
    }

    @Test
    fun `VEG, NON-VEG, ALL section filters and section-specific categories work cleanly`() = runTest(testDispatcher) {
        val viewModel = CookbookViewModel(LocalRecipeRepository(InMemoryPreferencesStore()))
        val collectJob = launch { viewModel.uiState.collect() }
        advanceUntilIdle()

        // Default ALL shows all 48 recipes and all 17 categories
        assertEquals(DietarySection.ALL, viewModel.uiState.value.selectedSection)
        assertEquals(48, viewModel.uiState.value.homeRecipes.size)
        assertEquals(17, viewModel.uiState.value.availableCategories.size)

        // Switch to VEG section -> 12 VEG categories and only vegetarian recipes
        viewModel.selectSection(DietarySection.VEG)
        advanceUntilIdle()
        assertEquals(12, viewModel.uiState.value.availableCategories.size)
        assertTrue(viewModel.uiState.value.homeRecipes.isNotEmpty())
        assertTrue(viewModel.uiState.value.homeRecipes.all { it.isVegetarian })

        // Filter every VEG category
        RecipeCategory.vegCategories.forEach { category ->
            viewModel.selectCategory(category)
            advanceUntilIdle()
            val filtered = viewModel.uiState.value.homeRecipes
            assertTrue("Expected VEG recipes for $category", filtered.isNotEmpty())
            assertTrue(filtered.all { it.isVegetarian && it.category == category })
        }

        // Switching to NON-VEG resets incompatible VEG-only category (e.g. REGIONAL_SPECIAL is shared; test SWEETS_DESSERTS reset)
        viewModel.selectCategory(RecipeCategory.SWEETS_DESSERTS)
        advanceUntilIdle()
        viewModel.selectSection(DietarySection.NON_VEG)
        advanceUntilIdle()
        assertNull(viewModel.uiState.value.selectedCategory)
        assertEquals(12, viewModel.uiState.value.availableCategories.size)
        assertTrue(viewModel.uiState.value.homeRecipes.all { !it.isVegetarian })

        // Filter every NON-VEG category
        RecipeCategory.nonVegCategories.forEach { category ->
            viewModel.selectCategory(category)
            advanceUntilIdle()
            val filtered = viewModel.uiState.value.homeRecipes
            assertTrue("Expected NON-VEG recipes for $category", filtered.isNotEmpty())
            assertTrue(filtered.all { !it.isVegetarian && it.category == category })
        }

        collectJob.cancel()
    }

    @Test
    fun `genuine ratings, reviews, views, favourites, search, states, and Hindi switch work properly`() = runTest(testDispatcher) {
        val viewModel = CookbookViewModel(LocalRecipeRepository(InMemoryPreferencesStore()))
        val collectJob = launch { viewModel.uiState.collect() }
        advanceUntilIdle()

        // Initially no fake Top Rated or Trending items
        assertTrue(viewModel.uiState.value.topRatedRecipes.isEmpty())
        assertTrue(viewModel.uiState.value.trendingRecipes.isEmpty())

        // Submit 1-5 star reviews -> populates Top Rated & Trending based on real user activity
        viewModel.submitReview("butter_chicken", "Sumit", 5, "Rich and authentic!")
        viewModel.submitReview("masala_dosa", "Asha", 4, "Very crispy")
        viewModel.recordRecipeView("masala_dosa")
        viewModel.recordRecipeView("masala_dosa")
        viewModel.toggleFavorite("masala_dosa")
        advanceUntilIdle()

        assertEquals(5.0, viewModel.uiState.value.averageRating("butter_chicken") ?: 0.0, 0.01)
        assertEquals(4.0, viewModel.uiState.value.averageRating("masala_dosa") ?: 0.0, 0.01)
        assertEquals(1, viewModel.uiState.value.reviewCount("butter_chicken"))
        assertEquals(listOf("butter_chicken", "masala_dosa"), viewModel.uiState.value.topRatedRecipes.map { it.id })
        assertTrue("masala_dosa" in viewModel.uiState.value.trendingRecipes.map { it.id })
        assertEquals("masala_dosa", viewModel.uiState.value.trendingRecipes.first().id)

        // All 36 regions resolve recipes
        viewModel.uiState.value.availableStates.forEach { region ->
            viewModel.selectState(region)
            advanceUntilIdle()
            assertTrue("Expected recipes for $region", viewModel.uiState.value.stateRecipes.isNotEmpty())
        }
        viewModel.selectState(null)

        // Bilingual search
        viewModel.onSearchQueryChange("बटर चिकन")
        advanceUntilIdle()
        assertEquals(listOf("butter_chicken"), viewModel.uiState.value.homeRecipes.map { it.id })

        viewModel.resetHomeFilters()
        advanceUntilIdle()
        assertEquals(48, viewModel.uiState.value.homeRecipes.size)

        // Toggle favourites removal
        viewModel.toggleFavorite("masala_dosa")
        advanceUntilIdle()
        assertFalse("masala_dosa" in viewModel.uiState.value.favoriteIds)

        // Language switch
        viewModel.setLanguage(AppLanguage.HINDI)
        advanceUntilIdle()
        val hindiStrings = stringsFor(viewModel.uiState.value.language)
        assertEquals("भारतीय व्यंजन", hindiStrings.appTitle)
        assertTrue(hindiStrings.createdByLabel.contains("Sumit Meher"))

        // Lookup check
        assertNotNull(viewModel.getRecipeById("chhena_poda"))
        assertNotNull(viewModel.getRecipeById("rogan_josh"))

        collectJob.cancel()
    }
}
