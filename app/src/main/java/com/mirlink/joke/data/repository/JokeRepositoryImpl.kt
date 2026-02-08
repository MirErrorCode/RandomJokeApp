package com.mirlink.joke.data.repository

import com.mirlink.joke.data.local.dao.JokeDao
import com.mirlink.joke.data.mapper.toDomain
import com.mirlink.joke.data.mapper.toEntity
import com.mirlink.joke.domain.model.Joke
import com.mirlink.joke.data.remote.JokeApi
import com.mirlink.joke.domain.repository.JokeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class JokeRepositoryImpl @Inject constructor(
    private val api: JokeApi,
    private val jokeDao: JokeDao
) : JokeRepository {

    override suspend fun getRandomJoke(): Joke {
        return api.getJoke().toDomain()
    }

    override suspend fun saveJoke(joke: Joke) {
        jokeDao.insertJoke(joke.toEntity())
    }

    override fun getSavedJokes(): Flow<List<Joke>> {
        return jokeDao.getAllJokes()
            .map { list -> list.map { it.toDomain() } }
    }

    override suspend fun deleteJoke(joke: Joke) {
        jokeDao.deleteJokesById(joke.id)
    }


}