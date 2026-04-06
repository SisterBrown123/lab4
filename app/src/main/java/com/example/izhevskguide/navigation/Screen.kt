package com.example.izhevskguide.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Category : Screen("category/{categoryId}") {
        fun createRoute(categoryId: Int) = "category/$categoryId"
    }
    object PlaceDetail : Screen("place/{placeId}") {
        fun createRoute(placeId: Int) = "place/$placeId"
    }
    object About : Screen("about")
    object Settings : Screen("settings")
}
