package com.example.movies_app.ui.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.shrinkOut
// Removed: import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.movies_app.movie.domain.model.Movie // Added import
import com.example.movies_app.ui.details.MovieDetailScreen
import com.example.movies_app.ui.home.HomeScreen
import com.example.movies_app.ui.home.HomeViewModel // Added import

@Composable
fun MovieNavigationGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Route.HomeScreen().route
    ) {
        composable(
            route = Route.HomeScreen().route,
            enterTransition = { fadeIn() + scaleIn() },
            exitTransition = { fadeOut() + shrinkOut() }
        ) {
            HomeScreen(
                homeViewModel = hiltViewModel(), // Added homeViewModel
                onMovieClick = { movie: Movie -> // Changed signature to accept Movie
                    navController.navigate(
                        Route.FilmScreen().getRouteWithArgs(id = movie.id) // Used movie.id
                    )
                }
            )
        }

        composable(
            route = Route.FilmScreen().route,
            enterTransition = { fadeIn() + scaleIn() },
            exitTransition = { fadeOut() + shrinkOut() }
        ) {
            MovieDetailScreen(
                // movieDetailViewModel = hiltViewModel(), // Can rely on default or be explicit
                onNavigateBack = { // Changed onNavigateUp to onNavigateBack
                    navController.navigateUp()
                },
                onMovieClick = { id: Int ->
                    navController.navigate(
                        Route.FilmScreen().getRouteWithArgs(id = id)
                    ) {
                        launchSingleTop = true
                        popUpTo(navController.graph.findStartDestination().id) {
                            inclusive = false
                        }
                    }
                },
                onActorClick = {
                    // TODO: Navigate to Actor Screen
                }
            )
        }
    }
}
