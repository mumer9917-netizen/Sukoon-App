package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.content.GroundingPrompt
import com.example.data.content.MotivationQuote
import com.example.data.content.OfflineMotivationCatalog
import com.example.data.content.QuotePeriod
import com.example.data.local.AccentOption
import com.example.data.local.CaregiverProfileEntity
import com.example.data.local.DailyWellnessEntity
import com.example.data.local.JournalEntryEntity
import com.example.data.local.MedicationReminderEntity
import com.example.data.local.MoodCheckInEntity
import com.example.data.local.PreferencesManager
import com.example.data.local.SmallStepEntity
import com.example.data.local.SukoonDatabase
import com.example.data.local.SukoonPreferences
import com.example.data.local.SurfaceMode
import com.example.data.repository.SukoonRepository
import com.example.ui.theme.SukoonTab
import com.example.util.PinSecurityHelper
import com.example.util.TtsAndFeedbackManager
import java.util.Calendar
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

data class SukoonUiState(
  val currentTab: SukoonTab = SukoonTab.DASHBOARD,
  val showSettings: Boolean = false,
  val a11yDrawerOpen: Boolean = false,
  val prefs: SukoonPreferences = SukoonPreferences(),
  val todayWellness: DailyWellnessEntity = DailyWellnessEntity(dateKey = SukoonDatabase.todayDateKey()),
  val recentWellness: List<DailyWellnessEntity> = emptyList(),
  val recentMoods: List<MoodCheckInEntity> = emptyList(),
  val medications: List<MedicationReminderEntity> = emptyList(),
  val smallSteps: List<SmallStepEntity> = emptyList(),
  val journalEntries: List<JournalEntryEntity> = emptyList(),
  val favoriteQuoteIds: Set<String> = emptySet(),
  val caregiverProfile: CaregiverProfileEntity = CaregiverProfileEntity(),
  val selectedPeriod: QuotePeriod =
    if (Calendar.getInstance().get(Calendar.HOUR_OF_DAY) < 17) QuotePeriod.MORNING else QuotePeriod.EVENING,
  val quoteIndex: Int = 0,
  val isSpeaking: Boolean = false,
  val breathing: BreathingState = BreathingState(),
  val activeBoostPrompt: GroundingPrompt? = null,
  val journalUnlockedInSession: Boolean = false,
  val statusBannerMessage: String? = null,
) {
  val currentQuotesForPeriod: List<MotivationQuote>
    get() = OfflineMotivationCatalog.quotes.filter { it.period == selectedPeriod }

  val activeQuote: MotivationQuote
    get() {
      val list = currentQuotesForPeriod
      return if (list.isEmpty()) OfflineMotivationCatalog.quotes.first()
      else list[quoteIndex.mod(list.size)]
    }

  val personalWins: List<JournalEntryEntity>
    get() = journalEntries.filter { it.isPersonalWin }
}

private data class LocalTransientState(
  val currentTab: SukoonTab = SukoonTab.DASHBOARD,
  val showSettings: Boolean = false,
  val a11yDrawerOpen: Boolean = false,
  val selectedPeriod: QuotePeriod =
    if (Calendar.getInstance().get(Calendar.HOUR_OF_DAY) < 17) QuotePeriod.MORNING else QuotePeriod.EVENING,
  val quoteIndex: Int = 0,
  val breathing: BreathingState = BreathingState(),
  val activeBoostPrompt: GroundingPrompt? = null,
  val journalUnlockedInSession: Boolean = false,
  val statusBannerMessage: String? = null,
)

class SukoonViewModel(application: Application) : AndroidViewModel(application) {

  private val db = SukoonDatabase.getInstance(application)
  private val repository = SukoonRepository(db.sukoonDao())
  private val prefsManager = PreferencesManager(application)
  private val feedback = TtsAndFeedbackManager(application)

  private val transient = MutableStateFlow(LocalTransientState())
  private var breathingJob: Job? = null

  private val dbBundleFlow =
    combine(
      repository.observeTodayWellness(),
      repository.recentWellness,
      repository.recentMoods,
      repository.medications,
      repository.observeTodaySmallSteps(),
    ) { today, recent, moods, meds, steps ->
      DbPartOne(today, recent, moods, meds, steps)
    }

