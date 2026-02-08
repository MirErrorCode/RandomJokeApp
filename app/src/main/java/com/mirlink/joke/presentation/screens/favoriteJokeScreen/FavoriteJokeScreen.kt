package com.mirlink.joke.presentation.screens.favoriteJokeScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.mirlink.joke.presentation.navigation.Screens
import com.mirlink.joke.presentation.viewModel.JokeViewModel

@Composable
fun FavoriteJokeScreen(navController: NavController, viewModel: JokeViewModel) {

    val savedJokes by viewModel.savedJokes.collectAsState(initial = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.DarkGray)
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        Button(
            onClick = {
                navController.navigate(Screens.Joke.route)
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            )
        ) {
            Text(text = "Back")
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn() {
            items(savedJokes) { joke ->
                FavoriteItem(
                    joke = joke,
                    onDeleteClick = { viewModel.deleteJoke(joke) },
                )
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

