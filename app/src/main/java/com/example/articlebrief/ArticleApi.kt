package com.example.articlebrief

import retrofit2.http.GET
import retrofit2.http.Query

interface ArticleApi {
    @GET("search")
    suspend fun getArticles(
        @Query("api-key") apiKey: String,
        @Query("show-fields") showFields: String = "trailText"
    ): ArticleResponse
}

