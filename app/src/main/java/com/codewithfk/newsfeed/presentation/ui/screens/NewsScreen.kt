package com.codewithfk.newsfeed.presentation.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.codewithfk.newsfeed.domain.model.Article
import com.codewithfk.newsfeed.presentation.ui.components.ArticleCard
import com.codewithfk.newsfeed.presentation.ui.components.CategoryChip
import com.codewithfk.newsfeed.presentation.ui.components.EmptyBookmarksScreen
import com.codewithfk.newsfeed.presentation.ui.components.ErrorScreen
import com.codewithfk.newsfeed.presentation.ui.components.LoadingScreen
import com.codewithfk.newsfeed.presentation.ui.components.NewsSearchBar

val ALL_CATEGORIES = listOf("All", "Tech", "Android", "Architecture", "KMP", "Tools", "News", "Tutorial")


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsScreenContent(
    articles: List<Article>?,
    isLoading: Boolean,
    error: String?,
    searchQuery: String,
    selectedCategory: String,
    isShowingBookmarks: Boolean,
    onSearchQueryChange: (String) -> Unit,
    onCategorySelected: (String) -> Unit,
    onBookmarkClick: (String) -> Unit,
    onToggleBookmarkFilter: () -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "NewsFeed",
                        style = MaterialTheme.typography.headlineMedium
                    )
                },
                actions = {
                    IconButton(onClick = onToggleBookmarkFilter) {
                        Icon(
                            imageVector = if (isShowingBookmarks)
                                Icons.Filled.Bookmark
                            else
                                Icons.Filled.BookmarkBorder,
                            contentDescription = "Toggle bookmarks",
                            tint = if (isShowingBookmarks)
                                MaterialTheme.colorScheme.primary
                            else
                                MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { paddingValues ->
        when {
            isLoading -> {
                LoadingScreen(
                    modifier = Modifier.padding(paddingValues)
                )
            }

            error != null -> {
                ErrorScreen(
                    message = error,
                    onRetry = onRetry,
                    modifier = Modifier.padding(paddingValues)
                )
            }

            isShowingBookmarks && articles.isNullOrEmpty() -> {
                EmptyBookmarksScreen(
                    modifier = Modifier.padding(paddingValues)
                )
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentPadding = PaddingValues(
                        start = 16.dp,
                        end = 16.dp,
                        top = 12.dp,
                        bottom = 24.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        NewsSearchBar(
                            query = searchQuery,
                            onQueryChange = onSearchQueryChange
                        )
                    }

                    item {
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            contentPadding = PaddingValues(vertical = 4.dp)
                        ) {
                            items(ALL_CATEGORIES) { category ->
                                CategoryChip(
                                    label = category,
                                    selected = selectedCategory == category,
                                    onClick = { onCategorySelected(category) }
                                )
                            }
                        }
                    }

                    item {
                        Text(
                            text = "${articles?.size ?: 0} article${if (articles?.size != 1) "s" else ""}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                    }

                    articles?.let {
                        items(
                            items = articles,
                            key = { it.id }
                        ) { article ->
                            ArticleCard(
                                article = article,
                                onBookmarkClick = onBookmarkClick
                            )
                        }
                    }

                }
            }
        }
    }
}