package com.example.myapplication.data.network

import com.example.myapplication.data.model.ResponseMovies
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("trending/movie/day")
    suspend fun getMoviesTrendingWeek(
        @Query("api_key") apiKey: String,
        @Query("language") language: String
    ): Response<ResponseMovies>
}