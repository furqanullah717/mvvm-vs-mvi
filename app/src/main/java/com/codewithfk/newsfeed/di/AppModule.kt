package com.codewithfk.newsfeed.di

import com.codewithfk.newsfeed.data.datasource.FakeArticleDataSource
import com.codewithfk.newsfeed.presentation.mvi.MviNewsViewModel
import com.codewithfk.newsfeed.presentation.mvvm.MvvmNewsViewModel
import com.codewithfk.newsfeed.data.repository.ArticleRepositoryImpl
import com.codewithfk.newsfeed.domain.repository.NewsRepository
import com.codewithfk.newsfeed.domain.usecase.GetArticlesUseCase
import com.codewithfk.newsfeed.domain.usecase.ToogleArticleUseCase
import com.codewithfk.newsfeed.presentation.combined.NewsViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { FakeArticleDataSource() }
    single<NewsRepository> { ArticleRepositoryImpl(get()) }
    viewModel<MvvmNewsViewModel> { MvvmNewsViewModel(get(),get()) }
    viewModel<MviNewsViewModel> { MviNewsViewModel(get(),get()) }
    viewModel<NewsViewModel> { NewsViewModel(get(),get()) }
    factory { GetArticlesUseCase(get()) }
    factory { ToogleArticleUseCase(get()) }
}
