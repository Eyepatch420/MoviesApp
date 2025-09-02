package com.example.movies_app.movie.domain.Repository

import com.example.movies_app.movie.domain.model.Movie
import com.example.movies_app.utils.Response
import kotlinx.coroutines.flow.Flow

interface MovieRepository{
    fun fetchMovies(): Flow<Response<List<Movie>>>
    fun fetchTrendingMovies(): Flow<Response<List<Movie>>>
}