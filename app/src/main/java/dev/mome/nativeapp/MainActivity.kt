package dev.mome.nativeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.startapp.sdk.adsbase.StartAppAd

class MainActivity : ComponentActivity() {
    private var adScheduler: MidRollAdScheduler? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val scheduler = MidRollAdScheduler(this)
        scheduler.preload()
        adScheduler = scheduler

        setContent {
            val activeScheduler = remember { scheduler }
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "MOME Movies", style = MaterialTheme.headlineMedium)
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = { activeScheduler.showNow() }) {
                        Text(text = "Test Mid-Roll Ad")
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        StartAppAd.onResume(this)
    }

    override fun onPause() {
        super.onPause()
        StartAppAd.onPause(this)
    }
}
