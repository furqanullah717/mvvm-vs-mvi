package com.codewithfk.newsfeed.domain.usecase

import com.codewithfk.newsfeed.domain.repository.NewsRepository

class GetArticlesUseCase(private val newsRepository: NewsRepository) {

    suspend fun execute(): List<com.codewithfk.newsfeed.domain.model.Article> {
        return newsRepository.getArticles()
    }
}