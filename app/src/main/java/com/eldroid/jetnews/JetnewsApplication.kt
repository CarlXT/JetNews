package com.eldroid.jetnews

import android.app.Application
import com.eldroid.jetnews.data.AppContainer
import com.eldroid.jetnews.data.AppContainerImpl

class JetnewsApplication : Application() {

    // AppContainer instance used by the rest of classes to obtain dependencies
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainerImpl(this)
    }
}
