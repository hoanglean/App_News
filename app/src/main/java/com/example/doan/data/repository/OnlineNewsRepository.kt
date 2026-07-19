package com.example.doan.data.repository

import com.example.doan.BuildConfig.API_KEY
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.statement.HttpResponse

class OnlineNewsRepository(
    private val networkModule: HttpClient
) {
    private val baseUrl = "https://newsapi.org/v2/everything"

    suspend fun getNews(category: String): HttpResponse {
        return networkModule.get(baseUrl) {
            parameter("q", category)
            parameter("apiKey", API_KEY)
        }
    }

    suspend fun searchNews(searchQuery: String): HttpResponse {
        return networkModule.get(baseUrl) {
            parameter("q", searchQuery)
            parameter("apiKey", API_KEY)
        }
    }
}
