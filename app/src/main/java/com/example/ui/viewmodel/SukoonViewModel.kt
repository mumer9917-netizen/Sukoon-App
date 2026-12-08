package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.content.GroundingPrompt
import com.example.data.content.IslamicContentCatalog
import com.example.data.content.IslamicDailyEntry
import com.example.data.content.MotivationQuote
import com.example.data.content.OfflineMotivationCatalog
import com.example.data.content.QuotePeriod
import com.example.data.content.TailoredExercise
import com.example.data.local.AccentOption
import com.example.data.local.AccessibilityCategory
import com.example.data.local.DailyWellnessEntity
import com.example.data.local.EnglishFontOption
import com.example.data.local.FontSizeOption
import com.example.data.local.JournalEntryEntity
import com.example.data.local.MedicationReminderEntity
import com.example.data.local.MoodCheckInEntity
import com.example.data.local.PreferencesManager
import com.example.data.local.SukoonDatabase
import com.example.data.local.SukoonPreferences
import com.example.data.local.SurfaceMode
import com.example.data.repository.SukoonRepository
import com.example.ui.theme.SukoonDestination
import com.example.util.PinSecurityHelper
import com.example.util.ReminderScheduler
import com.example.util.TtsAndFeedbackManager
import java.util.Calendar
import java.util.TimeZone
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class BreathingPhase {
  READY,
  INHALE,
  HOLD,
  EXHALE,
}

data class BreathingState(
  val isRunning: Boolean = false,
  val phase: BreathingPhase = BreathingPhase.READY,
  val phaseSecondsLeft: Int = 4,
  val totalSecondsRemaining: Int = 120,
)

data class ExerciseTimerState(
  val activeExerciseId: String? = null,
  val secondsRemaining: Int = 0,
  val totalSeconds: Int = 0,
  val completedExerciseIds: Set<String> = emptySet(),
)

data class SukoonUiState(
  val isPreferencesLoaded: Boolean = false,
  val currentDestination: SukoonDestination = SukoonDestination.HOME,
  val isSearchOpen: Boolean = false,
  val searchQuery: String = "",
  val prefs: SukoonPreferences = SukoonPreferences(),
  val todayWellness: DailyWellnessEntity = DailyWellnessEntity(dateKey = SukoonDatabase.todayDateKey()),
  val recentWellness: List<DailyWellnessEntity> = emptyList(),
  val recentMoods: List<MoodCheckInEntity> = emptyList(),
  val medications: List<MedicationReminderEntity> = emptyList(),
  val journalEntries: List<JournalEntryEntity> = emptyList(),
  val favoriteQuoteIds: Set<String> = emptySet(),
  val isDaytime: Boolean = detectIsDaytime(),
  val islamicDayOffset: Int = detectDayOfYear() - 1,
  val quoteIndex: Int = 0,
  val isSpeaking: Boolean = false,
  val breathing: BreathingState = BreathingState(),
  val exerciseTimer: ExerciseTimerState = ExerciseTimerState(),
  val activeBoostPrompt: GroundingPrompt? = null,
  val journalUnlockedInSession: Boolean = false,
  val statusBannerMessage: String? = null,
) {
  val autoPeriod: QuotePeriod
    get() = if (isDaytime) QuotePeriod.MORNING else QuotePeriod.EVENING

  val currentQuotesForPeriod: List<MotivationQuote>
    get() = OfflineMotivationCatalog.quotes.filter { it.period == autoPeriod }

  val activeQuote: MotivationQuote
    get() {
      val list = currentQuotesForPeriod
      return if (list.isEmpty()) OfflineMotivationCatalog.quotes.first()
      else list[quoteIndex.mod(list.size)]
    }

  val activeIslamicEntry: IslamicDailyEntry
    get() = IslamicContentCatalog.entryForDay(islamicDayOffset)

  val personalWins: List<JournalEntryEntity>
    get() = journalEntries.filter { it.isPersonalWin }
}

private fun detectIsDaytime(): Boolean {
  val hour = Calendar.getInstance(TimeZone.getDefault()).get(Calendar.HOUR_OF_DAY)
  return hour in 5..17
}

