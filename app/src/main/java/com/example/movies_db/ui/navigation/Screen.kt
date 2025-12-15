package com.example.movies_db.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home_screen")
    object Search : Screen("search_screen")
    object Watchlist : Screen("watchlist_screen")
    
    object Detail : Screen("detail_screen/{movieId}") {
        fun passMovieId(movieId: Int): String {
            return "detail_screen/$movieId"
        }
    }
}