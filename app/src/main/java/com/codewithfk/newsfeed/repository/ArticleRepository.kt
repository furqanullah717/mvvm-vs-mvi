package com.codewithfk.newsfeed.repository

import com.codewithfk.newsfeed.datasource.FakeArticleDataSource
import com.codewithfk.newsfeed.model.Article

class ArticleRepository(
    private val dataSource: FakeArticleDataSource
) {

    suspend fun getArticles(): List<Article> =
        dataSource.fetchArticles()

    suspend fun toggleBookmark(articleId: String): List<Article> =
        dataSource.toggleBookmark(articleId)
}
