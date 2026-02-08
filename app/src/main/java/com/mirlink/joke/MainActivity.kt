package com.mirlink.joke

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mirlink.joke.presentation.navigation.Navigation
import com.mirlink.joke.presentation.screens.jokeScreen.JokeScreen
import com.mirlink.joke.presentation.theme.JokeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JokeTheme {
                Navigation()
            }
        }
    }
}

