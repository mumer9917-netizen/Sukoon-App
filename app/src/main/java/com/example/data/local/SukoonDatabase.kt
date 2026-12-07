package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Database(
  entities = [
    DailyWellnessEntity::class,
    MoodCheckInEntity::class,
    MedicationReminderEntity::class,
    SmallStepEntity::class,
    JournalEntryEntity::class,
    FavoriteQuoteEntity::class,
  ],
  version = 2,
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
              .fallbackToDestructiveMigration(dropAllTables = true)
              .build()
          INSTANCE = instance
          instance
        }
    }
  }
}
