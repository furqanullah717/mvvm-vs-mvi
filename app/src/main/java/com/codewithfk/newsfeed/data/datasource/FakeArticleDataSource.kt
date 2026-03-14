package com.codewithfk.newsfeed.data.datasource

import com.codewithfk.newsfeed.domain.model.Article
import kotlinx.coroutines.delay

class FakeArticleDataSource {

    private val articles = mutableListOf(
        Article(
            id = "1",
            title = "Kotlin 2.1 Released: What's New for Android Developers",
            description = "JetBrains officially releases Kotlin 2.1 with major improvements to the K2 compiler, smarter type inference, and new language features that simplify everyday Android development patterns.",
            imageUrl = "https://picsum.photos/seed/kotlin21/800/450",
            source = "Kotlin Blog",
            publishedAt = "2 hours ago",
            category = "Tech"
        ),
        Article(
            id = "2",
            title = "Jetpack Compose 1.8 Brings Lazy Layout Performance Overhaul",
            description = "The latest Compose release ships with significant performance improvements to LazyColumn and LazyRow, reducing recomposition overhead by up to 40% in complex list scenarios.",
            imageUrl = "https://picsum.photos/seed/compose18/800/450",
            source = "Android Developers",
            publishedAt = "4 hours ago",
            category = "Android"
        ),
        Article(
            id = "3",
            title = "Why MVI is Replacing MVVM in Modern Compose Apps",
            description = "More teams are adopting MVI as their primary UI architecture in Compose projects. We explore the reasons behind the shift and what it means for codebases at scale.",
            imageUrl = "https://picsum.photos/seed/mviarch/800/450",
            source = "Medium – Android Weekly",
            publishedAt = "6 hours ago",
            category = "Architecture"
        ),
        Article(
            id = "4",
            title = "Google I/O 2025: Everything Announced for Android Developers",
            description = "From Gemini integration in Android Studio to major Wear OS updates, here's a full breakdown of every developer-focused announcement from this year's Google I/O.",
            imageUrl = "https://picsum.photos/seed/googleio25/800/450",
            source = "The Verge",
            publishedAt = "8 hours ago",
            category = "News"
        ),
        Article(
            id = "5",
            title = "Compose Multiplatform 1.7 Adds Full iOS Production Support",
            description = "JetBrains declares CMP iOS support production-ready, with stable API coverage, native interop improvements, and a new migration guide for teams coming from SwiftUI.",
            imageUrl = "https://picsum.photos/seed/cmp17/800/450",
            source = "JetBrains Blog",
            publishedAt = "10 hours ago",
            category = "KMP"
        ),
        Article(
            id = "6",
            title = "Clean Architecture in 2025: Is It Still Worth the Boilerplate?",
            description = "As tooling evolves and AI-assisted coding becomes mainstream, developers are questioning whether traditional Clean Architecture patterns are still worth the overhead. We take a balanced look.",
            imageUrl = "https://picsum.photos/seed/cleanarch/800/450",
            source = "ProAndroidDev",
            publishedAt = "12 hours ago",
            category = "Architecture"
        ),
        Article(
            id = "7",
            title = "Koin 4.0 Released: Faster Startup and New DSL Features",
            description = "Koin 4.0 ships with a completely rewritten core that reduces app startup time and introduces a cleaner DSL for defining modules, with full CMP support out of the box.",
            imageUrl = "https://picsum.photos/seed/koin4/800/450",
            source = "Koin Blog",
            publishedAt = "1 day ago",
            category = "Tools"
        ),
        Article(
            id = "8",
            title = "Android 16 Preview: Predictive Back, Live Updates and More",
            description = "Google drops the first Android 16 developer preview. The headline features include system-level predictive back gestures, improved live update notifications, and refined adaptive layouts.",
            imageUrl = "https://picsum.photos/seed/android16/800/450",
            source = "9to5Google",
            publishedAt = "1 day ago",
            category = "Android"
        ),
        Article(
            id = "9",
            title = "Building Offline-First Apps with Room and WorkManager",
            description = "A deep dive into architecting offline-first Android apps using Room for local persistence, WorkManager for background sync, and a Repository layer that handles conflict resolution.",
            imageUrl = "https://picsum.photos/seed/offlinefirst/800/450",
            source = "CodeWithFK",
            publishedAt = "2 days ago",
            category = "Tutorial"
        ),
        Article(
            id = "10",
            title = "Coroutines vs RxJava in 2025: The Final Verdict",
            description = "With Kotlin Coroutines now mature and Flow covering most reactive use cases, we revisit the Coroutines vs RxJava debate and explain why most teams have made the full switch.",
            imageUrl = "https://picsum.photos/seed/coroutines/800/450",
            source = "Kotlin Weekly",
            publishedAt = "2 days ago",
            category = "Tech"
        ),
        Article(
            id = "11",
            title = "How to Pass Google Play's Data Safety Section Without Headaches",
            description = "A practical walkthrough of Google Play's data safety requirements, covering what counts as user data, how to declare collection practices, and common mistakes that lead to policy rejections.",
            imageUrl = "https://picsum.photos/seed/playsafety/800/450",
            source = "Android Police",
            publishedAt = "3 days ago",
            category = "News"
        ),
        Article(
            id = "12",
            title = "Baseline Profiles: The Easiest Performance Win in Android",
            description = "Baseline Profiles can reduce app startup time by up to 30% with minimal effort. Here's a step-by-step guide to generating, verifying, and shipping them with your next release.",
            imageUrl = "https://picsum.photos/seed/baseline/800/450",
            source = "CodeWithFK",
            publishedAt = "3 days ago",
            category = "Tutorial"
        )
    )

    suspend fun fetchArticles(): List<Article> {
        delay(1500)
        return articles.toList()
    }

    suspend fun toggleBookmark(articleId: String): List<Article> {
        delay(300)
        val index = articles.indexOfFirst { it.id == articleId }
        if (index != -1) {
            articles[index] = articles[index].copy(
                isBookmarked = !articles[index].isBookmarked
            )
        }
        return articles.toList()
    }
}
