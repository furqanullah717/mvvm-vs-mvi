package com.codewithfk.newsfeed.di

import com.codewithfk.newsfeed.datasource.FakeArticleDataSource
import com.codewithfk.newsfeed.repository.ArticleRepository
import org.koin.dsl.module

val appModule = module {

    single { FakeArticleDataSource() }
    single<ArticleRepository> { ArticleRepository(get()) }
}
