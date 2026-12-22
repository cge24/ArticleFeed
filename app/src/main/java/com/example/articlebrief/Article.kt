package com.example.articlebrief

data class ArticleResponse(val response: ResponseBody)

data class ResponseBody(val results: List<Article>)

data class Article(
    val id: String?,
    val webTitle: String?,
    val webUrl: String?,
    val sectionName: String?,
    val fields: ArticleFields?
)

data class ArticleFields(val trailText: String?)