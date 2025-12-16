package com.toolbox.schonfeld.data.home.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class FilmResponse(
    val id: String? = null,
    val title: String? = null,
    val image: String? = null,
    val movieBanner: String? = null,
    val description: String? = null,
    val releaseDate: String? = null
)