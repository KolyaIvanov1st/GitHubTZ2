package ru.ivanov.techjob.presentation.navigation

sealed class Screen(val route: String) {
    object Main : Screen("main")
    object Detail : Screen("detail/{personId}") {
        fun createRoute(personId: String) = "detail/$personId"
    }
}