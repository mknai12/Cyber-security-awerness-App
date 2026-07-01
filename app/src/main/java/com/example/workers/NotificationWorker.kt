package com.example.workers

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.MainActivity
import com.example.R

class NotificationWorker(
    private val context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        val tips = listOf(
            "Be cautious with emails asking for immediate action. Scammers create a false sense of urgency.",
            "Use a password manager to generate and store strong, unique passwords for each account.",
            "Enable Two-Factor Authentication (2FA) wherever possible.",
            "Never share OTPs (One-Time Passwords) with anyone, not even customer support.",
            "Keep your software and operating systems updated to protect against known vulnerabilities.",
            "Avoid public Wi-Fi for banking or sensitive transactions. Use a trusted VPN.",
            "Regularly back up your important data to an external hard drive or cloud service.",
            "Verify the identity of callers requesting remote access to your computer.",
            "Watch out for too-good-to-be-true investment offers on social media."
        )

        val selectedTip = tips.random()

        createNotificationChannel()

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        
        val pendingIntent: PendingIntent = PendingIntent.getActivity(
            context, 0, intent, PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle("Daily Cyber Security Tip")
            .setContentText(selectedTip)
            .setStyle(NotificationCompat.BigTextStyle().bigText(selectedTip))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)

        with(NotificationManagerCompat.from(context)) {
            try {
                notify(NOTIFICATION_ID, builder.build())
            } catch (e: SecurityException) {
                // Handle missing POST_NOTIFICATIONS permission
            }
        }

        return Result.success()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Daily Tips"
            val descriptionText = "Daily cybersecurity tips and alerts"
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel = NotificationChannel(CHANNEL_ID, name, importance).apply {
                description = descriptionText
            }
            val notificationManager: NotificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    companion object {
        const val CHANNEL_ID = "cyber_tips_channel"
        const val NOTIFICATION_ID = 1001
    }
}
