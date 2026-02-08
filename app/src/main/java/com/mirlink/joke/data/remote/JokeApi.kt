package com.mirlink.joke.data.remote

import retrofit2.http.GET

interface JokeApi {

    @GET("/random_joke")
    suspend fun getJoke(): JokeDto

}