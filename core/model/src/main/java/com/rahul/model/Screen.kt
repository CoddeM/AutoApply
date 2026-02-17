package com.rahul.model

sealed class Screen(val route: String) {
    object Profile : Screen("profile_screen")
    object Dashboard : Screen("dashboard_screen")
    data object JobFeed : Screen("job_feed_screen")
    data object History : Screen("history_screen")
}