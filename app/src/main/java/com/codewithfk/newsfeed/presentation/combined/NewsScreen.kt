package com.codewithfk.newsfeed.presentation.combined

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import com.codewithfk.newsfeed.presentation.mvi.MviNewsViewModel
import com.codewithfk.newsfeed.presentation.mvi.NewsScreenIntent
import com.codewithfk.newsfeed.presentation.ui.screens.NewsScreenContent
import org.koin.androidx.compose.koinViewModel

@Composable
fun NewsScreen(viewModel: NewsViewModel = koinViewModel()) {

    val uiState = viewModel.uiState.collectAsState()
    NewsScreenContent(
        articles = uiState.value.filteredArticles,
        isLoading = uiState.value.isLoading,
        error = uiState.value.errorMessage,
        searchQuery = uiState.value.searchQuery,
        selectedCategory = uiState.value.selectedCategory,
        isShowingBookmarks = uiState.value.isShowingBookmarks,
        onSearchQueryChange = viewModel::onSearchQueryChange,
        onCategorySelected = viewModel::onCategorySelected,
        onBookmarkClick = viewModel::onBookmarkClick,
        onToggleBookmarkFilter = viewModel::onToggleBookmarkFilter,
        onRetry = viewModel::onRetry
    )
}