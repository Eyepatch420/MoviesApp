package com.example.movies_app.ui.home

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.collectIsDraggedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.movies_app.movie.domain.model.Movie
import com.example.movies_app.ui.Components.LoadingView
import com.example.movies_app.ui.home.components.BodyContent
import com.example.movies_app.ui.home.components.TopContent
import kotlinx.coroutines.delay

val defaultPadding = 16.dp
val itemSpacing = 8.dp


@Composable
fun HomeScreen(
    homeViewModel: HomeViewModel,
    modifier: Modifier = Modifier,
    onMovieClick: (Movie) -> Unit
) {
    val state by homeViewModel.homeState.collectAsStateWithLifecycle()
    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { state.movies.size }
    )
    val isDragged by pagerState.interactionSource.collectIsDraggedAsState()
    var isAutoScrolling by remember { mutableStateOf(true) }

    // Auto-scroll logic remains as in your code
    LaunchedEffect(pagerState.currentPage, isDragged) {
        if (isDragged) {
            isAutoScrolling = false
        } else {
            isAutoScrolling = true
            delay(5000)
            if (state.movies.isNotEmpty()) {
                val target = if (pagerState.currentPage < state.movies.size - 1) {
                    pagerState.currentPage + 1
                } else 0
                pagerState.scrollToPage(target)
            }
        }
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize().background(Color.Gray)) {
        val boxHeight = maxHeight
        val topItemHeight = boxHeight * 0.35f
        val bodyItemHeight = boxHeight * 0.65f

        // Error overlay
        AnimatedVisibility(visible = state.error != null) {
            Text(
                text = state.error ?: "Unknown error",
                color = MaterialTheme.colorScheme.error,
                maxLines = 2,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Gray)
                    .padding(defaultPadding) // 16.dp
            )
        }

        // Main Content
        AnimatedVisibility(
            visible = !state.isLoading && (state.error == null || state.movies.isNotEmpty())
        ) {
            Column {
                Box(
                    modifier = Modifier
                        .height(topItemHeight)
                        .fillMaxWidth()
                ) {
                    HorizontalPager(
                        state = pagerState,
                        contentPadding = PaddingValues(0.dp),
                        pageSize = PageSize.Fill,
                        pageSpacing = itemSpacing // 8.dp
                    ) { pageIndex ->
                        if (state.movies.isNotEmpty() && pageIndex < state.movies.size) {
                            val movie = state.movies[pageIndex]
                            TopContent(
                                modifier = Modifier.fillMaxSize(),
                                movie = movie,
                                onMovieClick = onMovieClick
                            )
                        }
                    }
                }
                BodyContent(
                    modifier = Modifier
                        .height(bodyItemHeight)
                        .fillMaxWidth(),
                    movies = state.movies,
                    trendingMovies = state.trendingMovies,
                    onMovieClick = onMovieClick
                )
            }
        }

        // Loading overlay


    }
    LoadingView(isLoading = state.isLoading)
}
