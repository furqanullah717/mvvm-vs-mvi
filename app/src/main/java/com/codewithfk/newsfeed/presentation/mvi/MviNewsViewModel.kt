package com.codewithfk.newsfeed.presentation.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codewithfk.newsfeed.domain.model.Article
import com.codewithfk.newsfeed.data.repository.ArticleRepositoryImpl
import com.codewithfk.newsfeed.domain.usecase.GetArticlesUseCase
import com.codewithfk.newsfeed.domain.usecase.ToogleArticleUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MviNewsViewModel(
    private val getArticlesUseCase: GetArticlesUseCase,
    private val toggleUseCase: ToogleArticleUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<NewsScreenContract>(NewsScreenContract())
    val uiState: StateFlow<NewsScreenContract> = _uiState.asStateFlow()

    private val allArticle = MutableStateFlow<List<Article>>(emptyList())

    init {
        loadArticles()
    }

    fun processIntent(intent: NewsScreenIntent) {
        when (intent) {
            is NewsScreenIntent.SearchQueryChanged -> onSearchQueryChange(intent.query)
            is NewsScreenIntent.CategorySelected -> onCategorySelected(intent.category)
            is NewsScreenIntent.ToggleShowBookmarks -> onToggleBookmarkFilter()
            is NewsScreenIntent.ToggleBookmark -> onBookmarkClick(intent.articleId)
            is NewsScreenIntent.Retry -> onRetry()
        }
    }

    private fun loadArticles() {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
                val articles = getArticlesUseCase.execute()
                allArticle.value = articles
                _uiState.value = _uiState.value.copy(filteredArticles = articles, isLoading = false)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Failed to load articles: ${e.message}"
                )
            } finally {
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }


    private fun onSearchQueryChange(query: String) {
        _uiState.value =
            _uiState.value.copy(
                searchQuery = query,
                filteredArticles = filterArticles(
                    query = query,
                    category = _uiState.value.selectedCategory,
                    showBookmarks = _uiState.value.isShowingBookmarks
                )
            )
    }

    private fun onCategorySelected(category: String) {
        _uiState.value =
            _uiState.value.copy(
                selectedCategory = category,
                filteredArticles = filterArticles(
                    query = _uiState.value.searchQuery,
                    category = category,
                    showBookmarks = _uiState.value.isShowingBookmarks
                )
            )

    }

    private fun onToggleBookmarkFilter() {
        _uiState.value =
            _uiState.value.copy(
                isShowingBookmarks = !_uiState.value.isShowingBookmarks,
                filteredArticles = filterArticles(
                    query = _uiState.value.searchQuery,
                    category = _uiState.value.selectedCategory,
                    showBookmarks = !_uiState.value.isShowingBookmarks
                )
            )

    }

    private fun onBookmarkClick(articleId: String) {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
                allArticle.value = toggleUseCase.execute(articleId)
                _uiState.value = filterArticles(
                    query = _uiState.value.searchQuery,
                    category = _uiState.value.selectedCategory,
                    showBookmarks = _uiState.value.isShowingBookmarks
                ).let { filtered ->
                    _uiState.value.copy(filteredArticles = filtered)
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Failed to update bookmark: ${e.message}"
                )
            } finally {
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }

    private fun onRetry() {
        loadArticles()
    }

    private fun filterArticles(
        query: String,
        category: String,
        showBookmarks: Boolean
    ): List<Article> {
        val res = allArticle.value.filter {
            val matchesQuery = it.title.contains(query, ignoreCase = true) ||
                    it.description.contains(query, ignoreCase = true)
            val matchesCategory = category == "All" || it.category == category
            val matchesBookmark = !showBookmarks || it.isBookmarked
            matchesQuery && matchesCategory && matchesBookmark
        }

        return res
    }

}