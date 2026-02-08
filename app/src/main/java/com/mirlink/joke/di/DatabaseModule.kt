package com.mirlink.joke.di

import android.content.Context
import androidx.room.Room
import com.mirlink.joke.data.local.dao.JokeDao
import com.mirlink.joke.data.local.database.AppDataBase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDataBase {
        return Room.databaseBuilder(
            context,
            AppDataBase::class.java,
            "joke_db"
        ).build()

    }

    @Provides
    fun provideJokeDao(dataBase: AppDataBase): JokeDao {
        return dataBase.jokeDao()
    }

}