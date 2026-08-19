package com.example.movies.domain.model

import com.example.movies.data.network.IMAGE_SMALL_BASE_URL
import com.example.movies.data.network.model.MovieResponse

data class Movie(
    val id: Int,
    val title: String,
    val overview: String,
    val posterUrl: String
)

fun MovieResponse.toModel() = Movie(
    id = this.id,
    title = this.title,
    overview = this.title,
    posterUrl = "$IMAGE_SMALL_BASE_URL${this.posterPath}"
)

val movie1 = Movie(
    id = 1,
    title = "Title 1",
    overview = "Overview 1",
    posterUrl = "https://example.com/poster1.jpg"
)
