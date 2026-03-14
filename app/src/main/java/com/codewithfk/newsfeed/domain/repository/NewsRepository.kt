package com.codewithfk.newsfeed.domain.repository

import com.codewithfk.newsfeed.domain.model.Article

interface NewsRepository {
    suspend fun getArticles(): List<Article>

    suspend fun toggleBookmark(articleId: String): List<Article>
}