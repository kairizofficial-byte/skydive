package com.skydive.vault.core.service

import android.app.ForegroundService
import android.app.Notification
import android.content.Context
import android.graphics.BitmapFactory
import android.graphics.Color
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.RemoteViews
import androidx.core.app.NotificationCompat
import com.skydive.vault.R

@ForegroundService(
    name = "com.skydive.vault.core.service.DynamicIslandService",
    description = "Dynamic Island capsule overlay service"
)
class DynamicIslandService : android.app.Service() {

    private var notificationId = 1001
    private var overlayView: WindowManager.LayoutParams? = null
    private var windowManager: WindowManager? = null

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(Context.WINDOW_SERVICE) as WindowManager
        startForeground(
            notificationId,
            createNotification()
        )
    }

    override fun onStartCommand(intent: Intent, flags: Int, startId: Int): Int {
        // Handle overlay visibility toggles here
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        // Remove overlay view when service stops
        overlayView?.let { windowManager?.removeView(it) }
    }

    override fun onBind(intent: Intent): IBinder? {
        return null
    }

    private fun createNotification(): Notification {
        val channelId = "skydive.dynamic_island"
        val channelName = "SkyDive Dynamic Island"

        // Create notification channel for Android O+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val importance = android.app.NotificationManager.IMPORTANCE_LOW
            val channel = android.app.NotificationChannel(
                channelId,
                channelName,
                importance
            )
            getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
        }

        val remoteViews = RemoteViews applicationContext.layout R.layout.dynamic_island_layout
        remoteViews.setTextViewText(R.id.island_title, "SkyDive")
        remoteViews.setTextViewText(R.id.island_subtitle, "Active")
        remoteViews.setInt(R.id.island_background, "setBackgroundColor", Color.parseColor("#FF6B35"))

        return NotificationCompat.Builder(applicationContext, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setColor(Color.parseColor("#FF6B35"))
            .setCustomContentView(remoteViews)
            .setOnlyAlertOnce(true)
            .build()
    }

    /**
     * Show the Dynamic Island capsule at the top of the screen
     * @param context Application context
     * @param show true to show, false to hide
     */
    fun showIsland(context: Context, show: Boolean) {
        if (!show) {
            // Remove overlay when hiding
            overlayView?.let { windowManager?.removeView(it) }
            overlayView = null
            return
        }

        // Check if SYSTEM_ALERT_WINDOW permission is granted
        if (!canDrawOverlays(context)) {
            // Request permission - handled via system settings
            return
        }

        // Inflate the custom overlay layout
        val inflater = LayoutInflater.from(context)
        val overlayLayout = inflater.inflate(R.layout.dynamic_island_layout, null)

        val layoutParams = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                or WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL
                or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            android.graphics.PixelFormat.TRANSLUCENT
        )

        layoutParams.gravity = Gravity.TOP or Gravity.START
        layoutParams.x = 0
        layoutParams.y = 0

        windowManager?.addView(overlayView, layoutParams)
    }

    /**
     * Check if the app has SYSTEM_ALERT_WINDOW permission
     */
    private fun canDrawOverlays(context: Context): Boolean {
        return android.provider.Settings.canDrawOverlays(context)
    }

    @Override
    fun onTaskRemoved(rootIntent: Intent) {
        super.onTaskRemoved(rootIntent)
        // Clean up when task is removed
        overlayView?.let { windowManager?.removeView(it) }
        overlayView = null
        stopForeground(true)
        stopSelf()
    }
}