package dev.mome.nativeapp

import android.app.Application
import com.startapp.sdk.adsbase.StartAppAd
import com.startapp.sdk.adsbase.StartAppSDK

class MomeApp : Application() {
    override fun onCreate() {
        super.onCreate()
        StartAppSDK.init(this, "211109686", false)
        StartAppAd.disableSplash()
    }
}
