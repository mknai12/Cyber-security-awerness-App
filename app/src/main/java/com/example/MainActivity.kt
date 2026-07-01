package com.example

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.data.UserSettings
import com.example.ui.CyberApp
import com.example.ui.theme.MyApplicationTheme
import com.example.workers.NotificationWorker
import java.util.concurrent.TimeUnit

class MainActivity : ComponentActivity() {

  private val requestPermissionLauncher = registerForActivityResult(
    ActivityResultContracts.RequestPermission()
  ) { isGranted: Boolean ->
    if (isGranted) {
      scheduleNotificationWorker()
    }
  }

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    UserSettings.initialize(applicationContext)
    enableEdgeToEdge()
    
    askNotificationPermission()
    
    setContent {
      MyApplicationTheme {
        CyberApp()
      }
    }
  }

  private fun askNotificationPermission() {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
      if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) ==
          PackageManager.PERMISSION_GRANTED
      ) {
        scheduleNotificationWorker()
      } else {
        requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
      }
    } else {
      scheduleNotificationWorker()
    }
  }

  private fun scheduleNotificationWorker() {
    val workRequest = PeriodicWorkRequestBuilder<NotificationWorker>(24, TimeUnit.HOURS)
      .setInitialDelay(1, TimeUnit.MINUTES) // Start 1 min after app launch for testing purposes
      .build()
      
    WorkManager.getInstance(applicationContext).enqueueUniquePeriodicWork(
      "DailySecurityTip",
      ExistingPeriodicWorkPolicy.KEEP,
      workRequest
    )
  }
}
