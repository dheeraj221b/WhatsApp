package com.android.whatsapp.features.home

import com.android.whatsapp.core.platform.PlatformModule
import com.android.whatsapp.core.platform.Registry
import com.android.whatsapp.features.home.api.HomeInternalApi
import com.android.whatsapp.features.home.api.HomeInternalApiImpl

class HomeModule : PlatformModule {
    override fun onCreate(registry: Registry) {
        registry.registerApi<HomeInternalApi> { HomeInternalApiImpl() }
        registry.registerApi<HomeApi> { HomeApiImpl() }
    }
}