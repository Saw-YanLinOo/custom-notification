package com.eclub.customnotification
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class NotificationReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            NotificationHelper.ACTION_BUTTON_CLICK -> {
                // Handle button click
                Toast.makeText(context, "Button clicked!", Toast.LENGTH_SHORT).show()

                // Cancel notification
                NotificationHelper(context).cancelNotification()

                // You can also send a broadcast to your activity/service
                // to stop ongoing operations
            }
        }
    }
}