package dev.mome.nativeapp

import android.app.Activity
import com.startapp.sdk.adsbase.StartAppAd

class MidRollAdScheduler(
    private val minGapMs: Long = 8 * 60 * 1000L
) {
    private val shownMarkMs = mutableSetOf<Long>()
    private var lastAdShownAtMs = 0L

    fun resetForNewVideo() {
        shownMarkMs.clear()
    }

    fun checkAndShowAd(activity: Activity, durationMs: Long, positionMs: Long) {
        if (durationMs <= 0L) return

        val marksMs = buildScheduleMs(durationMs)
        val now = System.currentTimeMillis()

        for (mark in marksMs) {
            if (positionMs >= mark && mark !in shownMarkMs) {
                if (now - lastAdShownAtMs >= minGapMs) {
                    shownMarkMs.add(mark)
                    lastAdShownAtMs = now
                    StartAppAd.showAd(activity)
                }
                break
            }
        }
    }

    private fun buildScheduleMs(durationMs: Long): List<Long> {
        val minutes = durationMs / 60_000L
        return when {
            minutes < 8L -> emptyList()
            minutes <= 15L -> listOf(4L * 60_000L)
            minutes <= 45L -> listOf(10L * 60_000L, 22L * 60_000L)
            minutes <= 90L -> listOf(15L * 60_000L, 35L * 60_000L, 60L * 60_000L)
            else -> listOf(
                15L * 60_000L,
                35L * 60_000L,
                55L * 60_000L,
                75L * 60_000L,
                95L * 60_000L
            )
        }
    }
}
