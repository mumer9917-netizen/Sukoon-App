package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_wellness")
data class DailyWellnessEntity(
  @PrimaryKey val dateKey: String, // yyyy-MM-dd
  val waterGlasses: Int = 0,
  val targetWaterGlasses: Int = 8,
  val nashtaDone: Boolean = false,
  val lunchDone: Boolean = false,
  val dinnerDone: Boolean = false,
  val sleepMinutes: Int = 420,
  val stretchMinutes: Int = 0,
  val moodKey: String = "CALM",
  val calmSessionsCompleted: Int = 0,
  val updatedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "mood_checkins")
data class MoodCheckInEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val dateKey: String,
  val moodKey: String,
  val note: String = "",
  val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "medication_reminders")
data class MedicationReminderEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val title: String,
  val note: String,
  val timeLabel: String,
  val lastTakenDateKey: String = "",
  val snoozedNote: String = "",
)

@Entity(tableName = "small_steps")
data class SmallStepEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val titleEn: String,
  val titleUr: String,
  val dateKey: String,
  val isCompleted: Boolean = false,
)

@Entity(tableName = "journal_entries")
data class JournalEntryEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val title: String = "",
  val body: String,
  val moodTag: String = "CALM",
  val isPersonalWin: Boolean = false,
  val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "favorite_quotes")
data class FavoriteQuoteEntity(
  @PrimaryKey val quoteId: String,
  val savedAt: Long = System.currentTimeMillis(),
)
