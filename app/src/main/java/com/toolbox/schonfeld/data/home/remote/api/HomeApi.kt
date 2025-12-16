package com.toolbox.schonfeld.data.home.remote.api

import com.toolbox.schonfeld.data.home.remote.dto.FilmResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface HomeApi {
    @GET("films")
    suspend fun films(): Response<List<FilmResponse>>

    @GET("films/{id}")
    suspend fun film(@Path("id") id: String): Response<FilmResponse>
}