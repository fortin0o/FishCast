package com.donald.fishcast.ui.navigation

import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.donald.fishcast.ui.components.BottomNavItem
import com.donald.fishcast.ui.components.FishCastBottomNavigationBar
import com.donald.fishcast.ui.components.FishCastNavigationRail
import com.donald.fishcast.ui.screens.*

@Composable
fun FishCastMainContainer(
    homeViewModel: HomeViewModel,
    weatherDetailViewModel: WeatherDetailViewModel,
    fishEncyclopediaViewModel: FishEncyclopediaViewModel,
    fishDetailViewModel: FishDetailViewModel,
    settingsViewModel: SettingsViewModel,
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val language by settingsViewModel.currentLanguage.collectAsState()
    val isIndonesian = language == "id"
    val isAppReady by homeViewModel.isAppReady.collectAsState()

    val showBottomBar = isAppReady && currentRoute in listOf(
        BottomNavItem.Home.route,
        BottomNavItem.Weather.route,
        BottomNavItem.Encyclopedia.route,
        BottomNavItem.Settings.route
    )

    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    val onNavigate: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(BottomNavItem.Home.route) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val navHostContent = @Composable {
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Home.route,
            modifier = Modifier.fillMaxSize()
        ) {
            composable("splash") {
                SplashScreen(
                    onSplashFinished = {
                        navController.navigate(BottomNavItem.Home.route) {
                            popUpTo("splash") { inclusive = true }
                        }
                    }
                )
            }

            composable(BottomNavItem.Home.route) {
                val uiState by homeViewModel.uiState.collectAsState()
                HomeScreen(
                    uiState = uiState,
                    isIndonesian = isIndonesian,
                    onLocationSelected = { location ->
                        homeViewModel.onLocationSelected(location)
                        weatherDetailViewModel.setLocation(location)
                    },
                    onRefresh = { homeViewModel.refresh() },
                    onFishClick = { fishId ->
                        navController.navigate("fish_detail/$fishId")
                    },
                    onViewAllFishClick = {
                        navController.navigate(BottomNavItem.Encyclopedia.route)
                    }
                )
            }

            composable(BottomNavItem.Weather.route) {
                val uiState by weatherDetailViewModel.uiState.collectAsState()
                WeatherDetailScreen(
                    uiState = uiState,
                    isIndonesian = isIndonesian,
                    onRefresh = { weatherDetailViewModel.refresh() }
                )
            }

            composable(BottomNavItem.Encyclopedia.route) {
                val uiState by fishEncyclopediaViewModel.uiState.collectAsState()
                FishEncyclopediaScreen(
                    uiState = uiState,
                    isIndonesian = isIndonesian,
                    onFishClick = { fishId ->
                        navController.navigate("fish_detail/$fishId")
                    },
                    onSearchQueryChanged = { query ->
                        fishEncyclopediaViewModel.onSearchQueryChanged(query)
                    }
                )
            }

            composable(
                route = "fish_detail/{fishId}",
                arguments = listOf(navArgument("fishId") { type = NavType.StringType })
            ) { backStackEntry ->
                val fishId = backStackEntry.arguments?.getString("fishId") ?: ""
                LaunchedEffect(fishId) {
                    fishDetailViewModel.loadFish(fishId)
                }
                val uiState by fishDetailViewModel.uiState.collectAsState()
                FishDetailScreen(
                    uiState = uiState,
                    isIndonesian = isIndonesian,
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable(BottomNavItem.Settings.route) {
                val currentLanguage by settingsViewModel.currentLanguage.collectAsState()
                val currentThemeMode by settingsViewModel.currentThemeMode.collectAsState()
                SettingsScreen(
                    currentLanguage = currentLanguage,
                    currentThemeMode = currentThemeMode,
                    onLanguageSelected = { lang ->
                        settingsViewModel.setLanguage(lang)
                    },
                    onThemeModeSelected = { theme ->
                        settingsViewModel.setThemeMode(theme)
                    }
                )
            }
        }
    }

    if (isLandscape) {
        Row(modifier = Modifier.fillMaxSize()) {
            if (showBottomBar) {
                FishCastNavigationRail(
                    currentRoute = currentRoute,
                    onNavigate = onNavigate
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                navHostContent()
            }
        }
    } else {
        Box(modifier = Modifier.fillMaxSize()) {
            navHostContent()

            if (showBottomBar) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                ) {
                    FishCastBottomNavigationBar(
                        currentRoute = currentRoute,
                        onNavigate = onNavigate
                    )
                }
            }
        }
    }
}
