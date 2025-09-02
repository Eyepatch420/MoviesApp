package com.example.movies_app.Common.Data

// Removed: import com.example.movies_app.movie.domain.model.Movie
// It's better if the generic Domain type defines what's needed.

interface ApiMapper<Domain,Entity> {
    fun mapToDomain(apiDto: Entity): Domain // Changed return type to Domain
}