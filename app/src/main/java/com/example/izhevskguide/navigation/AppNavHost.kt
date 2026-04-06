package com.example.izhevskguide.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.izhevskguide.data.Category
import com.example.izhevskguide.data.DataProvider
import com.example.izhevskguide.ui.screens.AboutScreen
import com.example.izhevskguide.ui.screens.CategoryScreen
import com.example.izhevskguide.ui.screens.HomeScreen
import com.example.izhevskguide.ui.screens.PlaceDetailScreen
import com.example.izhevskguide.ui.screens.SettingsScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    categories: List<Category>,
    onCategoryClick: (Int) -> Unit,
    onPlaceClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                categories = categories,
                onCategoryClick = onCategoryClick
            )
        }

        composable(
            route = Screen.Category.route,
            arguments = listOf(
                navArgument("categoryId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getInt("categoryId") ?: 1
            val places = DataProvider.getPlacesByCategory(categoryId)
            CategoryScreen(
                places = places,
                onPlaceClick = onPlaceClick
            )
        }

        composable(
            route = Screen.PlaceDetail.route,
            arguments = listOf(
                navArgument("placeId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val placeId = backStackEntry.arguments?.getInt("placeId") ?: 1
            val place = DataProvider.getPlaceById(placeId)
            PlaceDetailScreen(place = place)
        }

        composable(Screen.About.route) {
            AboutScreen()
        }

        composable(Screen.Settings.route) {
            SettingsScreen()
        }
    }
}
