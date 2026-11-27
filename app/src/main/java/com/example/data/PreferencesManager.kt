package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.localization.AppLanguage
import com.example.model.RecipeReview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject

private val Context.cookbookDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "indian_recipes_prefs"
)

interface UserPreferencesStore {
    val favoriteRecipeIds: Flow<Set<String>>
    val selectedLanguage: Flow<AppLanguage>
    val reviewsByRecipeId: Flow<Map<String, List<RecipeReview>>>
    val viewCountsByRecipeId: Flow<Map<String, Int>>
    suspend fun toggleFavorite(recipeId: String)
    suspend fun setLanguage(language: AppLanguage)
    suspend fun addReview(review: RecipeReview)
    suspend fun incrementViewCount(recipeId: String)
}

class DataStorePreferencesManager(
    private val context: Context
) : UserPreferencesStore {

    private object Keys {
        val FAVORITE_IDS = stringSetPreferencesKey("favorite_recipe_ids")
        val SELECTED_LANGUAGE = stringPreferencesKey("selected_language")
        val REVIEWS_JSON = stringPreferencesKey("recipe_reviews_json")
        val VIEW_COUNTS_JSON = stringPreferencesKey("recipe_view_counts_json")
    }

    override val favoriteRecipeIds: Flow<Set<String>> =
        context.cookbookDataStore.data.map { prefs ->
            prefs[Keys.FAVORITE_IDS] ?: emptySet()
        }

    override val selectedLanguage: Flow<AppLanguage> =
        context.cookbookDataStore.data.map { prefs ->
            AppLanguage.fromCode(prefs[Keys.SELECTED_LANGUAGE])
        }

    override val reviewsByRecipeId: Flow<Map<String, List<RecipeReview>>> =
        context.cookbookDataStore.data.map { prefs ->
            decodeReviews(prefs[Keys.REVIEWS_JSON])
        }

    override val viewCountsByRecipeId: Flow<Map<String, Int>> =
        context.cookbookDataStore.data.map { prefs ->
            decodeViewCounts(prefs[Keys.VIEW_COUNTS_JSON])
        }

    override suspend fun toggleFavorite(recipeId: String) {
        context.cookbookDataStore.edit { prefs ->
            val current = prefs[Keys.FAVORITE_IDS] ?: emptySet()
            prefs[Keys.FAVORITE_IDS] = if (recipeId in current) {
                current - recipeId
            } else {
                current + recipeId
            }
        }
    }

    override suspend fun setLanguage(language: AppLanguage) {
        context.cookbookDataStore.edit { prefs ->
            prefs[Keys.SELECTED_LANGUAGE] = language.code
        }
    }

    override suspend fun addReview(review: RecipeReview) {
        context.cookbookDataStore.edit { prefs ->
            val currentMap = decodeReviews(prefs[Keys.REVIEWS_JSON]).toMutableMap()
            val updatedList = listOf(review) + (currentMap[review.recipeId] ?: emptyList())
            currentMap[review.recipeId] = updatedList
            prefs[Keys.REVIEWS_JSON] = encodeReviews(currentMap)
        }
    }

    override suspend fun incrementViewCount(recipeId: String) {
        context.cookbookDataStore.edit { prefs ->
            val currentMap = decodeViewCounts(prefs[Keys.VIEW_COUNTS_JSON]).toMutableMap()
            currentMap[recipeId] = (currentMap[recipeId] ?: 0) + 1
            prefs[Keys.VIEW_COUNTS_JSON] = encodeViewCounts(currentMap)
        }
    }

    private fun decodeReviews(raw: String?): Map<String, List<RecipeReview>> {
        if (raw.isNullOrBlank()) return emptyMap()
        return try {
            val array = JSONArray(raw)
            val grouped = linkedMapOf<String, MutableList<RecipeReview>>()
            for (i in 0 until array.length()) {
                val obj = array.optJSONObject(i) ?: continue
                val recipeId = obj.optString("recipeId", "")
                val rating = obj.optInt("rating", 0).coerceIn(1, 5)
                if (recipeId.isBlank()) continue
                val review = RecipeReview(
                    id = obj.optString("id", "rev_$i"),
                    recipeId = recipeId,
                    authorName = obj.optString("authorName", ""),
                    rating = rating,
                    comment = obj.optString("comment", ""),
                    timestampMillis = obj.optLong("timestampMillis", 0L)
                )
                grouped.getOrPut(recipeId) { mutableListOf() }.add(review)
            }
            grouped.mapValues { (_, list) -> list.sortedByDescending { it.timestampMillis } }
        } catch (_: JSONException) {
            emptyMap()
        }
    }

    private fun encodeReviews(map: Map<String, List<RecipeReview>>): String {
        val array = JSONArray()
        map.values.flatten().forEach { review ->
            val obj = JSONObject().apply {
                put("id", review.id)
                put("recipeId", review.recipeId)
                put("authorName", review.authorName)
                put("rating", review.rating)
                put("comment", review.comment)
                put("timestampMillis", review.timestampMillis)
            }
            array.put(obj)
        }
        return array.toString()
    }

    private fun decodeViewCounts(raw: String?): Map<String, Int> {
        if (raw.isNullOrBlank()) return emptyMap()
        return try {
            val obj = JSONObject(raw)
            val result = linkedMapOf<String, Int>()
            val keys = obj.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                val count = obj.optInt(key, 0)
                if (count > 0) {
                    result[key] = count
                }
            }
            result
        } catch (_: JSONException) {
            emptyMap()
        }
    }

    private fun encodeViewCounts(map: Map<String, Int>): String {
        val obj = JSONObject()
        map.forEach { (recipeId, count) ->
            if (count > 0) obj.put(recipeId, count)
        }
        return obj.toString()
    }
}
