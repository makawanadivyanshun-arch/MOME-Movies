package dev.mome.nativeapp

import android.app.Application
import com.startapp.sdk.adsbase.StartAppSDK

class MomeApp : Application() {
    override fun onCreate() {
        super.onCreate()
        StartAppSDK.init(this, "211109686", false)
        // ટેસ્ટિંગ પૂરતું જ — લાઈવ APK બનાવતા પહેલાં false અથવા દૂર કરવું
        StartAppSDK.setTestAdsEnabled(true)
    }
}
