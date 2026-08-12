package com.example.movies.domain.model

data class Movie(
    val id: Int,
    val title: String,
    val overview: String,
    val posterUrl: String
)

val movie1 = Movie(
    id = 1,
    title = "Title 1",
    overview = "Overview 1",
    posterUrl = "https://example.com/poster1.jpg"
)
