package com.app.flohealthy.navigation

sealed class Screen(val route: String) {

    object Splash : Screen("splash")

    object Home : Screen(route = "home")


    object Login : Screen(route = "login")

    object Register : Screen(route = "register")

    object Profile : Screen(route = "profile")

    object Education : Screen(route = "education/{courseId}") {
        fun createRoute(courseId: Int): String = "education/$courseId"
    }

}
