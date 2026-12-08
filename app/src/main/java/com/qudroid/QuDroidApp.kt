package com.qudroid

import android.app.Application
import com.qudroid.core.Keeper

class QuDroidApp : Application() {
    override fun onCreate() {
        super.onCreate()
        Keeper.ensureChannel(this)
    }
}
