package com.mirlink.joke.presentation.screens.jokeScreen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.mirlink.joke.domain.model.Joke
import com.mirlink.joke.presentation.state.UiState
import com.mirlink.joke.presentation.viewModel.JokeViewModel


@Composable
fun JokeScreen(viewModel: JokeViewModel, navController: NavController) {

    LaunchedEffect(Unit) {
        viewModel.firstLoadJoke()
    }

    val state by viewModel.uiState.collectAsState()

    JokeContent(
        state = state,
        onNewJokeClick = {
            viewModel.getJoke()
        },
        onToggleFavoriteClick = { viewModel.toggleFavorite() },
        navController = navController
    )

}


@Preview(showBackground = true)
@Composable
fun JokeContentPreview() {
    JokeContent(
        state = UiState.Success(
            Joke(
                setup = "Why do programmers prefer dark mode?",
                punchline = "Because light attracts bugs.",
                id = 1,
            ),
            isSave = false
        ),
        onNewJokeClick = {},
        onToggleFavoriteClick = {},
        navController = rememberNavController()
    )
}