package com.radar.speedalert.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log
import androidx.core.app.NotificationCompat
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/**
 * Placeholder for Foreground Service implementation (Sprint 2)
 *
 * This service will handle continuous location tracking even when the app is backgrounded.
 * Features to add:
 * - Persistent notification for foreground service
 * - Location updates via LocationTracker
 * - Wakelock management
 * - Battery optimization
 *
 * Implementation steps for Sprint 2:
 * 1. Complete startForeground() with NotificationCompat.Builder
 * 2. Set up LocationTracker flow collection
 * 3. Add battery optimization and wakelock
 * 4. Create notification channel in NotificationHelper
 * 5. Update SettingsScreen to toggle background tracking
 */
@AndroidEntryPoint
class TrackingService : Service() {

    companion object {
        private const val TAG = "TrackingService"
        private const val NOTIFICATION_ID = 1001
        private const val CHANNEL_ID = "tracking_channel"
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d(TAG, "TrackingService started")

        // TODO: Implement startForeground() with notification
        // val notification = NotificationCompat.Builder(this, CHANNEL_ID)
        //     .setContentTitle("Radar Speed Tracking")
        //     .setContentText("Tracking your speed in background...")
        //     .setSmallIcon(R.drawable.ic_notification)
        //     .setOngoing(true)
        //     .build()
        //
        // startForeground(NOTIFICATION_ID, notification)

        // TODO: Start collecting location updates
        // val locationTracker: LocationTracker = ... (inject)
        // viewModelScope.launch {
        //     locationTracker.getLocationUpdates().collect { location ->
        //         // Update speed in ViewModel
        //     }
        // }

        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "TrackingService destroyed")
        // TODO: Clean up resources, stop location updates, release wakelock
    }
}
