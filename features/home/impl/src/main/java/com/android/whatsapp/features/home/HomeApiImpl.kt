package com.android.whatsapp.features.home

import androidx.fragment.app.Fragment
import com.android.whatsapp.features.home.ui.HomeFragment

class HomeApiImpl : HomeApi {
    override fun getHomeFragment(): Fragment {
        return HomeFragment.newInstance()
    }
}