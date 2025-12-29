package com.eclub.customnotification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.widget.RemoteViews
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import kotlin.jvm.java

class CustomNotificationHelper(private val context: Context) {

    companion object {
        const val CHANNEL_ID = "charging_channel"
        const val NOTIFICATION_ID = 1001
        const val ACTION_STOP_CHARGING = "ACTION_STOP_CHARGING"
    }

    init {
        createNotificationChannel()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Charging Notifications"
            val descriptionText = "Notifications for EV charging status"
            val importance = NotificationManager.IMPORTANCE_LOW
            val channel = NotificationChannel(CHANNEL_ID, name, importance).apply {
                description = descriptionText
                setShowBadge(false)
            }

            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    fun showChargingNotification(
        powerCharged: String,
        duration: String,
        progress: Int,
        timeAgo: String = "Now"
    ) {
        // Create custom layout
        val notificationLayout = RemoteViews(
            context.packageName,
            R.layout.notification_charging
        ).apply {
            setTextViewText(R.id.power_charged, powerCharged)
            setTextViewText(R.id.duration, duration)
            setProgressBar(R.id.charging_progress, 100, progress, false)
        }

        // Create intent for when notification is tapped
        val contentIntent = Intent(context, MainActivity::class.java)
        val contentPendingIntent = PendingIntent.getActivity(
            context,
            0,
            contentIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // Create intent for stop button
        val stopIntent = Intent(context, NotificationReceiver::class.java).apply {
            action = ACTION_STOP_CHARGING
        }
        val stopPendingIntent = PendingIntent.getBroadcast(
            context,
            0,
            stopIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // Build notification
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_lock_idle_charging) // Use system charging icon
            .setStyle(NotificationCompat.DecoratedCustomViewStyle())
            .setCustomContentView(notificationLayout)
            .setContentIntent(contentPendingIntent)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setOngoing(true)
            .setSilent(true)
            .addAction(
                android.R.drawable.ic_media_pause, // Use system pause icon or add your own
                "Stop Charging",
                stopPendingIntent
            )
            .build()

        NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
    }

    fun cancelNotification() {
        NotificationManagerCompat.from(context).cancel(NOTIFICATION_ID)
    }
}