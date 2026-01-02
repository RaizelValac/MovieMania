package com.example.moviemania

import android.app.Application
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import dagger.Provides
import dagger.hilt.android.HiltAndroidApp
import dalvik.system.ApplicationRuntime
import javax.inject.Inject

@HiltAndroidApp
class MovieApplication: Application(), Configuration.Provider {

    @Inject
    lateinit var workerFactory: HiltWorkerFactory

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()

}