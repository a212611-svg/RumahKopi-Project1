package com.example.a212611_dr_norizal_project1.data

sealed class Screen(
    val route: String
) {

    object Home : Screen("home")

    object Menu : Screen("menu")

    object Rewards : Screen("rewards")

    object Account : Screen("account")

    object Notification : Screen("notification")

    object Settings : Screen("settings")

    object Cart : Screen("cart")

    object Review : Screen("review")
}