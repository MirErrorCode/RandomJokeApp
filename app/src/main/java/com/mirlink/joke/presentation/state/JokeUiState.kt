package com.mirlink.joke.presentation.state

import com.mirlink.joke.domain.model.Joke


sealed class UiState {
    object Loading : UiState()
    data class Success(val joke: Joke, val isSave: Boolean) : UiState()
    data class Error(val message: String) : UiState()
}