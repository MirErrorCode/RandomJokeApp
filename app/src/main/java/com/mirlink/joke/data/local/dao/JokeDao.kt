package com.mirlink.joke.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mirlink.joke.data.local.entity.JokeEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface JokeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJoke(joke: JokeEntity)

    @Query("SELECT * FROM jokes")
    fun getAllJokes(): Flow<List<JokeEntity>>

    @Query("DELETE FROM jokes WHERE id = :id")
    suspend fun deleteJokesById(id: Int)

}