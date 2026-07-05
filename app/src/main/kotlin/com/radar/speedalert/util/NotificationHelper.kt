package com.radar.speedalert.util

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

/**
 * Helper class for managing notifications
 * Used by TrackingService and other components in Sprint 2
 */
object NotificationHelper {

    const val TRACKING_CHANNEL_ID = "tracking_channel"
    const val TRACKING_CHANNEL_NAME = "Speed Tracking"
    const val TRACKING_NOTIFICATION_ID = 1001

    /**
     * Create notification channels for Android 8.0+
     * Should be called once during app initialization
     */
    fun createNotificationChannels(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val notificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

            // Tracking channel for foreground service
            val trackingChannel = NotificationChannel(
                TRACKING_CHANNEL_ID,
                TRACKING_CHANNEL_NAME,
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Notifications for speed tracking service"
                enableVibration(false)
                enableLights(false)
            }

            notificationManager.createNotificationChannel(trackingChannel)
        }
    }

    /**
     * Example notification builder for tracking service
     * To be used in Sprint 2 when implementing TrackingService
     */
    fun getTrackingNotificationBuilder(context: Context) =
        androidx.core.app.NotificationCompat.Builder(context, TRACKING_CHANNEL_ID)
            .setContentTitle("Radar Speed Tracking")
            .setContentText("Tracking your speed...")
            .setSmallIcon(android.R.drawable.ic_dialog_map)
            .setOngoing(true)
            .setPriority(androidx.core.app.NotificationCompat.PRIORITY_LOW)
}
