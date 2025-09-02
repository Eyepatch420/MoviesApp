package com.example.movies_app.di

import com.example.movies_app.Common.Data.ApiMapper
import com.example.movies_app.movie.data.Mapper_Impl.MovieApiMapperImpl
import com.example.movies_app.movie.data.remote.api.MovieApiService
import com.example.movies_app.movie.data.remote.models.MovieDto
import com.example.movies_app.movie.data.repository.MovieRepositoryImpl
import com.example.movies_app.movie.domain.Repository.MovieRepository
import com.example.movies_app.movie.domain.model.Movie
import com.example.movies_app.utils.K
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MovieModule {
    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    @Provides
    @Singleton
    fun provideMovieRepository(
        movieApiService: MovieApiService,
        movieApiMapper: ApiMapper<List<Movie>, MovieDto>
    ): MovieRepository = MovieRepositoryImpl(movieApiService, movieApiMapper)

    @Provides
    @Singleton
    fun provideMovieApiMapper(): ApiMapper<List<Movie>, MovieDto> = MovieApiMapperImpl()

    @Provides
    @Singleton
    fun provideMovieApiService(): MovieApiService {
        val contentType = "application/json".toMediaType()
        return Retrofit.Builder()
            .baseUrl(K.BASE_URL)
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()
            .create(MovieApiService::class.java)
    }
}
