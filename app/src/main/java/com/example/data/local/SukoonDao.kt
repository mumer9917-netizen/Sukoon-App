package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SukoonDao {

  @Query("SELECT * FROM daily_wellness WHERE dateKey = :dateKey LIMIT 1")
  fun observeWellnessByDate(dateKey: String): Flow<DailyWellnessEntity?>

  @Query("SELECT * FROM daily_wellness ORDER BY dateKey DESC LIMIT 7")
  fun observeRecentWellness(): Flow<List<DailyWellnessEntity>>

  @Query("SELECT * FROM daily_wellness ORDER BY dateKey DESC")
  suspend fun getAllWellnessSnapshot(): List<DailyWellnessEntity>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertWellness(entity: DailyWellnessEntity)

  @Query("SELECT * FROM mood_checkins ORDER BY createdAt DESC LIMIT 30")
  fun observeRecentMoods(): Flow<List<MoodCheckInEntity>>

  @Query("SELECT * FROM mood_checkins ORDER BY createdAt DESC")
  suspend fun getAllMoodsSnapshot(): List<MoodCheckInEntity>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertMoodCheckIn(entity: MoodCheckInEntity)

  @Query("SELECT * FROM medication_reminders ORDER BY id ASC")
  fun observeMedications(): Flow<List<MedicationReminderEntity>>

  @Query("SELECT * FROM medication_reminders ORDER BY id ASC")
  suspend fun getAllMedicationsSnapshot(): List<MedicationReminderEntity>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertMedication(entity: MedicationReminderEntity)

  @Update
  suspend fun updateMedication(entity: MedicationReminderEntity)

  @Query("DELETE FROM medication_reminders WHERE id = :id")
  suspend fun deleteMedicationById(id: Long)

  @Query("SELECT * FROM small_steps WHERE dateKey = :dateKey ORDER BY id ASC")
  fun observeSmallStepsByDate(dateKey: String): Flow<List<SmallStepEntity>>

  @Query("SELECT * FROM small_steps ORDER BY id ASC")
  suspend fun getAllSmallStepsSnapshot(): List<SmallStepEntity>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertSmallStep(entity: SmallStepEntity)

  @Update
  suspend fun updateSmallStep(entity: SmallStepEntity)

  @Query("SELECT * FROM journal_entries ORDER BY createdAt DESC")
  fun observeJournalEntries(): Flow<List<JournalEntryEntity>>

  @Query("SELECT * FROM journal_entries ORDER BY createdAt DESC")
  suspend fun getAllJournalEntriesSnapshot(): List<JournalEntryEntity>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertJournalEntry(entity: JournalEntryEntity)

  @Query("DELETE FROM journal_entries WHERE id = :id")
  suspend fun deleteJournalEntryById(id: Long)

  @Query("SELECT * FROM favorite_quotes ORDER BY savedAt DESC")
  fun observeFavoriteQuotes(): Flow<List<FavoriteQuoteEntity>>

  @Query("SELECT * FROM favorite_quotes ORDER BY savedAt DESC")
  suspend fun getAllFavoriteQuotesSnapshot(): List<FavoriteQuoteEntity>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertFavoriteQuote(entity: FavoriteQuoteEntity)

  @Query("DELETE FROM favorite_quotes WHERE quoteId = :quoteId")
  suspend fun deleteFavoriteQuote(quoteId: String)

  @Query("SELECT * FROM caregiver_profile WHERE id = 1 LIMIT 1")
  fun observeCaregiverProfile(): Flow<CaregiverProfileEntity?>

  @Query("SELECT * FROM caregiver_profile WHERE id = 1 LIMIT 1")
  suspend fun getCaregiverProfileSnapshot(): CaregiverProfileEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertCaregiverProfile(entity: CaregiverProfileEntity)
}