  private val dbBundleTwoFlow =
    combine(
      repository.journalEntries,
      repository.favoriteQuotes,
      repository.caregiverProfile,
    ) { journal, favs, caregiver ->
      DbPartTwo(journal, favs.map { it.quoteId }.toSet(), caregiver ?: CaregiverProfileEntity())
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
        currentTab = ui.currentTab,
        showSettings = ui.showSettings,
        a11yDrawerOpen = ui.a11yDrawerOpen,
        prefs = prefs,
        todayWellness = part1.today ?: DailyWellnessEntity(dateKey = SukoonDatabase.todayDateKey()),
        recentWellness = part1.recent,
        recentMoods = part1.moods,
        medications = part1.meds,
        smallSteps = part1.steps,
        journalEntries = part2.journal,
        favoriteQuoteIds = part2.favIds,
        caregiverProfile = part2.caregiver,
        selectedPeriod = ui.selectedPeriod,
        quoteIndex = ui.quoteIndex,
        isSpeaking = speaking,
        breathing = ui.breathing,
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

  fun selectTab(tab: SukoonTab) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 25L)
    transient.value = transient.value.copy(currentTab = tab, showSettings = false)
  }

  fun openSettings() {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 25L)
    transient.value = transient.value.copy(showSettings = true, a11yDrawerOpen = false)
  }

  fun closeSettings() {
    transient.value = transient.value.copy(showSettings = false)
  }

  fun toggleDarkLightMode() {
    val current = uiState.value.prefs.surfaceMode
    val next =
      if (current == SurfaceMode.TACTILE_LIGHT) SurfaceMode.AMOLED_GLASS
      else SurfaceMode.TACTILE_LIGHT
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 25L)
    viewModelScope.launch { prefsManager.setSurfaceMode(next) }
  }

  fun toggleA11yDrawer() {
    transient.value = transient.value.copy(a11yDrawerOpen = !transient.value.a11yDrawerOpen)
  }

  fun toggleLanguage() {
    val next = !uiState.value.prefs.isUrdu
    feedback.stopSpeaking()
    viewModelScope.launch { prefsManager.setUrdu(next) }
  }

  fun selectAccent(accent: AccentOption) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 25L)
    viewModelScope.launch { prefsManager.setAccent(accent) }
  }

  fun selectSurfaceMode(mode: SurfaceMode) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 25L)
    viewModelScope.launch { prefsManager.setSurfaceMode(mode) }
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

  fun selectQuotePeriod(period: QuotePeriod) {
    feedback.stopSpeaking()
    transient.value = transient.value.copy(selectedPeriod = period, quoteIndex = 0)
  }

  fun nextQuote() {
    feedback.stopSpeaking()
    transient.value = transient.value.copy(quoteIndex = transient.value.quoteIndex + 1)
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

  fun speakCustomText(text: String) {
    val state = uiState.value
    feedback.speak(text, state.prefs.isUrdu, state.prefs.ttsSpeed)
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
    val nextPrompt =
      prompts.firstOrNull { it.id != currentId } ?: prompts.first()
    transient.value = transient.value.copy(activeBoostPrompt = nextPrompt)
  }

  fun dismissInstantBoost() {
    transient.value = transient.value.copy(activeBoostPrompt = null)
  }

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
    feedback.vibrateGentle(prefs.hapticFeedback, 50L)
    feedback.playCalmChime(prefs.audioFeedback, highTone = true)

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
            feedback.vibrateGentle(currentPrefs.hapticFeedback, 45L)
            feedback.playCalmChime(currentPrefs.audioFeedback, highTone = phase == BreathingPhase.INHALE)
          }
        }

        repository.recordCalmSessionCompleted()
        feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 90L)
        feedback.playCalmChime(uiState.value.prefs.audioFeedback, highTone = true)
        transient.value = transient.value.copy(breathing = BreathingState())
      }
  }

  fun stopBreathingTimer() {
    breathingJob?.cancel()
    breathingJob = null
    transient.value = transient.value.copy(breathing = BreathingState())
  }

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

  fun toggleSmallStep(step: SmallStepEntity) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 30L)
    viewModelScope.launch { repository.toggleSmallStep(step) }
  }

  fun markMedicationTaken(item: MedicationReminderEntity) {
    val prefs = uiState.value.prefs
    feedback.vibrateGentle(prefs.hapticFeedback, 45L)
    feedback.playCalmChime(prefs.audioFeedback, highTone = true)
    viewModelScope.launch { repository.markMedicationTaken(item) }
  }

  fun snoozeMedication(item: MedicationReminderEntity) {
    val label = if (uiState.value.prefs.isUrdu) "15 منٹ بعد یاد دہانی" else "Snoozed 15m"
    viewModelScope.launch { repository.snoozeMedication(item, label) }
  }

  fun playMedicationAudioAlert(item: MedicationReminderEntity) {
    val state = uiState.value
    feedback.playCalmChime(true, highTone = true)
    feedback.vibrateGentle(true, 70L)
    val text =
      if (state.prefs.isUrdu) "${item.titleUr}۔ ${item.instructionUr}"
      else "${item.titleEn}. ${item.instructionEn}"
    feedback.speak(text, state.prefs.isUrdu, state.prefs.ttsSpeed)
  }

  fun addMedication(
    titleEn: String,
    titleUr: String,
    instructionEn: String,
    timeLabel: String,
    isAppointment: Boolean,
  ) {
    viewModelScope.launch {
      repository.addMedication(titleEn, titleUr, instructionEn, timeLabel, isAppointment)
    }
  }

  fun addJournalEntry(body: String, moodTag: String, isPersonalWin: Boolean) {
    feedback.vibrateGentle(uiState.value.prefs.hapticFeedback, 30L)
    viewModelScope.launch { repository.addJournalEntry(body, moodTag, isPersonalWin) }
  }

  fun deleteJournalEntry(id: Long) {
    viewModelScope.launch { repository.deleteJournalEntry(id) }
  }

  fun saveCaregiverProfile(profile: CaregiverProfileEntity) {
    viewModelScope.launch { repository.saveCaregiverProfile(profile) }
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

  fun setStatusBanner(msg: String?) {
    transient.value = transient.value.copy(statusBannerMessage = msg)
  }

  override fun onCleared() {
    super.onCleared()
    breathingJob?.cancel()
    feedback.shutdown()
  }
}

private data class DbPartOne(
  val today: DailyWellnessEntity?,
  val recent: List<DailyWellnessEntity>,
  val moods: List<MoodCheckInEntity>,
  val meds: List<MedicationReminderEntity>,
  val steps: List<SmallStepEntity>,
)

private data class DbPartTwo(
  val journal: List<JournalEntryEntity>,
  val favIds: Set<String>,
  val caregiver: CaregiverProfileEntity,
)
