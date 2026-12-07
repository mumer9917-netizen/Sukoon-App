package com.example.data.repository

import com.example.data.local.DailyWellnessEntity
import com.example.data.local.FavoriteQuoteEntity
import com.example.data.local.JournalEntryEntity
import com.example.data.local.MedicationReminderEntity
import com.example.data.local.MoodCheckInEntity
import com.example.data.local.SmallStepEntity
import com.example.data.local.SukoonDao
import com.example.data.local.SukoonDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

class SukoonRepository(
  private val database: SukoonDatabase,
  private val dao: SukoonDao = database.sukoonDao(),
) {

  val recentWellness: Flow<List<DailyWellnessEntity>> = dao.observeRecentWellness()
  val recentMoods: Flow<List<MoodCheckInEntity>> = dao.observeRecentMoods()
  val medications: Flow<List<MedicationReminderEntity>> = dao.observeMedications()
  val journalEntries: Flow<List<JournalEntryEntity>> = dao.observeJournalEntries()
  val favoriteQuotes: Flow<List<FavoriteQuoteEntity>> = dao.observeFavoriteQuotes()

  fun observeTodayWellness(dateKey: String = SukoonDatabase.todayDateKey()): Flow<DailyWellnessEntity?> =
    dao.observeWellnessByDate(dateKey)

  fun observeTodaySmallSteps(dateKey: String = SukoonDatabase.todayDateKey()): Flow<List<SmallStepEntity>> =
    dao.observeSmallStepsByDate(dateKey)

  suspend fun ensureTodayExists() {
    val today = SukoonDatabase.todayDateKey()
    val existing = dao.getAllWellnessSnapshot().firstOrNull { it.dateKey == today }
    if (existing == null) {
      dao.upsertWellness(DailyWellnessEntity(dateKey = today))
    }
  }

  suspend fun updateWater(delta: Int) {
    val today = SukoonDatabase.todayDateKey()
    val current =
      dao.getAllWellnessSnapshot().firstOrNull { it.dateKey == today }
        ?: DailyWellnessEntity(dateKey = today)
    val next = (current.waterGlasses + delta).coerceIn(0, 16)
    dao.upsertWellness(current.copy(waterGlasses = next, updatedAt = System.currentTimeMillis()))
  }

  suspend fun toggleMeal(meal: String) {
    val today = SukoonDatabase.todayDateKey()
    val current =
      dao.getAllWellnessSnapshot().firstOrNull { it.dateKey == today }
        ?: DailyWellnessEntity(dateKey = today)
    val updated =
      when (meal) {
        "NASHTA" -> current.copy(nashtaDone = !current.nashtaDone)
        "LUNCH" -> current.copy(lunchDone = !current.lunchDone)
        "DINNER" -> current.copy(dinnerDone = !current.dinnerDone)
        else -> current
      }
    dao.upsertWellness(updated.copy(updatedAt = System.currentTimeMillis()))
  }

  suspend fun adjustSleepMinutes(delta: Int) {
    val today = SukoonDatabase.todayDateKey()
    val current =
      dao.getAllWellnessSnapshot().firstOrNull { it.dateKey == today }
        ?: DailyWellnessEntity(dateKey = today)
    val next = (current.sleepMinutes + delta).coerceIn(60, 840)
    dao.upsertWellness(current.copy(sleepMinutes = next, updatedAt = System.currentTimeMillis()))
  }

  suspend fun addStretchMinutes(minutes: Int) {
    val today = SukoonDatabase.todayDateKey()
    val current =
      dao.getAllWellnessSnapshot().firstOrNull { it.dateKey == today }
        ?: DailyWellnessEntity(dateKey = today)
    dao.upsertWellness(
      current.copy(
        stretchMinutes = (current.stretchMinutes + minutes).coerceAtMost(180),
        updatedAt = System.currentTimeMillis(),
      )
    )
  }

  suspend fun recordCalmSessionCompleted() {
    val today = SukoonDatabase.todayDateKey()
    val current =
      dao.getAllWellnessSnapshot().firstOrNull { it.dateKey == today }
        ?: DailyWellnessEntity(dateKey = today)
    dao.upsertWellness(
      current.copy(
        calmSessionsCompleted = current.calmSessionsCompleted + 1,
        updatedAt = System.currentTimeMillis(),
      )
    )
  }

  suspend fun logMood(moodKey: String, note: String = "") {
    val today = SukoonDatabase.todayDateKey()
    val current =
      dao.getAllWellnessSnapshot().firstOrNull { it.dateKey == today }
        ?: DailyWellnessEntity(dateKey = today)
    dao.upsertWellness(current.copy(moodKey = moodKey, updatedAt = System.currentTimeMillis()))
    dao.insertMoodCheckIn(MoodCheckInEntity(dateKey = today, moodKey = moodKey, note = note))
  }

  suspend fun toggleSmallStep(step: SmallStepEntity) {
    dao.updateSmallStep(step.copy(isCompleted = !step.isCompleted))
  }

  suspend fun markMedicationTaken(item: MedicationReminderEntity) {
    val today = SukoonDatabase.todayDateKey()
    val nextDate = if (item.lastTakenDateKey == today) "" else today
    dao.updateMedication(item.copy(lastTakenDateKey = nextDate, snoozedNote = ""))
  }

  suspend fun snoozeMedication(item: MedicationReminderEntity, label: String) {
    dao.updateMedication(item.copy(snoozedNote = label))
  }

  suspend fun addMedication(title: String, note: String, timeLabel: String) {
    if (title.isBlank()) return
    dao.insertMedication(
      MedicationReminderEntity(
        title = title.trim(),
        note = note.trim(),
        timeLabel = timeLabel.trim().ifBlank { "09:00 AM" },
      )
    )
  }

  suspend fun updateMedication(item: MedicationReminderEntity) {
    dao.updateMedication(item)
  }

  suspend fun deleteMedication(id: Long) {
    dao.deleteMedicationById(id)
  }

  suspend fun addJournalEntry(title: String, body: String, moodTag: String, isPersonalWin: Boolean) {
    if (body.isBlank()) return
    dao.insertJournalEntry(
      JournalEntryEntity(
        title = title.trim(),
        body = body.trim(),
        moodTag = moodTag,
        isPersonalWin = isPersonalWin,
      )
    )
  }

  suspend fun updateJournalEntry(entry: JournalEntryEntity) {
    dao.updateJournalEntry(entry)
  }

  suspend fun deleteJournalEntry(id: Long) {
    dao.deleteJournalEntryById(id)
  }

  suspend fun toggleFavoriteQuote(quoteId: String, currentlySaved: Boolean) {
    if (currentlySaved) {
      dao.deleteFavoriteQuote(quoteId)
    } else {
      dao.insertFavoriteQuote(FavoriteQuoteEntity(quoteId = quoteId))
    }
  }

  suspend fun clearAllDatabaseData() {
    withContext(Dispatchers.IO) {
      database.clearAllTables()
    }
  }

  suspend fun exportBackupJson(): String {
    val root = JSONObject()
    root.put("app", "Sukoon")
    root.put("version", 2)
    root.put("exportedAt", System.currentTimeMillis())

    val wellnessArr = JSONArray()
    dao.getAllWellnessSnapshot().forEach { w ->
      wellnessArr.put(
        JSONObject().apply {
          put("dateKey", w.dateKey)
          put("waterGlasses", w.waterGlasses)
          put("targetWaterGlasses", w.targetWaterGlasses)
          put("nashtaDone", w.nashtaDone)
          put("lunchDone", w.lunchDone)
          put("dinnerDone", w.dinnerDone)
          put("sleepMinutes", w.sleepMinutes)
          put("stretchMinutes", w.stretchMinutes)
          put("moodKey", w.moodKey)
          put("calmSessionsCompleted", w.calmSessionsCompleted)
          put("updatedAt", w.updatedAt)
        }
      )
    }
    root.put("dailyWellness", wellnessArr)

    val moodsArr = JSONArray()
    dao.getAllMoodsSnapshot().forEach { m ->
      moodsArr.put(
        JSONObject().apply {
          put("dateKey", m.dateKey)
          put("moodKey", m.moodKey)
          put("note", m.note)
          put("createdAt", m.createdAt)
        }
      )
    }
    root.put("moodCheckIns", moodsArr)

    val medsArr = JSONArray()
    dao.getAllMedicationsSnapshot().forEach { med ->
      medsArr.put(
        JSONObject().apply {
          put("title", med.title)
          put("note", med.note)
          put("timeLabel", med.timeLabel)
          put("lastTakenDateKey", med.lastTakenDateKey)
        }
      )
    }
    root.put("medications", medsArr)

    val journalArr = JSONArray()
    dao.getAllJournalEntriesSnapshot().forEach { j ->
      journalArr.put(
        JSONObject().apply {
          put("title", j.title)
          put("body", j.body)
          put("moodTag", j.moodTag)
          put("isPersonalWin", j.isPersonalWin)
          put("createdAt", j.createdAt)
        }
      )
    }
    root.put("journalEntries", journalArr)

    val favArr = JSONArray()
    dao.getAllFavoriteQuotesSnapshot().forEach { f ->
      favArr.put(JSONObject().apply { put("quoteId", f.quoteId); put("savedAt", f.savedAt) })
    }
    root.put("favoriteQuotes", favArr)

    return root.toString(2)
  }

  suspend fun restoreBackupJson(json: String): Result<Int> {
    return runCatching {
      val root = JSONObject(json)
      require(root.optString("app") == "Sukoon") { "Invalid Sukoon backup file" }
      var count = 0

      root.optJSONArray("dailyWellness")?.let { arr ->
        for (i in 0 until arr.length()) {
          val o = arr.getJSONObject(i)
          dao.upsertWellness(
            DailyWellnessEntity(
              dateKey = o.getString("dateKey"),
              waterGlasses = o.optInt("waterGlasses", 0),
              targetWaterGlasses = o.optInt("targetWaterGlasses", 8),
              nashtaDone = o.optBoolean("nashtaDone", false),
              lunchDone = o.optBoolean("lunchDone", false),
              dinnerDone = o.optBoolean("dinnerDone", false),
              sleepMinutes = o.optInt("sleepMinutes", 420),
              stretchMinutes = o.optInt("stretchMinutes", 0),
              moodKey = o.optString("moodKey", "CALM"),
              calmSessionsCompleted = o.optInt("calmSessionsCompleted", 0),
              updatedAt = o.optLong("updatedAt", System.currentTimeMillis()),
            )
          )
          count++
        }
      }

      root.optJSONArray("journalEntries")?.let { arr ->
        for (i in 0 until arr.length()) {
          val o = arr.getJSONObject(i)
          dao.insertJournalEntry(
            JournalEntryEntity(
              title = o.optString("title", ""),
              body = o.getString("body"),
              moodTag = o.optString("moodTag", "CALM"),
              isPersonalWin = o.optBoolean("isPersonalWin", false),
              createdAt = o.optLong("createdAt", System.currentTimeMillis()),
            )
          )
          count++
        }
      }

      root.optJSONArray("medications")?.let { arr ->
        for (i in 0 until arr.length()) {
          val o = arr.getJSONObject(i)
          val title = o.optString("title", o.optString("titleEn", ""))
          if (title.isNotBlank()) {
            dao.insertMedication(
              MedicationReminderEntity(
                title = title,
                note = o.optString("note", o.optString("instructionEn", "")),
                timeLabel = o.optString("timeLabel", "09:00 AM"),
                lastTakenDateKey = o.optString("lastTakenDateKey", ""),
              )
            )
            count++
          }
        }
      }

      root.optJSONArray("favoriteQuotes")?.let { arr ->
        for (i in 0 until arr.length()) {
          val o = arr.getJSONObject(i)
          dao.insertFavoriteQuote(
            FavoriteQuoteEntity(
              quoteId = o.getString("quoteId"),
              savedAt = o.optLong("savedAt", System.currentTimeMillis()),
            )
          )
          count++
        }
      }

      count
    }
  }
}
