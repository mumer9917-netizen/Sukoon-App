package com.example.util

import android.Manifest
import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.R
import java.util.Calendar
import java.util.TimeZone

class ReminderReceiver : BroadcastReceiver() {
  override fun onReceive(context: Context, intent: Intent) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
      val granted =
        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) ==
          PackageManager.PERMISSION_GRANTED
      if (!granted) return
    }

    ReminderScheduler.ensureChannel(context)
    val id = intent.getIntExtra(EXTRA_ID, 101)
    val title = intent.getStringExtra(EXTRA_TITLE) ?: "Sukoon"
    val body = intent.getStringExtra(EXTRA_BODY) ?: "Take a calm breath, hydrate, and care for yourself."

    val launchIntent =
      Intent(context, MainActivity::class.java).apply {
        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
      }
    val contentIntent =
      PendingIntent.getActivity(
        context,
        id,
        launchIntent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
      )

    val notification =
      NotificationCompat.Builder(context, CHANNEL_ID)
        .setSmallIcon(R.mipmap.ic_launcher)
        .setContentTitle(title)
        .setContentText(body)
        .setStyle(NotificationCompat.BigTextStyle().bigText(body))
        .setPriority(NotificationCompat.PRIORITY_DEFAULT)
        .setContentIntent(contentIntent)
        .setAutoCancel(true)
        .build()

    NotificationManagerCompat.from(context).notify(id, notification)
  }

  companion object {
    const val CHANNEL_ID = "sukoon_daily_reminders"
    const val EXTRA_ID = "extra_id"
    const val EXTRA_TITLE = "extra_title"
    const val EXTRA_BODY = "extra_body"
  }
}

object ReminderScheduler {

  private data class DailySlot(
    val id: Int,
    val hour: Int,
    val minute: Int,
    val titleEn: String,
    val bodyEn: String,
    val titleUr: String,
    val bodyUr: String,
  )

  private val dailySlots =
    listOf(
      DailySlot(
        id = 101,
        hour = 8,
        minute = 0,
        titleEn = "Sukoon Morning Care",
        bodyEn = "Assalam-o-Alaikum! Enjoy a healthy breakfast, drink clean water, and read today's inspiration.",
        titleUr = "سکون صبح کی یاد دہانی",
        bodyUr = "السلام علیکم! متوازن ناشتہ کریں، صاف پانی پئیں اور آج کی قرآنی و ایمانی بات پڑھیں۔",
      ),
      DailySlot(
        id = 102,
        hour = 13,
        minute = 30,
        titleEn = "Sukoon Afternoon Hydration",
        bodyEn = "Time for a glass of water, a wholesome lunch, and gentle stretching in Sukoon.",
        titleUr = "سکون دوپہر کی یاد دہانی",
        bodyUr = "پانی کا گلاس پئیں، دوپہر کا کھانا کھائیں اور اپنی سہولت کے مطابق ہلکی ورزش کریں۔",
      ),
      DailySlot(
        id = 103,
        hour = 19,
        minute = 30,
        titleEn = "Sukoon Evening Calm",
        bodyEn = "Wind down gently: log your dinner, try 2 minutes of calm breathing, and write in your Personal Diary.",
        titleUr = "سکون شام کی یاد دہانی",
        bodyUr = "رات کا کھانا درج کریں، 2 منٹ پرسکون سانس لیں اور ذاتی ڈائری میں دن کا خلاصہ لکھیں۔",
      ),
    )

  fun ensureChannel(context: Context) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
      val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
      val channel =
        NotificationChannel(
            ReminderReceiver.CHANNEL_ID,
            "Sukoon Daily Wellness Reminders",
            NotificationManager.IMPORTANCE_DEFAULT,
          )
          .apply {
            description = "Morning, afternoon, and evening gentle offline wellness reminders"
          }
      manager.createNotificationChannel(channel)
    }
  }

  fun hasNotificationPermission(context: Context): Boolean {
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
      ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) ==
        PackageManager.PERMISSION_GRANTED
    } else {
      true
    }
  }

  fun scheduleThreeDailyReminders(context: Context, isUrdu: Boolean) {
    ensureChannel(context)
    val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
    val tz = TimeZone.getDefault()

    dailySlots.forEach { slot ->
      val cal =
        Calendar.getInstance(tz).apply {
          set(Calendar.HOUR_OF_DAY, slot.hour)
          set(Calendar.MINUTE, slot.minute)
          set(Calendar.SECOND, 0)
          set(Calendar.MILLISECOND, 0)
          if (timeInMillis <= System.currentTimeMillis()) {
            add(Calendar.DAY_OF_YEAR, 1)
          }
        }

      val intent =
        Intent(context, ReminderReceiver::class.java).apply {
          putExtra(ReminderReceiver.EXTRA_ID, slot.id)
          putExtra(ReminderReceiver.EXTRA_TITLE, if (isUrdu) slot.titleUr else slot.titleEn)
          putExtra(ReminderReceiver.EXTRA_BODY, if (isUrdu) slot.bodyUr else slot.bodyEn)
        }
      val pending =
        PendingIntent.getBroadcast(
          context,
          slot.id,
          intent,
          PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )

      alarmManager.setInexactRepeating(
        AlarmManager.RTC_WAKEUP,
        cal.timeInMillis,
        AlarmManager.INTERVAL_DAY,
        pending,
      )
    }
  }

  fun cancelAllReminders(context: Context) {
    val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
    dailySlots.forEach { slot ->
      val intent = Intent(context, ReminderReceiver::class.java)
      val pending =
        PendingIntent.getBroadcast(
          context,
          slot.id,
          intent,
          PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
      alarmManager.cancel(pending)
    }
  }

  fun showTestNotification(context: Context, isUrdu: Boolean) {
    if (!hasNotificationPermission(context)) return
    ensureChannel(context)
    val intent =
      Intent(context, ReminderReceiver::class.java).apply {
        putExtra(ReminderReceiver.EXTRA_ID, 199)
        putExtra(
          ReminderReceiver.EXTRA_TITLE,
          if (isUrdu) "سکون یاد دہانیاں فعال ہیں" else "Sukoon Reminders Active",
        )
        putExtra(
          ReminderReceiver.EXTRA_BODY,
          if (isUrdu)
            "صبح، دوپہر اور شام کی تین روزانہ آف لائن یاد دہانیاں کامیابی سے ترتیب دے دی گئی ہیں۔"
          else "Morning, afternoon, and evening offline wellness reminders are scheduled.",
        )
      }
    ReminderReceiver().onReceive(context, intent)
  }
}
