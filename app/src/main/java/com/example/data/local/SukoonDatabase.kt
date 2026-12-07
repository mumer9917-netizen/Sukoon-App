package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
  entities = [
    DailyWellnessEntity::class,
    MoodCheckInEntity::class,
    MedicationReminderEntity::class,
    SmallStepEntity::class,
    JournalEntryEntity::class,
    FavoriteQuoteEntity::class,
    CaregiverProfileEntity::class,
  ],
  version = 1,
  exportSchema = false,
)
abstract class SukoonDatabase : RoomDatabase() {
  abstract fun sukoonDao(): SukoonDao

  companion object {
    @Volatile private var INSTANCE: SukoonDatabase? = null

    fun todayDateKey(): String {
      return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
    }

    fun getInstance(context: Context): SukoonDatabase {
      return INSTANCE
        ?: synchronized(this) {
          val instance =
            Room.databaseBuilder(
                context.applicationContext,
                SukoonDatabase::class.java,
                "sukoon_offline.db",
              )
              .addCallback(
                object : Callback() {
                  override fun onCreate(db: SupportSQLiteDatabase) {
                    super.onCreate(db)
                    CoroutineScope(Dispatchers.IO).launch {
                      INSTANCE?.let { seedInitialData(it.sukoonDao()) }
                    }
                  }
                }
              )
              .build()
          INSTANCE = instance
          instance
        }
    }

    suspend fun seedInitialData(dao: SukoonDao) {
      val today = todayDateKey()
      val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
      val cal = Calendar.getInstance()

      // Seed 6 gentle past days + today for realistic offline weekly recap
      val pastMoods = listOf("CALM", "DETERMINED", "CALM", "TIRED", "CALM", "CALM")
      for (i in 1..6) {
        cal.time = Date()
        cal.add(Calendar.DAY_OF_YEAR, -i)
        val key = fmt.format(cal.time)
        dao.upsertWellness(
          DailyWellnessEntity(
            dateKey = key,
            waterGlasses = 7,
            targetWaterGlasses = 8,
            nashtaDone = true,
            lunchDone = true,
            dinnerDone = true,
            sleepMinutes = 435,
            stretchMinutes = 10,
            moodKey = pastMoods[i - 1],
            calmSessionsCompleted = if (i % 2 == 1) 1 else 2,
          )
        )
      }

      dao.upsertWellness(
        DailyWellnessEntity(
          dateKey = today,
          waterGlasses = 5,
          targetWaterGlasses = 8,
          nashtaDone = true,
          lunchDone = false,
          dinnerDone = false,
          sleepMinutes = 440,
          stretchMinutes = 0,
          moodKey = "CALM",
          calmSessionsCompleted = 1,
        )
      )

      dao.insertMoodCheckIn(
        MoodCheckInEntity(
          dateKey = today,
          moodKey = "CALM",
          note = "Peaceful morning after deep breathing.",
        )
      )

      dao.insertMedication(
        MedicationReminderEntity(
          titleEn = "Vitamin D3 & BP Check",
          titleUr = "وٹامن ڈی اور بلڈ پریشر چیک",
          instructionEn = "Take after lunch with a full glass of water",
          instructionUr = "دوپہر کے کھانے کے بعد ایک گلاس پانی کے ساتھ لیں",
          timeLabel = "01:00 PM",
          isAppointment = false,
        )
      )
      dao.insertMedication(
        MedicationReminderEntity(
          titleEn = "Amlodipine 5mg",
          titleUr = "ایملوڈیپائن 5 ملی گرام",
          instructionEn = "Morning dose after Nashta",
          instructionUr = "ناشتے کے بعد صبح کی خوراک",
          timeLabel = "09:00 AM",
          isAppointment = false,
          lastTakenDateKey = today,
        )
      )
      dao.insertMedication(
        MedicationReminderEntity(
          titleEn = "Physiotherapy Check-in",
          titleUr = "فزیو تھراپی چیک اپ",
          instructionEn = "Dr. Saima Clinic • Bring recent notes",
          instructionUr = "ڈاکٹر صائمہ کلینک • حالیہ نوٹس ساتھ رکھیں",
          timeLabel = "05:30 PM",
          isAppointment = true,
        )
      )

      dao.insertSmallStep(
        SmallStepEntity(
          titleEn = "Drink 1 glass of water slowly",
          titleUr = "آرام سے ایک گلاس پانی پئیں",
          dateKey = today,
          isCompleted = true,
        )
      )
      dao.insertSmallStep(
        SmallStepEntity(
          titleEn = "5 minutes of calm breathing",
          titleUr = "5 منٹ پرسکون سانس کی مشق",
          dateKey = today,
          isCompleted = false,
        )
      )
      dao.insertSmallStep(
        SmallStepEntity(
          titleEn = "Write one positive note or win",
          titleUr = "آج کی ایک مثبت بات یا کامیابی لکھیں",
          dateKey = today,
          isCompleted = false,
        )
      )

      dao.insertJournalEntry(
        JournalEntryEntity(
          body =
            "Slept well after evening breathing. Knee felt lighter during morning stretching in the courtyard.",
          moodTag = "CALM",
          isPersonalWin = true,
        )
      )
      dao.insertJournalEntry(
        JournalEntryEntity(
          body = "Finished morning Nashta on time and listened to the Sabr reflection.",
          moodTag = "DETERMINED",
          isPersonalWin = true,
        )
      )

      dao.upsertCaregiverProfile(CaregiverProfileEntity())
    }
  }
}
