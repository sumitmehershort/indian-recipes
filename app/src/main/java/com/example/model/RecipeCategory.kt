package com.example.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BakeryDining
import androidx.compose.material.icons.rounded.BreakfastDining
import androidx.compose.material.icons.rounded.Cake
import androidx.compose.material.icons.rounded.Celebration
import androidx.compose.material.icons.rounded.DinnerDining
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Egg
import androidx.compose.material.icons.rounded.Fastfood
import androidx.compose.material.icons.rounded.Flatware
import androidx.compose.material.icons.rounded.KebabDining
import androidx.compose.material.icons.rounded.LocalCafe
import androidx.compose.material.icons.rounded.LunchDining
import androidx.compose.material.icons.rounded.RiceBowl
import androidx.compose.material.icons.rounded.SetMeal
import androidx.compose.material.icons.rounded.SoupKitchen
import androidx.compose.material.icons.rounded.Water
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.localization.LocalizedText
import com.example.localization.localized

enum class RecipeCategory(
    val id: String,
    val title: LocalizedText,
    val icon: ImageVector
) {
    BREAKFAST(
        id = "breakfast",
        title = localized(en = "Breakfast", hi = "नाश्ता"),
        icon = Icons.Rounded.BreakfastDining
    ),
    LUNCH(
        id = "lunch",
        title = localized(en = "Lunch", hi = "दोपहर का भोजन"),
        icon = Icons.Rounded.LunchDining
    ),
    DINNER(
        id = "dinner",
        title = localized(en = "Dinner", hi = "रात का भोजन"),
        icon = Icons.Rounded.DinnerDining
    ),
    SNACKS_STREET_FOOD(
        id = "snacks_street_food",
        title = localized(en = "Snacks & Street Food", hi = "स्नैक्स और स्ट्रीट फूड"),
        icon = Icons.Rounded.Fastfood
    ),
    SWEETS_DESSERTS(
        id = "sweets_desserts",
        title = localized(en = "Sweets & Desserts", hi = "मिठाइयाँ और डेज़र्ट"),
        icon = Icons.Rounded.Cake
    ),
    DRINKS(
        id = "drinks",
        title = localized(en = "Drinks", hi = "पेय"),
        icon = Icons.Rounded.LocalCafe
    ),
    RICE_DISHES(
        id = "rice_dishes",
        title = localized(en = "Rice Dishes", hi = "चावल के व्यंजन"),
        icon = Icons.Rounded.RiceBowl
    ),
    BREADS(
        id = "breads",
        title = localized(en = "Breads", hi = "रोटी और पराठे"),
        icon = Icons.Rounded.BakeryDining
    ),
    PICKLES_CHUTNEYS(
        id = "pickles_chutneys",
        title = localized(en = "Pickles & Chutneys", hi = "अचार और चटनी"),
        icon = Icons.Rounded.SoupKitchen
    ),
    FESTIVAL_SPECIAL(
        id = "festival_special",
        title = localized(en = "Festival Special", hi = "त्योहार विशेष"),
        icon = Icons.Rounded.Celebration
    ),
    HEALTHY_FOOD(
        id = "healthy_food",
        title = localized(en = "Healthy Food", hi = "पौष्टिक आहार"),
        icon = Icons.Rounded.Eco
    ),
    REGIONAL_SPECIAL(
        id = "regional_special",
        title = localized(en = "Regional Special", hi = "क्षेत्रीय विशेष"),
        icon = Icons.Rounded.Flatware
    ),
    CHICKEN_RECIPES(
        id = "chicken_recipes",
        title = localized(en = "Chicken Recipes", hi = "चिकन रेसिपी"),
        icon = Icons.Rounded.KebabDining
    ),
    MUTTON_RECIPES(
        id = "mutton_recipes",
        title = localized(en = "Mutton Recipes", hi = "मटन रेसिपी"),
        icon = Icons.Rounded.DinnerDining
    ),
    FISH_RECIPES(
        id = "fish_recipes",
        title = localized(en = "Fish Recipes", hi = "मछली रेसिपी"),
        icon = Icons.Rounded.SetMeal
    ),
    EGG_RECIPES(
        id = "egg_recipes",
        title = localized(en = "Egg Recipes", hi = "अंडा रेसिपी"),
        icon = Icons.Rounded.Egg
    ),
    PRAWNS_SEAFOOD(
        id = "prawns_seafood",
        title = localized(en = "Prawns & Seafood", hi = "झींगा और सीफूड"),
        icon = Icons.Rounded.Water
    );

    companion object {
        val vegCategories: List<RecipeCategory> = listOf(
            BREAKFAST,
            LUNCH,
            DINNER,
            SNACKS_STREET_FOOD,
            SWEETS_DESSERTS,
            DRINKS,
            RICE_DISHES,
            BREADS,
            PICKLES_CHUTNEYS,
            FESTIVAL_SPECIAL,
            HEALTHY_FOOD,
            REGIONAL_SPECIAL
        )

        val nonVegCategories: List<RecipeCategory> = listOf(
            BREAKFAST,
            LUNCH,
            DINNER,
            SNACKS_STREET_FOOD,
            CHICKEN_RECIPES,
            MUTTON_RECIPES,
            FISH_RECIPES,
            EGG_RECIPES,
            PRAWNS_SEAFOOD,
            RICE_DISHES,
            REGIONAL_SPECIAL,
            HEALTHY_FOOD
        )

        fun categoriesForSection(section: DietarySection): List<RecipeCategory> =
            when (section) {
                DietarySection.VEG -> vegCategories
                DietarySection.NON_VEG -> nonVegCategories
                DietarySection.ALL -> entries
            }
    }
}
