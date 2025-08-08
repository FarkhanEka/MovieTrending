package com.example.myapplication.repository

import com.example.myapplication.data.model.ResultsItem
import com.example.myapplication.data.network.ApiService
import javax.inject.Inject

class MovieRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun getTrendingWeek(apiKey: String, language: String): List<ResultsItem> {
        val response = apiService.getMoviesTrendingWeek(apiKey, language)
        return if (response.isSuccessful) {
            response.body()?.results ?: emptyList()
        } else {
            emptyList()
        }
    }
}