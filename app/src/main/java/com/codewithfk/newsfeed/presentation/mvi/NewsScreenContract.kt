package com.codewithfk.newsfeed.presentation.mvi

import com.codewithfk.newsfeed.domain.model.Article

data class NewsScreenContract(
    val filteredArticles: List<Article> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val searchQuery: String = "",
    val selectedCategory: String = "All",
    val isShowingBookmarks: Boolean = false
)

sealed class NewsScreenIntent {
    data class SearchQueryChanged(val query: String) : NewsScreenIntent()
    data class CategorySelected(val category: String) : NewsScreenIntent()
    object ToggleShowBookmarks : NewsScreenIntent()
    data class ToggleBookmark(val articleId: String) : NewsScreenIntent()
    object Retry : NewsScreenIntent()
}