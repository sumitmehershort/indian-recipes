package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.Coil
import coil.ImageLoader
import coil.memory.MemoryCache
import com.example.data.DataStorePreferencesManager
import com.example.data.LocalRecipeRepository
import com.example.ui.CookbookViewModel
import com.example.ui.IndianRecipesApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        Coil.setImageLoader {
            ImageLoader.Builder(applicationContext)
                .memoryCache {
                    MemoryCache.Builder(applicationContext)
                        .maxSizePercent(0.25)
                        .build()
                }
                .allowRgb565(false)
                .crossfade(180)
                .build()
        }

        val repository = LocalRecipeRepository(
            preferencesStore = DataStorePreferencesManager(applicationContext)
        )

        setContent {
            val viewModel: CookbookViewModel = viewModel(
                factory = CookbookViewModel.Factory(repository)
            )
            IndianRecipesApp(viewModel = viewModel)
        }
    }
}
