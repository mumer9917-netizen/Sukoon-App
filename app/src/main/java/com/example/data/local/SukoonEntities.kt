package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_wellness")
data class DailyWellnessEntity(
  @PrimaryKey val dateKey: String, // yyyy-MM-dd
  val waterGlasses: Int = 5,
  val targetWaterGlasses: Int = 8,
  val nashtaDone: Boolean = true,
  val lunchDone: Boolean = false,
  val dinnerDone: Boolean = false,
  val sleepMinutes: Int = 440, // 7h 20m
  val stretchMinutes: Int = 0,
  val moodKey: String = "CALM", // CALM, TIRED, DETERMINED, OVERWHELMED
  val calmSessionsCompleted: Int = 1,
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
  val titleEn: String,
  val titleUr: String,
  val instructionEn: String,
  val instructionUr: String,
  val timeLabel: String, // e.g., "01:00 PM"
  val isAppointment: Boolean = false,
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

@Entity(tableName = "caregiver_profile")
data class CaregiverProfileEntity(
  @PrimaryKey val id: Int = 1,
  val userNameEn: String = "Tariq",
  val userNameUr: String = "طارق",
  val allergiesEn: String = "Penicillin",
  val allergiesUr: String = "پینسلین",
  val specialNotesEn: String = "Prefers calm voice reminders and seated stretching.",
  val specialNotesUr: String = "پرسکون آواز میں یاد دہانی اور بیٹھ کر ہلکی ورزش پسند کرتے ہیں۔",
  val emergencyName: String = "Bilal Ahmed",
  val emergencyRelationEn: String = "Brother",
  val emergencyRelationUr: String = "بھائی",
  val emergencyPhone: String = "+92 300 4128910",
)
