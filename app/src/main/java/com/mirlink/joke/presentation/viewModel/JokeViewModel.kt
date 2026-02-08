package com.mirlink.joke.presentation.viewModel

import android.util.Log.e
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mirlink.joke.domain.model.Joke
import com.mirlink.joke.domain.repository.JokeRepository
import com.mirlink.joke.presentation.state.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class JokeViewModel @Inject constructor(private val repository: JokeRepository) : ViewModel() {

    val savedJokes: Flow<List<Joke>> = repository.getSavedJokes()

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState = _uiState.asStateFlow()


    fun firstLoadJoke() {
        if (uiState.value is UiState.Success) return
        getJoke()
    }


    fun getJoke() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val joke = repository.getRandomJoke()
                _uiState.value = UiState.Success(joke, isSave = false)
            } catch (e: Exception) {
                UiState.Error("Network Error")
            }
        }
    }


    fun toggleFavorite() {
        val currentState = uiState.value as? UiState.Success ?: return

        viewModelScope.launch {
            if (currentState.isSave) {
                deleteJoke(currentState.joke)
            } else {
                repository.saveJoke(currentState.joke)
            }

            _uiState.value = currentState.copy(
                isSave = !currentState.isSave
            )
        }
    }


    fun deleteJoke(joke: Joke) {
        viewModelScope.launch {
            repository.deleteJoke(joke)
        }
    }




}

