package com.example.data.repository

import com.example.data.local.CaregiverProfileEntity
import com.example.data.local.DailyWellnessEntity
import com.example.data.local.FavoriteQuoteEntity
import com.example.data.local.JournalEntryEntity
import com.example.data.local.MedicationReminderEntity
import com.example.data.local.MoodCheckInEntity
import com.example.data.local.SmallStepEntity
import com.example.data.local.SukoonDao
import com.example.data.local.SukoonDatabase
import kotlinx.coroutines.flow.Flow
import org.json.JSONArray
import org.json.JSONObject

class SukoonRepository(private val dao: SukoonDao) {

  val recentWellness: Flow<List<DailyWellnessEntity>> = dao.observeRecentWellness()
  val recentMoods: Flow<List<MoodCheckInEntity>> = dao.observeRecentMoods()
  val medications: Flow<List<MedicationReminderEntity>> = dao.observeMedications()
  val journalEntries: Flow<List<JournalEntryEntity>> = dao.observeJournalEntries()
  val favoriteQuotes: Flow<List<FavoriteQuoteEntity>> = dao.observeFavoriteQuotes()
  val caregiverProfile: Flow<CaregiverProfileEntity?> = dao.observeCaregiverProfile()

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
    val todaySteps = dao.getAllSmallStepsSnapshot().filter { it.dateKey == today }
    if (todaySteps.isEmpty()) {
      dao.insertSmallStep(
        SmallStepEntity(
          titleEn = "Drink 1 glass of water slowly",
          titleUr = "آرام سے ایک گلاس پانی پئیں",
          dateKey = today,
        )
      )
      dao.insertSmallStep(
        SmallStepEntity(
          titleEn = "5 minutes of calm breathing",
          titleUr = "5 منٹ پرسکون سانس کی مشق",
          dateKey = today,
        )
      )
      dao.insertSmallStep(
        SmallStepEntity(
          titleEn = "Write one positive note or win",
          titleUr = "آج کی ایک مثبت بات یا کامیابی لکھیں",
          dateKey = today,
        )
      )
    }
  }

  suspend fun updateWater(delta: Int) {
    val today = SukoonDatabase.todayDateKey()
    val current = dao.getAllWellnessSnapshot().firstOrNull { it.dateKey == today } ?: DailyWellnessEntity(dateKey = today)
    val next = (current.waterGlasses + delta).coerceIn(0, 16)
    dao.upsertWellness(current.copy(waterGlasses = next, updatedAt = System.currentTimeMillis()))
  }

  suspend fun toggleMeal(meal: String) {
    val today = SukoonDatabase.todayDateKey()
    val current = dao.getAllWellnessSnapshot().firstOrNull { it.dateKey == today } ?: DailyWellnessEntity(dateKey = today)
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
    val current = dao.getAllWellnessSnapshot().firstOrNull { it.dateKey == today } ?: DailyWellnessEntity(dateKey = today)
    val next = (current.sleepMinutes + delta).coerceIn(60, 840)
    dao.upsertWellness(current.copy(sleepMinutes = next, updatedAt = System.currentTimeMillis()))
  }

  suspend fun addStretchMinutes(minutes: Int) {
    val today = SukoonDatabase.todayDateKey()
    val current = dao.getAllWellnessSnapshot().firstOrNull { it.dateKey == today } ?: DailyWellnessEntity(dateKey = today)
    dao.upsertWellness(
      current.copy(
        stretchMinutes = (current.stretchMinutes + minutes).coerceAtMost(180),
        updatedAt = System.currentTimeMillis(),
      )
    )
  }

  suspend fun recordCalmSessionCompleted() {
    val today = SukoonDatabase.todayDateKey()
    val current = dao.getAllWellnessSnapshot().firstOrNull { it.dateKey == today } ?: DailyWellnessEntity(dateKey = today)
    dao.upsertWellness(
      current.copy(
        calmSessionsCompleted = current.calmSessionsCompleted + 1,
        updatedAt = System.currentTimeMillis(),
      )
    )
  }

  suspend fun logMood(moodKey: String, note: String = "") {
    val today = SukoonDatabase.todayDateKey()
    val current = dao.getAllWellnessSnapshot().firstOrNull { it.dateKey == today } ?: DailyWellnessEntity(dateKey = today)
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

  suspend fun addMedication(
    titleEn: String,
    titleUr: String,
    instructionEn: String,
    timeLabel: String,
    isAppointment: Boolean,
  ) {
    dao.insertMedication(
      MedicationReminderEntity(
        titleEn = titleEn.trim(),
        titleUr = titleUr.ifBlank { titleEn }.trim(),
        instructionEn = instructionEn.trim(),
        instructionUr = instructionEn.trim(),
        timeLabel = timeLabel.trim(),
        isAppointment = isAppointment,
      )
    )
  }

  suspend fun deleteMedication(id: Long) {
    dao.deleteMedicationById(id)
  }

  suspend fun addJournalEntry(body: String, moodTag: String, isPersonalWin: Boolean) {
    if (body.isBlank()) return
    dao.insertJournalEntry(
      JournalEntryEntity(
        body = body.trim(),
        moodTag = moodTag,
        isPersonalWin = isPersonalWin,
      )
    )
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

  suspend fun saveCaregiverProfile(profile: CaregiverProfileEntity) {
    dao.upsertCaregiverProfile(profile)
  }

  suspend fun exportBackupJson(): String {
    val root = JSONObject()
    root.put("app", "Sukoon")
    root.put("version", 1)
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
          put("titleEn", med.titleEn)
          put("titleUr", med.titleUr)
          put("instructionEn", med.instructionEn)
          put("instructionUr", med.instructionUr)
          put("timeLabel", med.timeLabel)
          put("isAppointment", med.isAppointment)
          put("lastTakenDateKey", med.lastTakenDateKey)
        }
      )
    }
    root.put("medications", medsArr)

    val journalArr = JSONArray()
    dao.getAllJournalEntriesSnapshot().forEach { j ->
      journalArr.put(
        JSONObject().apply {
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

    dao.getCaregiverProfileSnapshot()?.let { c ->
      root.put(
        "caregiverProfile",
        JSONObject().apply {
          put("userNameEn", c.userNameEn)
          put("userNameUr", c.userNameUr)
          put("allergiesEn", c.allergiesEn)
          put("allergiesUr", c.allergiesUr)
          put("specialNotesEn", c.specialNotesEn)
          put("specialNotesUr", c.specialNotesUr)
          put("emergencyName", c.emergencyName)
          put("emergencyRelationEn", c.emergencyRelationEn)
          put("emergencyRelationUr", c.emergencyRelationUr)
          put("emergencyPhone", c.emergencyPhone)
        },
      )
    }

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
          dao.insertMedication(
            MedicationReminderEntity(
              titleEn = o.getString("titleEn"),
              titleUr = o.optString("titleUr", o.getString("titleEn")),
              instructionEn = o.optString("instructionEn", ""),
              instructionUr = o.optString("instructionUr", ""),
              timeLabel = o.optString("timeLabel", "09:00 AM"),
              isAppointment = o.optBoolean("isAppointment", false),
              lastTakenDateKey = o.optString("lastTakenDateKey", ""),
            )
          )
          count++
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

      root.optJSONObject("caregiverProfile")?.let { c ->
        dao.upsertCaregiverProfile(
          CaregiverProfileEntity(
            id = 1,
            userNameEn = c.optString("userNameEn", "Tariq"),
            userNameUr = c.optString("userNameUr", "طارق"),
            allergiesEn = c.optString("allergiesEn", "None"),
            allergiesUr = c.optString("allergiesUr", "کوئی نہیں"),
            specialNotesEn = c.optString("specialNotesEn", ""),
            specialNotesUr = c.optString("specialNotesUr", ""),
            emergencyName = c.optString("emergencyName", ""),
            emergencyRelationEn = c.optString("emergencyRelationEn", "Family"),
            emergencyRelationUr = c.optString("emergencyRelationUr", "خاندان"),
            emergencyPhone = c.optString("emergencyPhone", ""),
          )
        )
        count++
      }

      count
    }
  }
}
