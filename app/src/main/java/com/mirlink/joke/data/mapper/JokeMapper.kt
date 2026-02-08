package com.mirlink.joke.data.mapper

import com.mirlink.joke.data.local.entity.JokeEntity
import com.mirlink.joke.domain.model.Joke
import com.mirlink.joke.data.remote.JokeDto

fun JokeDto.toDomain(): Joke {
    return Joke(
        setup = setup ?: "No Joke setup",
        punchline = punchline ?: "No Joke punch",
        id = id ?: -1,
    )
}

fun JokeEntity.toDomain(): Joke {
    return Joke(
        id = id,
        setup = setup,
        punchline = punchline
    )
}

fun Joke.toEntity(): JokeEntity {
    return JokeEntity(
        id = id,
        setup = setup,
        punchline = punchline
    )
}