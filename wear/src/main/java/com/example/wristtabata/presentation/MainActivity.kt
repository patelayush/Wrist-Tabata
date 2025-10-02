/* While this template provides a good starting point for using Wear Compose, you can always
 * take a look at https://github.com/android/wear-os-samples/tree/main/ComposeStarter to find the
 * most up to date changes to the libraries and their usages.
 */

package com.example.wristtabata.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.CircularProgressIndicator
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TimeText
import androidx.wear.tooling.preview.devices.WearDevices
import com.example.wristtabata.R
import com.example.wristtabata.presentation.theme.WristTabataTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()

        super.onCreate(savedInstanceState)

        setTheme(android.R.style.Theme_DeviceDefault)

        setContent {
            WearApp("Android")
        }
    }
}

@Composable
fun WearApp(greetingName: String) {
    WristTabataTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colors.background),
            contentAlignment = Alignment.Center
        ) {
            val state = WorkoutState()
            // Calculate progress for the CircularProgressIndicator

            val infiniteTransition = rememberInfiniteTransition(label = "infinite")
            val progress by infiniteTransition.animateFloat(
                initialValue = state.currentTime.toFloat() / state.totalTime.toFloat(),
                targetValue = 0f,
                animationSpec = infiniteRepeatable(
                    animation = tween(state.totalTime * 1000, easing = LinearEasing),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "color"
            )
            // Determine the color based on the phase
            val phaseColor = when (state.phase) {
                TimerPhase.WORK -> Color.Red
                TimerPhase.REST -> Color.Green
                TimerPhase.PREP -> Color.Yellow
                else -> Color.Gray
            }
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center // Center all content
            ) {
                // 1. CIRCULAR PROGRESS INDICATOR (The biggest element)
                CircularProgressIndicator(
                    progress = progress,
                    modifier = Modifier.fillMaxSize(1f), // Fills most of the screen
                    indicatorColor = phaseColor,
                    strokeWidth = 10.dp // Make it chunky and visible
                )
                CircularProgressIndicator(
                    progress = progress,
                    modifier = Modifier.fillMaxSize(0.9f), // Fills most of the screen
                    indicatorColor = phaseColor,
                    strokeWidth = 10.dp // Make it chunky and visible
                )
                CircularProgressIndicator(
                    progress = progress,
                    modifier = Modifier.fillMaxSize(0.8f), // Fills most of the screen
                    indicatorColor = phaseColor,
                    strokeWidth = 10.dp // Make it chunky and visible
                )

                // 2. INNER CONTENT (Timer and Phase)
                Column (
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center
                ) {
                    // Current Time Remaining
                    Text(
                        text = state.currentTime.toString(),
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Spacer(Modifier.height(4.dp))

                    // Current Phase and Set/Round Count
                    Text(
                        text = state.phase.name,
                        fontSize = 20.sp,
                        color = phaseColor
                    )

                    Text(
                        text = "R: ${state.round}/${state.totalRounds} | S: ${state.set}/${state.totalSets}",
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(greetingName: String) {
    Text(
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Center,
        color = MaterialTheme.colors.primary,
        text = stringResource(R.string.hello_world, greetingName)
    )
}

@Preview(device = WearDevices.SMALL_ROUND, showSystemUi = true)
@Composable
fun DefaultPreview() {
    WearApp("Preview Android")
}