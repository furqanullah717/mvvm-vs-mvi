package com.codewithfk.newsfeed.domain.usecase

class ToogleArticleUseCase(
    private val newsRepository: com.codewithfk.newsfeed.domain.repository.NewsRepository
) {

    suspend fun execute(articleId: String): List<com.codewithfk.newsfeed.domain.model.Article> {
        return newsRepository.toggleBookmark(articleId)
    }
}