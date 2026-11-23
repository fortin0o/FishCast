package com.donald.fishcast

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.donald.fishcast.data.api.ApiClient
import com.donald.fishcast.data.local.AppThemeMode
import com.donald.fishcast.data.local.FishJsonAssetDataSource
import com.donald.fishcast.data.local.UserPreferencesManager
import com.donald.fishcast.data.repository.FishRepositoryImpl
import com.donald.fishcast.data.repository.WeatherRepositoryImpl
import com.donald.fishcast.ui.navigation.FishCastMainContainer
import com.donald.fishcast.ui.screens.*
import com.donald.fishcast.ui.theme.FishCastTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val jsonDataSource = FishJsonAssetDataSource(applicationContext)
        val userPreferencesManager = UserPreferencesManager(applicationContext)

        val weatherRepository = WeatherRepositoryImpl(
            weatherApi = ApiClient.weatherApiService,
            marineApi = ApiClient.marineApiService
        )
        val fishRepository = FishRepositoryImpl(dataSource = jsonDataSource)

        val homeViewModel = HomeViewModel(weatherRepository, fishRepository)
        val weatherDetailViewModel = WeatherDetailViewModel(weatherRepository)
        val fishEncyclopediaViewModel = FishEncyclopediaViewModel(fishRepository)
        val fishDetailViewModel = FishDetailViewModel(fishRepository)
        val settingsViewModel = SettingsViewModel(userPreferencesManager)

        setContent {
            val themeMode by settingsViewModel.currentThemeMode.collectAsState()
            val useDarkTheme = when (themeMode) {
                AppThemeMode.LIGHT -> false
                AppThemeMode.DARK -> true
                AppThemeMode.SYSTEM -> isSystemInDarkTheme()
            }

            FishCastTheme(darkTheme = useDarkTheme) {
                FishCastMainContainer(
                    homeViewModel = homeViewModel,
                    weatherDetailViewModel = weatherDetailViewModel,
                    fishEncyclopediaViewModel = fishEncyclopediaViewModel,
                    fishDetailViewModel = fishDetailViewModel,
                    settingsViewModel = settingsViewModel
                )
            }
        }
    }
}
