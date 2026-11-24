package com.donald.fishcast.ui.navigation

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.donald.fishcast.data.local.AppThemeMode
import com.donald.fishcast.ui.components.BottomNavItem
import com.donald.fishcast.ui.components.FishCastBottomNavigationBar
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

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (showBottomBar) {
                FishCastBottomNavigationBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(BottomNavItem.Home.route) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("splash") {
                SplashScreen(
                    onSplashFinished = {
                        navController.navigate("home") {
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
                    onSearchQueryChanged = { query ->
                        fishEncyclopediaViewModel.onSearchQueryChanged(query, isIndonesian)
                    },
                    onFishClick = { fishId ->
                        navController.navigate("fish_detail/$fishId")
                    }
                )
            }

            composable(
                route = "fish_detail/{fishId}",
                arguments = listOf(navArgument("fishId") { type = NavType.StringType })
            ) { backStackEntry ->
                val fishId = backStackEntry.arguments?.getString("fishId") ?: ""
                fishDetailViewModel.loadFish(fishId)

                val uiState by fishDetailViewModel.uiState.collectAsState()
                FishDetailScreen(
                    uiState = uiState,
                    isIndonesian = isIndonesian,
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable(BottomNavItem.Settings.route) {
                val currentThemeMode by settingsViewModel.currentThemeMode.collectAsState()
                SettingsScreen(
                    currentLanguage = language,
                    currentThemeMode = currentThemeMode,
                    onLanguageSelected = { lang ->
                        settingsViewModel.setLanguage(lang)
                    },
                    onThemeModeSelected = { mode ->
                        settingsViewModel.setThemeMode(mode)
                    }
                )
            }
        }
    }
}
