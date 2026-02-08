package com.mirlink.joke.di

import com.mirlink.joke.data.repository.JokeRepositoryImpl
import com.mirlink.joke.domain.repository.JokeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule() {

    @Binds
    @Singleton
    abstract fun bindJokeRepository(
        impl: JokeRepositoryImpl
    ): JokeRepository

}