private fun detectDayOfYear(): Int {
  return Calendar.getInstance(TimeZone.getDefault()).get(Calendar.DAY_OF_YEAR)
}

private data class LocalTransientState(
  val currentDestination: SukoonDestination = SukoonDestination.HOME,
  val isSearchOpen: Boolean = false,
  val searchQuery: String = "",
  val islamicDayOffset: Int = detectDayOfYear() - 1,
  val quoteIndex: Int = 0,
  val breathing: BreathingState = BreathingState(),
  val exerciseTimer: ExerciseTimerState = ExerciseTimerState(),
  val activeBoostPrompt: GroundingPrompt? = null,
  val journalUnlockedInSession: Boolean = false,
  val statusBannerMessage: String? = null,
)

class SukoonViewModel(application: Application) : AndroidViewModel(application) {

  private val db = SukoonDatabase.getInstance(application)
  private val repository = SukoonRepository(db)
  private val prefsManager = PreferencesManager(application)
  private val feedback = TtsAndFeedbackManager(application)

  private val transient = MutableStateFlow(LocalTransientState())
  private var breathingJob: Job? = null
  private var exerciseJob: Job? = null

  private val dbBundleFlow =
    combine(
      repository.observeTodayWellness(),
      repository.recentWellness,
      repository.recentMoods,
      repository.medications,
    ) { today, recent, moods, meds ->
      DbPartOne(today, recent, moods, meds)
    }

  private val dbBundleTwoFlow =
    combine(
      repository.journalEntries,
      repository.favoriteQuotes,
    ) { journal, favs ->
      DbPartTwo(journal, favs.map { it.quoteId }.toSet())
    }

