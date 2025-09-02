package com.example.movies_app.movie.data.repository

import android.util.Log
import com.example.movies_app.Common.Data.ApiMapper
import com.example.movies_app.movie.data.remote.api.MovieApiService
import com.example.movies_app.movie.data.remote.models.MovieDto
import com.example.movies_app.movie.domain.Repository.MovieRepository
import com.example.movies_app.movie.domain.model.Movie
import com.example.movies_app.utils.Response
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow

class MovieRepositoryImpl(
    private val movieApiService: MovieApiService,
    private val apiMapper: ApiMapper<List<Movie>, MovieDto>
) : MovieRepository {

    init {
        Log.d("MovieRepositoryImpl", "Repository created")
    }

    override fun fetchMovies(): Flow<Response<List<Movie>>> = flow {
        Log.d("MovieRepositoryImpl", "fetchMovies() called")
        emit(Response.Loading())
        val movieDto = movieApiService.getMovies()
        Log.d("MovieRepositoryImpl", "Raw MovieDto: $movieDto")
        Log.d("MovieRepositoryImpl", "MovieDto.results: ${movieDto.results}")
        val mappedMovies = apiMapper.mapToDomain(movieDto)
        Log.d("MovieRepositoryImpl", "Mapped Movies: $mappedMovies")
        emit(Response.Success(mappedMovies))
    }.catch { e ->
        Log.e("MovieRepositoryImpl", "Error in fetchMovies: ${e.message}", e)
        emit(Response.Error(e.message ?: "An unknown error occurred"))
    }

    override fun fetchTrendingMovies(): Flow<Response<List<Movie>>> = flow {
        Log.d("MovieRepositoryImpl", "fetchTrendingMovies() called")
        emit(Response.Loading())
        val movieDto = movieApiService.getTrendingMovies()
        Log.d("MovieRepositoryImpl", "Raw TrendingMovieDto: $movieDto")
        Log.d("MovieRepositoryImpl", "TrendingMovieDto.results: ${movieDto.results}")
        val mappedMovies = apiMapper.mapToDomain(movieDto)
        Log.d("MovieRepositoryImpl", "Mapped Trending Movies: $mappedMovies")
        emit(Response.Success(mappedMovies))
    }.catch { e ->
        Log.e("MovieRepositoryImpl", "Error in fetchTrendingMovies: ${e.message}", e)
        emit(Response.Error(e.message ?: "An unknown error occurred"))
    }
}
