package com.android.whatsapp.features.profile

import com.android.whatsapp.core.platform.PlatformModule
import com.android.whatsapp.core.platform.Registry

class ProfileModule : PlatformModule {
    override fun onCreate(registry: Registry) {
        registry.registerApi<ProfileInternalApi> { ProfileInternalApiImpl() }
    }
}