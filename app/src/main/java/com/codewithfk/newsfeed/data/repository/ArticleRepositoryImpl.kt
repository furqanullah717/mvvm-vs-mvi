package com.codewithfk.newsfeed.data.repository

import com.codewithfk.newsfeed.data.datasource.FakeArticleDataSource
import com.codewithfk.newsfeed.domain.model.Article
import com.codewithfk.newsfeed.domain.repository.NewsRepository

class ArticleRepositoryImpl(
    private val dataSource: FakeArticleDataSource
) : NewsRepository {

    override suspend fun getArticles(): List<Article> =
        dataSource.fetchArticles()

    override suspend fun toggleBookmark(articleId: String): List<Article> =
        dataSource.toggleBookmark(articleId)
}