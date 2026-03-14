package com.codewithfk.newsfeed.presentation.mvi

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import com.codewithfk.newsfeed.presentation.ui.screens.NewsScreenContent
import org.koin.androidx.compose.koinViewModel

@Composable
fun MviScreen(viewModel: MviNewsViewModel = koinViewModel()) {

    val uiState = viewModel.uiState.collectAsState()
    NewsScreenContent(
        articles = uiState.value.filteredArticles,
        isLoading = uiState.value.isLoading,
        error = uiState.value.errorMessage,
        searchQuery = uiState.value.searchQuery,
        selectedCategory = uiState.value.selectedCategory,
        isShowingBookmarks = uiState.value.isShowingBookmarks,
        onSearchQueryChange = { viewModel.processIntent(NewsScreenIntent.SearchQueryChanged(it)) },
        onCategorySelected = { viewModel.processIntent(NewsScreenIntent.CategorySelected(it)) },
        onBookmarkClick = { viewModel.processIntent(NewsScreenIntent.ToggleBookmark(it)) },
        onToggleBookmarkFilter = { viewModel.processIntent(NewsScreenIntent.ToggleShowBookmarks) },
        onRetry = { viewModel.processIntent(NewsScreenIntent.Retry) }
    )
}