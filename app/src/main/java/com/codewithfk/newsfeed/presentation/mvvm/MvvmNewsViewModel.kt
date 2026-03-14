package com.codewithfk.newsfeed.presentation.mvvm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codewithfk.newsfeed.domain.model.Article
import com.codewithfk.newsfeed.data.repository.ArticleRepositoryImpl
import com.codewithfk.newsfeed.domain.usecase.GetArticlesUseCase
import com.codewithfk.newsfeed.domain.usecase.ToogleArticleUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MvvmNewsViewModel(
    private val getArticlesUseCase: GetArticlesUseCase,
    private val toggleUseCase: ToogleArticleUseCase
) : ViewModel() {

    private val _articles = MutableStateFlow<List<Article>>(emptyList())

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory = _selectedCategory.asStateFlow()

    private val _isShowingBookmarks = MutableStateFlow(false)
    val isShowingBookmarks = _isShowingBookmarks.asStateFlow()

    init {
        loadArticles()
    }

    private fun loadArticles() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val articles = getArticlesUseCase.execute()
                _articles.value = articles
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Failed to load articles: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    val filteredArticle: StateFlow<List<Article>> = combine(
        _articles,
        _searchQuery,
        _selectedCategory,
        _isShowingBookmarks
    ) { articles, query, category, showBookmarks ->
        articles.filter { article ->
            val matchesQuery = article.title.contains(query, ignoreCase = true) ||
                    article.description.contains(query, ignoreCase = true)
            val matchesCategory = category == "All" || article.category == category
            val matchesBookmark = !showBookmarks || article.isBookmarked
            matchesQuery && matchesCategory && matchesBookmark
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onCategorySelected(category: String) {
        _selectedCategory.value = category
    }

    fun onToggleBookmarkFilter() {
        _isShowingBookmarks.value = !_isShowingBookmarks.value
    }

    fun onBookmarkClick(articleId: String) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val updatedArticles = toggleUseCase.execute(articleId)
                _articles.value = updatedArticles
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Failed to update bookmark: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun onRetry() {
        // Handle retry logic here
    }

}