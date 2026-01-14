package com.geeks.rickmorty

import android.app.Application
import com.geeks.rickmorty.data.datasource.networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(networkModule)
        }
    }
}
