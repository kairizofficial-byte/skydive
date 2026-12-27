package com.skydive.vault.core.service

import android.app.Notification
import android.app.Service
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Build
import android.view.Gravity
import android.view.WindowManager
import android.widget.RemoteViews
import androidx.core.app.NotificationCompat
import com.skydive.vault.R

class DynamicIslandService : Service() {

    private var notificationId = 1001
    private var overlayView: WindowManager.LayoutParams? = null
    private var windowManager: WindowManager? = null

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(Context.WINDOW_SERVICE) as WindowManager
        val channelId = "skydive.dynamic_island"
        val channelName = "SkyDive Dynamic Island"

        // Create notification channel for Android O+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val importance = NotificationManager.IMPORTANCE_LOW
            val channel = NotificationChannel(
                channelId,
                channelName,
                importance
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }

        val remoteViews = RemoteViews(packageName, R.layout.dynamic_island_layout)
        remoteViews.setTextViewText(R.id.island_title, "SkyDive")
        remoteViews.setTextViewText(R.id.island_subtitle, "Active")

        val notification = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setColor(Color.parseColor("#FF6B35"))
            .setCustomContentView(remoteViews)
            .setOnlyAlertOnce(true)
            .build()

        startForeground(notificationId, notification)
    }

    override fun onStartCommand(intent: Intent, flags: Int, startId: Int): Int {
        // Handle overlay visibility toggles here
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        // Remove overlay view when service stops
        overlayView?.let { windowManager?.removeView(it) }
        overlayView = null
    }

    override fun onBind(intent: Intent): android.os.IBinder? {
        return null
    }
}