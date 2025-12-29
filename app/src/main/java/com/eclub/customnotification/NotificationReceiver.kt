package com.eclub.customnotification
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.eclub.customnotification.charging.ChargingState

class NotificationReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            CustomNotificationHelper.ACTION_STOP_CHARGING -> {
                // Cancel notification
                CustomNotificationHelper(context).cancelNotification()

                // Update charging state
                ChargingState.stopCharging()
            }
        }
    }
}