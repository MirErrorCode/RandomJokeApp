package com.mirlink.joke.domain.repository

import com.mirlink.joke.domain.model.Joke
import com.mirlink.joke.data.remote.JokeApi
import dagger.Module
import kotlinx.coroutines.flow.Flow


interface JokeRepository {
    suspend fun getRandomJoke(): Joke

    suspend fun saveJoke(joke: Joke)

    fun getSavedJokes(): Flow<List<Joke>>

    suspend fun deleteJoke(joke: Joke)

}