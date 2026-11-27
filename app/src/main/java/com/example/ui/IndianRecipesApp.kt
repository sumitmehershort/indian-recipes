package com.example.ui

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.localization.stringsFor
import com.example.ui.components.CookbookTopBar
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.FavouritesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.RecipeDetailScreen
import com.example.ui.screens.StatesScreen
import com.example.ui.theme.IndianRecipesTheme

object NavRoutes {
    const val HOME = "home"
    const val STATES = "states"
    const val FAVOURITES = "favourites"
    const val ABOUT = "about"
    const val RECIPE_DETAIL = "recipe_detail/{recipeId}"

    fun recipeDetail(recipeId: String): String = "recipe_detail/$recipeId"
}

private enum class TopLevelTab(
    val route: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME(NavRoutes.HOME, Icons.Filled.Home, Icons.Outlined.Home),
    STATES(NavRoutes.STATES, Icons.Filled.LocationOn, Icons.Outlined.LocationOn),
    FAVOURITES(NavRoutes.FAVOURITES, Icons.Filled.Favorite, Icons.Outlined.FavoriteBorder),
    ABOUT(NavRoutes.ABOUT, Icons.Filled.Info, Icons.Outlined.Info)
}

@Composable
fun IndianRecipesApp(
    viewModel: CookbookViewModel
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val strings = stringsFor(uiState.language)
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val showTopLevelChrome = currentRoute in TopLevelTab.entries.map { it.route }

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun navigateToRecipe(recipeId: String) {
        navController.navigate(NavRoutes.recipeDetail(recipeId)) {
            launchSingleTop = true
        }
    }

    fun navigateBackFromDetail() {
        if (navController.currentBackStackEntry?.destination?.route == NavRoutes.RECIPE_DETAIL) {
            navController.popBackStack()
        }
    }

    IndianRecipesTheme(language = uiState.language) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavigationRail = maxWidth >= 600.dp

            Row(modifier = Modifier.fillMaxSize()) {
                if (showTopLevelChrome && useNavigationRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        TopLevelTab.entries.forEach { tab ->
                            val selected = currentRoute == tab.route
                            val label = when (tab) {
                                TopLevelTab.HOME -> strings.navHome
                                TopLevelTab.STATES -> strings.navStates
                                TopLevelTab.FAVOURITES -> strings.navFavourites
                                TopLevelTab.ABOUT -> strings.navAbout
                            }
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    TabIcon(
                                        tab = tab,
                                        selected = selected,
                                        favoriteCount = uiState.favoriteIds.size
                                    )
                                },
                                label = { Text(text = label) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                ),
                                modifier = Modifier.testTag("nav_tab_${tab.route}")
                            )
                        }
                    }
                }

                Scaffold(
                    modifier = Modifier.weight(1f),
                    contentWindowInsets = WindowInsets(0, 0, 0, 0),
                    topBar = {
                        if (showTopLevelChrome) {
                            CookbookTopBar(
                                title = strings.appTitle,
                                language = uiState.language,
                                strings = strings,
                                onLanguageSelected = viewModel::setLanguage
                            )
                        }
                    },
                    bottomBar = {
                        if (showTopLevelChrome && !useNavigationRail) {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surface,
                                tonalElevation = 4.dp
                            ) {
                                TopLevelTab.entries.forEach { tab ->
                                    val selected = currentRoute == tab.route
                                    val label = when (tab) {
                                        TopLevelTab.HOME -> strings.navHome
                                        TopLevelTab.STATES -> strings.navStates
                                        TopLevelTab.FAVOURITES -> strings.navFavourites
                                        TopLevelTab.ABOUT -> strings.navAbout
                                    }
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { navigateToTab(tab.route) },
                                        icon = {
                                            TabIcon(
                                                tab = tab,
                                                selected = selected,
                                                favoriteCount = uiState.favoriteIds.size
                                            )
                                        },
                                        label = { Text(text = label) },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                            selectedTextColor = MaterialTheme.colorScheme.primary,
                                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                        ),
                                        modifier = Modifier.testTag("nav_tab_${tab.route}")
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = NavRoutes.HOME,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        composable(NavRoutes.HOME) {
                            HomeScreen(
                                uiState = uiState,
                                strings = strings,
                                onSearchQueryChange = viewModel::onSearchQueryChange,
                                onSectionSelected = viewModel::selectSection,
                                onCategorySelected = viewModel::selectCategory,
                                onResetFilters = viewModel::resetHomeFilters,
                                onNavigateToStates = { navigateToTab(NavRoutes.STATES) },
                                onRecipeClick = ::navigateToRecipe,
                                onToggleFavorite = viewModel::toggleFavorite
                            )
                        }

                        composable(NavRoutes.STATES) {
                            StatesScreen(
                                uiState = uiState,
                                strings = strings,
                                onSectionSelected = viewModel::selectSection,
                                onStateSelected = viewModel::selectState,
                                onRecipeClick = ::navigateToRecipe,
                                onToggleFavorite = viewModel::toggleFavorite
                            )
                        }

                        composable(NavRoutes.FAVOURITES) {
                            FavouritesScreen(
                                uiState = uiState,
                                strings = strings,
                                onBrowseRecipes = { navigateToTab(NavRoutes.HOME) },
                                onRecipeClick = ::navigateToRecipe,
                                onToggleFavorite = viewModel::toggleFavorite
                            )
                        }

                        composable(NavRoutes.ABOUT) {
                            AboutScreen(
                                uiState = uiState,
                                strings = strings,
                                onLanguageSelected = viewModel::setLanguage
                            )
                        }

                        composable(
                            route = NavRoutes.RECIPE_DETAIL,
                            arguments = listOf(navArgument("recipeId") { type = NavType.StringType })
                        ) { entry ->
                            val recipeId = entry.arguments?.getString("recipeId").orEmpty()
                            val recipe = viewModel.getRecipeById(recipeId)
                            if (recipe != null) {
                                RecipeDetailScreen(
                                    recipe = recipe,
                                    language = uiState.language,
                                    strings = strings,
                                    isFavorite = recipe.id in uiState.favoriteIds,
                                    reviews = uiState.reviewsFor(recipe.id),
                                    averageRating = uiState.averageRating(recipe.id),
                                    viewCount = uiState.viewCount(recipe.id),
                                    onRecordView = { viewModel.recordRecipeView(recipe.id) },
                                    onBack = ::navigateBackFromDetail,
                                    onToggleFavorite = { viewModel.toggleFavorite(recipe.id) },
                                    onLanguageSelected = viewModel::setLanguage,
                                    onSubmitReview = { author, rating, comment ->
                                        viewModel.submitReview(recipe.id, author, rating, comment)
                                    }
                                )
                            } else {
                                LaunchedEffect(recipeId) {
                                    navigateBackFromDetail()
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TabIcon(
    tab: TopLevelTab,
    selected: Boolean,
    favoriteCount: Int
) {
    val icon = if (selected) tab.selectedIcon else tab.unselectedIcon
    if (tab == TopLevelTab.FAVOURITES && favoriteCount > 0) {
        BadgedBox(
            badge = {
                Badge(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Text(text = favoriteCount.toString())
                }
            }
        ) {
            Icon(imageVector = icon, contentDescription = null)
        }
    } else {
        Icon(imageVector = icon, contentDescription = null)
    }
}
