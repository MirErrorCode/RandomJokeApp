package com.mirlink.joke.presentation.navigation

sealed class Screens(val route: String) {
    object Joke : Screens("joke_screen")
    object Favorite : Screens("favorite_screen")
}