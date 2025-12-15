package com.example.movies_db.domain.model

data class MovieFilter(
    val query: String,
    val releaseYear: Int?,
    val genreId: String?,
    val minRating: Double?,
    val sortBy: SortOption
)