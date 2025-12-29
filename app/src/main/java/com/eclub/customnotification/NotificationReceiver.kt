package com.eclub.customnotification
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class NotificationReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            CustomNotificationHelper.ACTION_STOP_CHARGING -> {
                // Handle stop charging action
                Toast.makeText(context, "Stopping charging...", Toast.LENGTH_SHORT).show()

                // Cancel notification
                CustomNotificationHelper(context).cancelNotification()

                // Send broadcast to stop charging service/operation
                val stopBroadcast = Intent("STOP_CHARGING_SERVICE")
                context.sendBroadcast(stopBroadcast)
            }
        }
    }
}