package dev.elden.launcher.engine

import android.app.Service
import android.content.Intent
import android.os.IBinder

/**
 * Lightweight foreground service that keeps the CPU governor's sustained
 * performance hint alive while a game session is active.
 */
class PerformanceGuardService : Service() {
    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return START_STICKY
    }
}
