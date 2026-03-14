package com.codewithfk.newsfeed.domain.model

data class Article(
    val id: String,
    val title: String,
    val description: String,
    val imageUrl: String,
    val source: String,
    val publishedAt: String,
    val category: String,
    val isBookmarked: Boolean = false
)
