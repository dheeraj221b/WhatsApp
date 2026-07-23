package com.android.whatsapp.core.platform

import com.android.whatsapp.features.home.HomeModule
import com.android.whatsapp.features.profile.ProfileModule

fun getModules(): List<PlatformModule>{
    return listOf(
        HomeModule(),
        ProfileModule()
    )
}