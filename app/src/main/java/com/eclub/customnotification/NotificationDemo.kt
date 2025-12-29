package com.eclub.customnotification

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
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun NotificationDemo(
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val notificationHelper = remember { CustomNotificationHelper(context) }
    var progress by remember { mutableStateOf(0) }

    // Request notification permission for Android 13+
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            // Permission granted
        }
    }

    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = {
            notificationHelper.showChargingNotification(
                "Downloading",
                "File download in progress",
                progress,
                "Now"
            )
        }) {
            Text("Show Progress Notification")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            notificationHelper.showChargingNotification(
                "Downloading",
                "File download in progress",
                progress,
                "10s ago"
            )
        }) {
            Text("Show Indeterminate Progress")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Slider(
            value = progress.toFloat(),
            onValueChange = {
                progress = it.toInt()
                notificationHelper.showChargingNotification(
                    "Downloading",
                    "$progress% complete",
                    progress
                )
            },
            valueRange = 0f..100f
        )

        Text("Progress: $progress%")

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            notificationHelper.cancelNotification()
        }) {
            Text("Cancel Notification")
        }
    }
}