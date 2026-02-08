package com.mirlink.joke.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mirlink.joke.data.local.dao.JokeDao
import com.mirlink.joke.data.local.entity.JokeEntity


@Database(
    entities = [JokeEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDataBase : RoomDatabase() {
    abstract fun jokeDao(): JokeDao

}