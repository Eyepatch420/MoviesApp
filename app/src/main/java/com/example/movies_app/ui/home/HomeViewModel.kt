package com.example.movies_app.ui.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movies_app.movie.domain.Repository.MovieRepository
import com.example.movies_app.movie.domain.model.Movie
import com.example.movies_app.utils.collectAndHandle
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: MovieRepository
): ViewModel() {

    private val _homeState = MutableStateFlow(HomeState())
    val homeState = _homeState.asStateFlow()

    init {
        Log.d("HomeViewModel", "HomeViewModel created, starting to fetch movies and trending movies")
        fetchMovies()
        fetchTrendingMovies()
    }

    private fun fetchMovies() {
        Log.d("HomeViewModel", "fetchMovies() called")
        viewModelScope.launch {
            _homeState.value = _homeState.value.copy(isLoading = true, error = null)
            repository.fetchMovies().collectAndHandle(
                onError = {
                    Log.e("HomeViewModel", "Error during fetchMovies: ${it.message}")
                    _homeState.update { state ->
                        state.copy(isLoading = false, error = it.message, movies = state.movies)
                    }
                },
                onLoading = {
                    Log.d("HomeViewModel", "Movies loading")
                    _homeState.update { state ->
                        state.copy(isLoading = true, error = null, movies = state.movies)
                    }
                }
            ) { movies ->
                Log.d("HomeViewModel", "Movies updated in state: $movies")
                _homeState.update { state ->
                    state.copy(isLoading = false, error = null, movies = movies)
                }
            }
        }
    }

    private fun fetchTrendingMovies() {
        Log.d("HomeViewModel", "fetchTrendingMovies() called")
        viewModelScope.launch {
            _homeState.value = _homeState.value.copy(isLoading = true, error = null)
            repository.fetchTrendingMovies().collectAndHandle(
                onError = {
                    Log.e("HomeViewModel", "Error during fetchTrendingMovies: ${it.message}")
                    _homeState.update { state ->
                        state.copy(isLoading = false, error = it.message, trendingMovies = state.trendingMovies)
                    }
                },
                onLoading = {
                    Log.d("HomeViewModel", "Trending Movies loading")
                    _homeState.update { state ->
                        state.copy(isLoading = true, error = null, trendingMovies = state.trendingMovies)
                    }
                }
            ) { movies ->
                Log.d("HomeViewModel", "Trending Movies updated in state: $movies")
                _homeState.update { state ->
                    state.copy(isLoading = false, error = null, trendingMovies = movies)
                }
            }
        }
    }

    data class HomeState(
        val movies: List<Movie> = emptyList(),
        val trendingMovies: List<Movie> = emptyList(),
        val error: String? = null,
        val isLoading: Boolean = false
    )
}
