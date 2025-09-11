package com.example.movies_app.movie_detail.data.remote.models

import com.example.movies_app.movie_detail.data.remote.models.CastDto // Added import
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Credits(
    @SerialName("cast")
    val cast: List<CastDto?>? = null, // Changed Cast to CastDto
    @SerialName("crew")
    val crew: List<Crew?>? = null
)