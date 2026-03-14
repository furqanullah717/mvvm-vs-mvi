package com.codewithfk.newsfeed

import android.app.Application
import com.codewithfk.newsfeed.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class NewsFeedApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@NewsFeedApp)
            modules(appModule)
        }
    }
}
