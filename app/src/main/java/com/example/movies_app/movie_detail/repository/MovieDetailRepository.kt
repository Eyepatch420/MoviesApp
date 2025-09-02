package com.example.movies_app.movie_detail.repository

import com.example.movies_app.movie.domain.model.Movie
import com.example.movies_app.movie_detail.domain.models.MovieDetail
import com.example.movies_app.utils.Response
import kotlinx.coroutines.flow.Flow

interface MovieDetailRepository {
    fun fetchMovieDetail(movieId: Int): Flow<Response<MovieDetail>>
    fun fetchMovie(): Flow<Response<List<Movie>>>
}
