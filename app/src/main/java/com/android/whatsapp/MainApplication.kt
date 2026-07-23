package com.android.whatsapp

import android.app.Application
import com.android.whatsapp.core.platform.AppContainer
import com.android.whatsapp.core.platform.getModules

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        AppContainer.init(getModules())
    }
}