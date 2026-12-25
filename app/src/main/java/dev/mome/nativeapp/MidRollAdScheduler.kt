package dev.mome.nativeapp

import android.app.Activity
import com.startapp.sdk.adsbase.StartAppAd
import com.startapp.sdk.adsbase.adlisteners.AdEventListener

class MidRollAdScheduler(
    private val activity: Activity,
    private val intervalMs: Long = 10 * 60 * 1000L
) {
    private var lastAdTimeMs: Long = 0L
    private var startAppAd: StartAppAd? = null

    fun preload() {
        if (startAppAd == null) {
            startAppAd = StartAppAd(activity)
        }
        startAppAd?.loadAd(object : AdEventListener {
            override fun onReceiveAd(ad: com.startapp.sdk.adsbase.Ad) = Unit
            override fun onFailedToReceiveAd(ad: com.startapp.sdk.adsbase.Ad?) = Unit
        })
    }

    fun onPlaybackProgress(currentPositionMs: Long, durationMs: Long) {
        if (durationMs <= 0L || currentPositionMs < intervalMs) return
        if (currentPositionMs - lastAdTimeMs >= intervalMs) {
            lastAdTimeMs = currentPositionMs
            showNow()
        }
    }

    fun showNow() {
        val ad = startAppAd ?: StartAppAd(activity).also { startAppAd = it }
        ad.showAd()
        preload()
    }
}
