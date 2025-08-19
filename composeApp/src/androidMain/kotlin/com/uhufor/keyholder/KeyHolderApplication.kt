package com.uhufor.keyholder

import android.app.Application
import com.uhufor.keyholder.di.initKoin

class KeyHolderApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin()
    }
}
