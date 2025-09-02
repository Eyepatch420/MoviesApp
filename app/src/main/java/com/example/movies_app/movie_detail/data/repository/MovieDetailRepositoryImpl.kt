package com.example.movies_app.movie_detail.data.repository

import com.example.movies_app.Common.Data.ApiMapper
import com.example.movies_app.movie.data.remote.models.MovieDto
import com.example.movies_app.movie.domain.model.Movie
import com.example.movies_app.movie_detail.data.remote.api.MovieDetailApiService
import com.example.movies_app.movie_detail.data.remote.models.MovieDetailDto
import com.example.movies_app.movie_detail.domain.models.MovieDetail
import com.example.movies_app.movie_detail.repository.MovieDetailRepository
import com.example.movies_app.utils.Response
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow

class MovieDetailRepositoryImpl(
    private val movieDetailApiService: MovieDetailApiService,
    private val apiDetailMapper: ApiMapper<MovieDetail, MovieDetailDto>,
    private val apiMovieMapper: ApiMapper<List<Movie>, MovieDto>
) : MovieDetailRepository {

    override fun fetchMovieDetail(movieId: Int): Flow<Response<MovieDetail>> = flow {
        emit(Response.Loading())
        val movieDetailDto = movieDetailApiService.fetchMovieDetail(movieId)
        apiDetailMapper.mapToDomain(movieDetailDto).apply {
            emit(Response.Success(data = this))
        }
    }.catch { e ->
        e.printStackTrace()
        emit(Response.Error(e))
    }

    override fun fetchMovie(): Flow<Response<List<Movie>>> = flow {
        emit(Response.Loading())
        val movieDto = movieDetailApiService.fetchMovie()
        apiMovieMapper.mapToDomain(movieDto).apply {
            emit(Response.Success(data = this))
        }
    }.catch { e ->
        e.printStackTrace()
        emit(Response.Error(e))
    }
}
