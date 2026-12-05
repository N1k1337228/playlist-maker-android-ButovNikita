package com.example.playlistmaker // <-- Проверь свой пакет!

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController // <-- Изменили импорт
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

enum class Screen(val route: String) {
    MAIN("main"),
    SEARCH("search"),
    SETTINGS("settings")
}

@Composable
fun PlaylistHost(navController: NavHostController) { // <-- Изменили тип здесь
    NavHost(
        navController = navController,
        startDestination = Screen.MAIN.route
    ) {
        composable(Screen.MAIN.route) {
            MainScreen(
                onSearchClick = { navController.navigate(Screen.SEARCH.route) },
                onSettingsClick = { navController.navigate(Screen.SETTINGS.route) }
            )
        }
        composable(Screen.SEARCH.route) {
            SearchScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Screen.SETTINGS.route) {
            SettingsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}