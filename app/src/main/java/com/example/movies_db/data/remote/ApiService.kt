package com.example.movies_db.data.remote

import com.example.movies_db.data.remote.dto.MovieResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("discover/movie")
    suspend fun discoverMovies(
        @Query("api_key") apiKey: String,
        @Query("sort_by") sortBy: String,
        @Query("primary_release_year") releaseYear: Int?,
        @Query("with_genres") genreIds: String?,
        @Query("vote_average.gte") minRating: Double?
    ): MovieResponse
}