package com.example.movies_db.data.remote

import com.example.movies_db.data.remote.dto.GenreListResponse
import com.example.movies_db.data.remote.dto.MovieResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Query("api_key") apiKey: String,
        @Query("page") page: Int = 1
    ): Map<String, Any>

    @GET("discover/movie")
    suspend fun discoverMovies(
        @Query("api_key") apiKey: String,
        @Query("sort_by") sortBy: String,
        @Query("primary_release_year") releaseYear: Int?,
        @Query("with_genres") genreIds: String?,
        @Query("vote_average.gte") minRating: Double?
    ): MovieResponse

    @GET("genre/movie/list")
    suspend fun getMovieGenres(
        @Query("api_key") apiKey: String
    ): GenreListResponse
}