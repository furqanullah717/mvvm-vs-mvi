package com.codewithfk.newsfeed.presentation.mvvm

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import com.codewithfk.newsfeed.presentation.ui.screens.NewsScreenContent
import org.koin.androidx.compose.koinViewModel

@Composable
fun MvvmNewsScreen(viewModel: MvvmNewsViewModel = koinViewModel()) {

    val article = viewModel.filteredArticle.collectAsState()
    val isLoading = viewModel.isLoading.collectAsState()
    val error = viewModel.error.collectAsState()
    val searchQuery = viewModel.searchQuery.collectAsState()
    val selectedCategory = viewModel.selectedCategory.collectAsState()
    val isShowingBookmarks = viewModel.isShowingBookmarks.collectAsState()


    NewsScreenContent(
        articles = article.value,
        isLoading = isLoading.value,
        error = error.value,
        searchQuery = searchQuery.value,
        selectedCategory = selectedCategory.value,
        isShowingBookmarks = isShowingBookmarks.value,
        onSearchQueryChange = viewModel::onSearchQueryChange,
        onCategorySelected = viewModel::onCategorySelected,
        onBookmarkClick = viewModel::onBookmarkClick,
        onToggleBookmarkFilter = viewModel::onToggleBookmarkFilter,
        onRetry = viewModel::onRetry
    )
}