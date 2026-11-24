package com.donald.fishcast

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.donald.fishcast.data.api.ApiClient
import com.donald.fishcast.data.local.AppThemeMode
import com.donald.fishcast.data.local.FishJsonAssetDataSource
import com.donald.fishcast.data.local.UserPreferencesManager
import com.donald.fishcast.data.repository.FishRepositoryImpl
import com.donald.fishcast.data.repository.WeatherRepositoryImpl
import com.donald.fishcast.ui.navigation.FishCastMainContainer
import com.donald.fishcast.ui.screens.*
import com.donald.fishcast.ui.theme.FishCastTheme
import com.donald.fishcast.utils.LocaleHelper

class MainActivity : ComponentActivity() {

    override fun attachBaseContext(newBase: Context) {
        val prefs = newBase.getSharedPreferences("fishcast_prefs", Context.MODE_PRIVATE)
        val lang = prefs.getString("key_language", "id") ?: "id"
        val localizedContext = LocaleHelper.setLocale(newBase, lang)
        super.attachBaseContext(localizedContext)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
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

        splashScreen.setKeepOnScreenCondition {
            !homeViewModel.isAppReady.value
        }

        setContent {
            val language by settingsViewModel.currentLanguage.collectAsState()
            val themeMode by settingsViewModel.currentThemeMode.collectAsState()

            val context = LocalContext.current
            val localizedContext = remember(language) {
                LocaleHelper.setLocale(context, language)
            }

            val useDarkTheme = when (themeMode) {
                AppThemeMode.LIGHT -> false
                AppThemeMode.DARK -> true
                AppThemeMode.SYSTEM -> isSystemInDarkTheme()
            }

            CompositionLocalProvider(LocalContext provides localizedContext) {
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
}
