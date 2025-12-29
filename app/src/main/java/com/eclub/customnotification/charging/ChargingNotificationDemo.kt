package com.eclub.customnotification.charging

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.eclub.customnotification.CustomNotificationHelper
import kotlinx.coroutines.delay

@Composable
fun ChargingNotificationDemo(
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val notificationHelper = remember { CustomNotificationHelper(context) }

    var powerCharged by remember { mutableStateOf(0.784f) }
    var duration by remember { mutableStateOf(0L) }
    var progress by remember { mutableStateOf(50) }
    val isCharging by ChargingState.isCharging.collectAsState()

    // Request notification permission for Android 13+
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            ChargingState.startCharging()
        }
    }

    // Simulate charging
    LaunchedEffect(isCharging) {
        if (isCharging) {
            while (isCharging) {
                delay(1000)
                duration++
                powerCharged += 0.001f
                progress = ((duration % 100)).toInt()

                val hours = duration / 3600
                val minutes = (duration % 3600) / 60
                val seconds = duration % 60
                val durationText = String.format("%02d:%02d:%02d", hours, minutes, seconds)
                val powerText = String.format("%.3f kWh", powerCharged)

                notificationHelper.showChargingNotification(
                    powerCharged = powerText,
                    duration = durationText,
                    progress = progress
                )
            }
        } else {
            // Reset when stopped
            notificationHelper.cancelNotification()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = {
                if (!isCharging) {
                    // Starting charging
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                    } else {
                        ChargingState.startCharging()
                    }
                } else {
                    // Stopping charging
                    ChargingState.stopCharging()
                }
            }
        ) {
            Text(if (isCharging) "Stop Charging" else "Start Charging")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Power: ${String.format("%.3f kWh", powerCharged)}")
        Text("Duration: ${duration}s")
        Text("Progress: $progress%")
    }
}