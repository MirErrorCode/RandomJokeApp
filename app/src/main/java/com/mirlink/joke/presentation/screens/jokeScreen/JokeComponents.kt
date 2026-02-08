package com.mirlink.joke.presentation.screens.jokeScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.mirlink.joke.R
import com.mirlink.joke.presentation.navigation.Screens
import com.mirlink.joke.presentation.state.UiState

@Composable
fun JokeContent(
    state: UiState,
    onNewJokeClick: () -> Unit,
    onToggleFavoriteClick: () -> Unit,
    navController: NavController,
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.DarkGray),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (state) {
            is UiState.Loading -> {
                Text(text = "Loading... Please wait")
            }

            is UiState.Success -> {
                val joke = state.joke
                val isSave = state.isSave
                Box(
                    modifier = Modifier,
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        modifier = Modifier
                            .clip(shape = RoundedCornerShape(60f))
                            .border(1.dp, color = Color.Black, shape = RoundedCornerShape(60f))
                            .background(color = Color.LightGray),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally,
                    )
                    {
                        Text(
                            text = "${joke.setup}\n\n->${joke.punchline}",
                            modifier = Modifier.padding(
                                start = 35.dp,
                                end = 35.dp,
                                top = 35.dp,
                                bottom = 25.dp
                            ),
                            textAlign = TextAlign.Center,
                            color = Color.Black,
                            fontSize = 22.sp
                        )
                        IconButton(
                            onClick =
                                {
                                    onToggleFavoriteClick()
                                },
                            modifier = Modifier.padding(bottom = 10.dp)

                        )
                        {
                            Icon(
                                painter = painterResource(if (isSave) R.drawable.favorite_fill else R.drawable.favorite_empty),
                                contentDescription = "favorite_empty",
                                modifier = Modifier.size(34.dp)

                            )
                        }
                    }
                }
            }

            is UiState.Error -> {
                val message = state.message
                Text(text = message)

            }
        }
        Spacer(modifier = Modifier.height(25.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Button(
                onClick =
                    {
                        navController.navigate(Screens.Favorite.route)
                    },
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.White,
                    containerColor = Color.Black
                )
            )
            {
                Text(text = "Favorite")
            }

            Button(
                onClick =
                    {
                        onNewJokeClick()
                    },
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.White,
                    containerColor = Color.Black
                )
            )
            {
                Text(text = "New Joke")
            }

        }


    }
}