  val uiState: StateFlow<SukoonUiState> =
    combine(
      prefsManager.preferencesFlow,
      dbBundleFlow,
      dbBundleTwoFlow,
      transient,
      feedback.isSpeaking,
    ) { prefs, part1, part2, ui, speaking ->
      SukoonUiState(
        isPreferencesLoaded = true,
        currentDestination = ui.currentDestination,
        isSearchOpen = ui.isSearchOpen,
        searchQuery = ui.searchQuery,
        prefs = prefs,
        todayWellness = part1.today ?: DailyWellnessEntity(dateKey = SukoonDatabase.todayDateKey()),
        recentWellness = part1.recent,
        recentMoods = part1.moods,
        medications = part1.meds,
        journalEntries = part2.journal,
        favoriteQuoteIds = part2.favIds,
        isDaytime = detectIsDaytime(),
        islamicDayOffset = ui.islamicDayOffset,
        quoteIndex = ui.quoteIndex,
        isSpeaking = speaking,
        breathing = ui.breathing,
        exerciseTimer = ui.exerciseTimer,
        activeBoostPrompt = ui.activeBoostPrompt,
        journalUnlockedInSession = ui.journalUnlockedInSession || !prefs.pinEnabled,
        statusBannerMessage = ui.statusBannerMessage,
      )
    }.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5000),
      initialValue = SukoonUiState(),
    )

  init {
    viewModelScope.launch { repository.ensureTodayExists() }
  }

  // Onboarding & Profile
  fun acceptPrivacyPolicy() {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 30L)
    viewModelScope.launch { prefsManager.setPrivacyAccepted(true) }
  }

  fun saveUserProfile(
    name: String,
    dob: String,
    healthNote: String,
    category: AccessibilityCategory,
  ) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 35L)
    viewModelScope.launch {
      prefsManager.saveUserProfile(name, dob, healthNote, category)
    }
  }

  // Navigation & Search
  fun navigateTo(destination: SukoonDestination) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 25L)
    transient.value =
      transient.value.copy(
        currentDestination = destination,
        isSearchOpen = false,
        searchQuery = "",
      )
  }

  fun navigateBack() {
    val backTarget =
      when (transient.value.currentDestination) {
        SukoonDestination.ABOUT_APP, SukoonDestination.PRIVACY_SECURITY -> SukoonDestination.SETTINGS
        else -> SukoonDestination.HOME
      }
    transient.value = transient.value.copy(currentDestination = backTarget)
  }

  fun toggleSearch() {
    val open = !transient.value.isSearchOpen
    transient.value =
      transient.value.copy(
        isSearchOpen = open,
        searchQuery = if (!open) "" else transient.value.searchQuery,
      )
  }

  fun updateSearchQuery(query: String) {
    transient.value = transient.value.copy(searchQuery = query)
  }

  // Settings & Accessibility
  fun toggleDarkLightMode() {
    val current = uiState.value.prefs.surfaceMode
    val next =
      if (current == SurfaceMode.TACTILE_LIGHT) SurfaceMode.AMOLED_GLASS
      else SurfaceMode.TACTILE_LIGHT
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 25L)
    viewModelScope.launch { prefsManager.setSurfaceMode(next) }
  }

  fun toggleLanguage() {
    val next = !uiState.value.prefs.isUrdu
    feedback.stopSpeaking()
    viewModelScope.launch {
      prefsManager.setUrdu(next)
      if (uiState.value.prefs.notificationsEnabled) {
        ReminderScheduler.scheduleThreeDailyReminders(getApplication(), isUrdu = next)
      }
    }
  }

  fun selectAccent(accent: AccentOption) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 25L)
    viewModelScope.launch { prefsManager.setAccent(accent) }
  }

  fun selectSurfaceMode(mode: SurfaceMode) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 25L)
    viewModelScope.launch { prefsManager.setSurfaceMode(mode) }
  }

  fun selectFontSize(option: FontSizeOption) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 20L)
    viewModelScope.launch { prefsManager.setFontSize(option) }
  }

  fun selectEnglishFont(option: EnglishFontOption) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 20L)
    viewModelScope.launch { prefsManager.setEnglishFont(option) }
  }

  fun toggleLargeText() {
    val next = !uiState.value.prefs.largeText
    viewModelScope.launch { prefsManager.setLargeText(next) }
  }

  fun toggleAudioFeedback() {
    val next = !uiState.value.prefs.audioFeedback
    viewModelScope.launch { prefsManager.setAudioFeedback(next) }
  }

  fun toggleHapticFeedback() {
    val next = !uiState.value.prefs.hapticFeedback
    viewModelScope.launch { prefsManager.setHapticFeedback(next) }
  }

  fun toggleSimplifiedLayout() {
    val next = !uiState.value.prefs.simplifiedLayout
    viewModelScope.launch { prefsManager.setSimplifiedLayout(next) }
  }

  // Notifications
  fun setNotificationsEnabled(enabled: Boolean) {
    val app = getApplication<Application>()
    val isUrdu = uiState.value.prefs.isUrdu
    if (enabled) {
      ReminderScheduler.scheduleThreeDailyReminders(app, isUrdu = isUrdu)
    } else {
      ReminderScheduler.cancelAllReminders(app)
    }
    viewModelScope.launch { prefsManager.setNotificationsEnabled(enabled) }
  }

  fun sendSampleNotification() {
    val app = getApplication<Application>()
    ReminderScheduler.showTestNotification(app, isUrdu = uiState.value.prefs.isUrdu)
  }

  // Daily Islamic Inspiration & Motivation
  fun nextQuote() {
    feedback.stopSpeaking()
    transient.value = transient.value.copy(quoteIndex = transient.value.quoteIndex + 1)
  }

  fun nextIslamicDay() {
    transient.value = transient.value.copy(islamicDayOffset = transient.value.islamicDayOffset + 1)
  }

  fun prevIslamicDay() {
    transient.value = transient.value.copy(islamicDayOffset = transient.value.islamicDayOffset - 1)
  }

  fun selectIslamicDayIndex(dayIndex: Int) {
    transient.value = transient.value.copy(islamicDayOffset = dayIndex)
  }

  fun toggleSpeakActiveQuote() {
    val state = uiState.value
    if (state.isSpeaking) {
      feedback.stopSpeaking()
    } else {
      val q = state.activeQuote
      val text = if (state.prefs.isUrdu) q.textUr else q.textEn
      feedback.speak(text, state.prefs.isUrdu, state.prefs.ttsSpeed)
    }
  }

  fun speakText(text: String) {
    val state = uiState.value
    if (state.isSpeaking) {
      feedback.stopSpeaking()
    } else {
      feedback.speak(text, state.prefs.isUrdu, state.prefs.ttsSpeed)
    }
  }

  fun setTtsSpeed(speed: Float) {
    viewModelScope.launch { prefsManager.setTtsSpeed(speed) }
  }

  fun toggleFavoriteQuote() {
    val state = uiState.value
    val id = state.activeQuote.id
    val saved = id in state.favoriteQuoteIds
    feedback.vibrateGentle(state.prefs.hapticFeedback, 30L)
    viewModelScope.launch { repository.toggleFavoriteQuote(id, saved) }
  }

  fun triggerInstantBoost() {
    val state = uiState.value
    feedback.vibrateGentle(state.prefs.hapticFeedback, 45L)
    val prompts = OfflineMotivationCatalog.groundingPrompts
    val currentId = state.activeBoostPrompt?.id
    val nextPrompt = prompts.firstOrNull { it.id != currentId } ?: prompts.first()
    transient.value = transient.value.copy(activeBoostPrompt = nextPrompt)
  }

  fun dismissInstantBoost() {
    transient.value = transient.value.copy(activeBoostPrompt = null)
  }

  // Motivation Course
  fun toggleLessonCompleted(lessonId: String) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 35L)
    viewModelScope.launch { prefsManager.toggleLessonCompleted(lessonId) }
  }

  // Breathing Timer
  fun toggleBreathingTimer() {
    if (transient.value.breathing.isRunning) {
      stopBreathingTimer()
    } else {
      startBreathingTimer()
    }
  }

  private fun startBreathingTimer() {
    breathingJob?.cancel()
    val prefs = uiState.value.prefs
    val allowAudio =
      prefs.audioFeedback && prefs.accessibilityCategory != AccessibilityCategory.DEAF_HARD_OF_HEARING
    feedback.vibrateGentle(prefs.hapticFeedback, 50L)
    feedback.playCalmChime(allowAudio, highTone = true)

    breathingJob =
      viewModelScope.launch {
        var total = 120
        var phase = BreathingPhase.INHALE
        var phaseLeft = 4

        while (total > 0) {
          transient.value =
            transient.value.copy(
              breathing =
                BreathingState(
                  isRunning = true,
                  phase = phase,
                  phaseSecondsLeft = phaseLeft,
                  totalSecondsRemaining = total,
                )
            )
          delay(1000L)
          total--
          phaseLeft--
          if (phaseLeft <= 0 && total > 0) {
            when (phase) {
              BreathingPhase.INHALE -> {
                phase = BreathingPhase.HOLD
                phaseLeft = 4
              }
              BreathingPhase.HOLD -> {
                phase = BreathingPhase.EXHALE
                phaseLeft = 6
              }
              BreathingPhase.EXHALE, BreathingPhase.READY -> {
                phase = BreathingPhase.INHALE
                phaseLeft = 4
              }
            }
            val currentPrefs = uiState.value.prefs
            val chimeOk =
              currentPrefs.audioFeedback &&
                currentPrefs.accessibilityCategory != AccessibilityCategory.DEAF_HARD_OF_HEARING
            feedback.vibrateGentle(currentPrefs.hapticFeedback, 45L)
            feedback.playCalmChime(chimeOk, highTone = phase == BreathingPhase.INHALE)
          }
        }

        repository.recordCalmSessionCompleted()
        val endPrefs = uiState.value.prefs
        feedback.vibrateGentle(endPrefs.hapticFeedback, 90L)
        feedback.playCalmChime(
          endPrefs.audioFeedback &&
            endPrefs.accessibilityCategory != AccessibilityCategory.DEAF_HARD_OF_HEARING,
          highTone = true,
        )
        transient.value = transient.value.copy(breathing = BreathingState())
      }
  }

  fun stopBreathingTimer() {
    breathingJob?.cancel()
    breathingJob = null
    transient.value = transient.value.copy(breathing = BreathingState())
  }

  // Tailored Exercise Timer
  fun toggleExerciseTimer(exercise: TailoredExercise) {
    val current = transient.value.exerciseTimer
    if (current.activeExerciseId == exercise.id) {
      stopExerciseTimer()
      return
    }
    exerciseJob?.cancel()
    val prefs = uiState.value.prefs
    feedback.vibrateGentle(prefs.hapticFeedback, 45L)
    if (prefs.accessibilityCategory == AccessibilityCategory.BLIND_LOW_VISION) {
      val spoken =
        if (prefs.isUrdu) "${exercise.titleUr}۔ ${exercise.stepsUr.joinToString("۔ ")}"
        else "${exercise.titleEn}. ${exercise.stepsEn.joinToString(". ")}"
      feedback.speak(spoken, prefs.isUrdu, prefs.ttsSpeed)
    }
    exerciseJob =
      viewModelScope.launch {
        var rem = exercise.durationSec
        while (rem > 0) {
          transient.value =
            transient.value.copy(
              exerciseTimer =
                transient.value.exerciseTimer.copy(
                  activeExerciseId = exercise.id,
                  secondsRemaining = rem,
                  totalSeconds = exercise.durationSec,
                )
            )
          delay(1000L)
          rem--
        }
        val currentPrefs = uiState.value.prefs
        feedback.vibrateGentle(currentPrefs.hapticFeedback, 90L)
        feedback.playCalmChime(
          currentPrefs.audioFeedback &&
            currentPrefs.accessibilityCategory != AccessibilityCategory.DEAF_HARD_OF_HEARING,
          highTone = true,
        )
        val completed = transient.value.exerciseTimer.completedExerciseIds + exercise.id
        transient.value =
          transient.value.copy(
            exerciseTimer = ExerciseTimerState(completedExerciseIds = completed)
          )
      }
  }

  fun stopExerciseTimer() {
    exerciseJob?.cancel()
    exerciseJob = null
    transient.value =
      transient.value.copy(
        exerciseTimer =
          transient.value.exerciseTimer.copy(
            activeExerciseId = null,
            secondsRemaining = 0,
            totalSeconds = 0,
          )
      )
  }

  // Wellness & Habits
  fun updateWater(delta: Int) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 30L)
    viewModelScope.launch { repository.updateWater(delta) }
  }

  fun toggleMeal(meal: String) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 25L)
    viewModelScope.launch { repository.toggleMeal(meal) }
  }

  fun adjustSleep(deltaMinutes: Int) {
    viewModelScope.launch { repository.adjustSleepMinutes(deltaMinutes) }
  }

  fun addStretchMinutes(minutes: Int) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 35L)
    viewModelScope.launch { repository.addStretchMinutes(minutes) }
  }

  fun logMood(moodKey: String) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 30L)
    viewModelScope.launch { repository.logMood(moodKey) }
  }

  // User-Entered Medications Only
  fun markMedicationTaken(item: MedicationReminderEntity) {
    val prefs = uiState.value.prefs
    feedback.vibrateGentle(prefs.hapticFeedback, 45L)
    val chimeOk =
      prefs.audioFeedback && prefs.accessibilityCategory != AccessibilityCategory.DEAF_HARD_OF_HEARING
    feedback.playCalmChime(chimeOk, highTone = true)
    viewModelScope.launch { repository.markMedicationTaken(item) }
  }

  fun addMedication(title: String, note: String, timeLabel: String) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 30L)
    viewModelScope.launch { repository.addMedication(title, note, timeLabel) }
  }

  fun updateMedication(item: MedicationReminderEntity) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 30L)
    viewModelScope.launch { repository.updateMedication(item) }
  }

  fun deleteMedication(id: Long) {
    viewModelScope.launch { repository.deleteMedication(id) }
  }

  fun playMedicationAlert(item: MedicationReminderEntity) {
    val state = uiState.value
    feedback.vibrateGentle(state.prefs.hapticFeedback, 70L)
    val chimeOk =
      state.prefs.audioFeedback &&
        state.prefs.accessibilityCategory != AccessibilityCategory.DEAF_HARD_OF_HEARING
    feedback.playCalmChime(chimeOk, highTone = true)
    if (state.prefs.accessibilityCategory != AccessibilityCategory.DEAF_HARD_OF_HEARING) {
      val text = if (item.note.isNotBlank()) "${item.title}. ${item.note}" else item.title
      feedback.speak(text, state.prefs.isUrdu, state.prefs.ttsSpeed)
    }
  }

  // Personal Diary CRUD + PIN
  fun addJournalEntry(title: String, body: String, moodTag: String, isPersonalWin: Boolean) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 30L)
    viewModelScope.launch { repository.addJournalEntry(title, body, moodTag, isPersonalWin) }
  }

  fun updateJournalEntry(entry: JournalEntryEntity) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 30L)
    viewModelScope.launch { repository.updateJournalEntry(entry) }
  }

  fun deleteJournalEntry(id: Long) {
    viewModelScope.launch { repository.deleteJournalEntry(id) }
  }

  fun enableOrChangePin(pin: String) {
    val hash = PinSecurityHelper.hashPin(pin)
    viewModelScope.launch {
      prefsManager.setPinConfig(enabled = true, pinHash = hash)
      transient.value = transient.value.copy(journalUnlockedInSession = true)
    }
  }

  fun disablePin() {
    viewModelScope.launch {
      prefsManager.setPinConfig(enabled = false, pinHash = "")
      transient.value = transient.value.copy(journalUnlockedInSession = true)
    }
  }

  fun verifyPinAndUnlock(pin: String): Boolean {
    val ok = PinSecurityHelper.verifyPin(pin, uiState.value.prefs.pinHash)
    if (ok) {
      feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 40L)
      transient.value = transient.value.copy(journalUnlockedInSession = true)
    } else {
      feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 110L)
    }
    return ok
  }

  fun lockJournalNow() {
    if (uiState.value.prefs.pinEnabled) {
      transient.value = transient.value.copy(journalUnlockedInSession = false)
    }
  }

  // Backup / Restore / Full Reset
  suspend fun buildBackupJson(): String = repository.exportBackupJson()

  fun restoreFromBackupJson(json: String) {
    viewModelScope.launch {
      val result = repository.restoreBackupJson(json)
      val isUrdu = uiState.value.prefs.isUrdu
      val msg =
        result.fold(
          onSuccess = { count ->
            if (isUrdu) "بیک اپ کامیابی سے بحال ہو گیا ($count ریکارڈز)"
            else "Backup restored locally ($count records)"
          },
          onFailure = {
            if (isUrdu) "بیک اپ فائل درست نہیں ہے"
            else "Could not restore: invalid backup file"
          },
        )
      transient.value = transient.value.copy(statusBannerMessage = msg)
    }
  }

  fun resetAllLocalData() {
    stopBreathingTimer()
    stopExerciseTimer()
    feedback.stopSpeaking()
    ReminderScheduler.cancelAllReminders(getApplication())
    viewModelScope.launch {
      repository.clearAllDatabaseData()
      prefsManager.resetAllPreferences()
      transient.value = LocalTransientState()
    }
  }

  fun setStatusBanner(msg: String?) {
    transient.value = transient.value.copy(statusBannerMessage = msg)
  }

  override fun onCleared() {
    super.onCleared()
    breathingJob?.cancel()
    exerciseJob?.cancel()
    feedback.shutdown()
  }
}

private data class DbPartOne(
  val today: DailyWellnessEntity?,
  val recent: List<DailyWellnessEntity>,
  val moods: List<MoodCheckInEntity>,
  val meds: List<MedicationReminderEntity>,
)

private data class DbPartTwo(
  val journal: List<JournalEntryEntity>,
  val favIds: Set<String>,
)
