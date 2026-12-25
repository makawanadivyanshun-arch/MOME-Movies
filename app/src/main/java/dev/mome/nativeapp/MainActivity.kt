package dev.mome.nativeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.startapp.sdk.adsbase.StartAppAd
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {

    private val adScheduler = MidRollAdScheduler()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MomeHomeScreen(
                        modifier = Modifier.padding(innerPadding),
                        onTriggerMidRollCheck = { durationMs, positionMs ->
                            adScheduler.checkAndShowAd(
                                activity = this@MainActivity,
                                durationMs = durationMs,
                                positionMs = positionMs
                            )
                        },
                        onResetVideo = {
                            adScheduler.resetForNewVideo()
                        }
                    )
                }
            }
        }
    }

    override fun onPause() {
        StartAppAd.onPause(this)
        super.onPause()
    }

    override fun onResume() {
        super.onResume()
        StartAppAd.onResume(this)
    }
}

@Composable
private fun MomeHomeScreen(
    modifier: Modifier = Modifier,
    onTriggerMidRollCheck: (durationMs: Long, positionMs: Long) -> Unit,
    onResetVideo: () -> Unit
) {
    // ઉદાહરણ માટે 10 મિનિટ (600,000 ms) નો વિડિયો સમય
    val demoDurationMs = 10 * 60 * 1000L
    var positionMs by remember { mutableLongStateOf(0L) }
    var isPlaying by remember { mutableLongStateOf(0L) }

    LaunchedEffect(isPlaying) {
        if (isPlaying == 1L) {
            while (positionMs < demoDurationMs) {
                delay(5_000L)
                positionMs += 15_000L
                onTriggerMidRollCheck(demoDurationMs, positionMs)
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "MOME Movies",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Position: ${positionMs / 1000}s / ${demoDurationMs / 1000}s"
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = { isPlaying = if (isPlaying == 1L) 0L else 1L }) {
            Text(if (isPlaying == 1L) "Pause Demo" else "Start Mid-Roll Test")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Button(
            onClick = {
                isPlaying = 0L
                positionMs = 0L
                onResetVideo()
            }
        ) {
            Text("Reset Video")
        }
    }
}
