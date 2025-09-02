package com.example.movies_app.movie.data.Mapper_Impl

import com.example.movies_app.Common.Data.ApiMapper
import com.example.movies_app.movie.data.remote.models.MovieDto
import com.example.movies_app.movie.domain.model.Movie
import com.example.movies_app.utils.GenreConstants

class MovieApiMapperImpl: ApiMapper<List<Movie>, MovieDto> {
    override fun mapToDomain(apiDto: MovieDto): List<Movie> { // Changed to non-nullable List<Movie>
        return apiDto.results?.map {
            Movie(
                backdropPath = formatEmptyValue(it?.backdropPath),
                genreIds = formatGenre(it?.genreIds),
                id = it?.id ?: 0,
                originalLanguage = formatEmptyValue(it?.originalLanguage),
                originalTitle = formatEmptyValue(it?.originalTitle),
                overview = formatEmptyValue(it?.overview),
                popularity = it?.popularity ?: 0.0,
                posterPath = formatEmptyValue(it?.posterPath),
                releaseDate = formatEmptyValue(it?.releaseDate),
                title = formatEmptyValue(it?.title),
                voteAverage = it?.voteAverage ?: 0.0,
                voteCount = it?.voteCount ?: 0,
                video = it?.video ?: false
            )
        } ?: emptyList() // Provide an empty list if apiDto.results is null
    }

    private fun formatEmptyValue(value: String?, defaultValue: String = ""): String {
        if (value.isNullOrEmpty()) {
            // Consider if "Unknown " + defaultValue is the desired format for all cases.
            // If defaultValue is meant to be a standalone fallback, you might just want:
            // return defaultValue
            return "Unknown $defaultValue"
        }
        return value
    }

    private fun formatGenre(genreIds: List<Int?>?): List<String> {
        return genreIds?.mapNotNull { genreId -> // Use mapNotNull to filter out nulls if GenreConstants.getGenreNameById can't handle null
            genreId?.let { GenreConstants.getGenreNameById(it) }
        } ?: emptyList()
    }
}
