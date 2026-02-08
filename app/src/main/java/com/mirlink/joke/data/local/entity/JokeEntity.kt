package com.mirlink.joke.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "jokes")
data class JokeEntity (
    @PrimaryKey
    val id : Int,
    val setup : String,
    val punchline : String,
)