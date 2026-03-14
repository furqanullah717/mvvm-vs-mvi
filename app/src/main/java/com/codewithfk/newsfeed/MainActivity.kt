package com.codewithfk.newsfeed

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.codewithfk.newsfeed.ui.screens.NewsScreenContent
import com.codewithfk.newsfeed.ui.theme.NewsFeedTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsFeedTheme {
                NewsScreenContent(
                    articles = null,
                    isLoading = true,
                    error = null,
                    searchQuery = "",
                    selectedCategory = "All",
                    isShowingBookmarks = false,
                    onSearchQueryChange = {},
                    onCategorySelected = {},
                    onBookmarkClick = {},
                    onToggleBookmarkFilter = {},
                    onRetry = {},
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}
