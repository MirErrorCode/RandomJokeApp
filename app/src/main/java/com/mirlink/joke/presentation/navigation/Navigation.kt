package com.mirlink.joke.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.mirlink.joke.presentation.screens.favoriteJokeScreen.FavoriteJokeScreen
import com.mirlink.joke.presentation.screens.jokeScreen.JokeScreen
import com.mirlink.joke.presentation.viewModel.JokeViewModel


@Composable
fun Navigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "joke_nav"
    ) {
        navigation(
            startDestination = Screens.Joke.route,
            route = "joke_nav"
        ) {
            composable(Screens.Joke.route) { BackStackEntry ->
                val parentEntry = remember(BackStackEntry) {
                    navController.getBackStackEntry("joke_nav")
                }
                val viewModel: JokeViewModel = hiltViewModel(parentEntry)
                JokeScreen(viewModel = viewModel, navController = navController)
            }
            composable(Screens.Favorite.route) { BackStackEntry ->
                val parentEntry = remember(BackStackEntry) {
                    navController.getBackStackEntry("joke_nav")
                }
                val viewModel: JokeViewModel = hiltViewModel(parentEntry)
                FavoriteJokeScreen(viewModel = viewModel, navController = navController)
            }
        }
    }
}