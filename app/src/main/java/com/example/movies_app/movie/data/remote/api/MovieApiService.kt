package com.example.movies_app.movie.data.remote.api


import com.example.movies_app.BuildConfig
import com.example.movies_app.movie.data.remote.models.MovieDto
import com.example.movies_app.utils.K
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieApiService {

    @GET(K.MOVIE_ENDPOINT)
    suspend fun getMovies(
        @Query("api_key") apiKey: String = BuildConfig.apikey,
        @Query("include_adult") adult: Boolean = false
    ): MovieDto

    @GET(K.TRENDING_MOVIE_ENDPOINT)
    suspend fun getTrendingMovies(
        @Query("api_key") apiKey: String = BuildConfig.apikey,
        @Query("include_adult") adult: Boolean = false
    ): MovieDto



}