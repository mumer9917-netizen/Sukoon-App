package com.example.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "sukoon_offline_prefs")

enum class AccentOption(val key: String) {
  TEAL("TEAL"),
  PURPLE("PURPLE"),
  EMERALD("EMERALD"),
  AMBER("AMBER"),
  CYAN("CYAN"),
}

enum class SurfaceMode(val key: String) {
  AMOLED_GLASS("AMOLED_GLASS"),
  TACTILE_LIGHT("TACTILE_LIGHT"),
  HIGH_CONTRAST("HIGH_CONTRAST"),
}

enum class AccessibilityCategory(val key: String) {
  BLIND_LOW_VISION("BLIND_LOW_VISION"),
  DEAF_HARD_OF_HEARING("DEAF_HARD_OF_HEARING"),
  PHYSICAL_WHEELCHAIR("PHYSICAL_WHEELCHAIR"),
  GENERAL("GENERAL"),
}

enum class FontSizeOption(val key: String, val scale: Float) {
  SMALL("SMALL", 0.88f),
  MEDIUM("MEDIUM", 1.00f),
  LARGE("LARGE", 1.16f),
}

enum class EnglishFontOption(val key: String) {
  NOTO_SANS("NOTO_SANS"),
  PLUS_JAKARTA_SANS("PLUS_JAKARTA_SANS"),
  MERRIWEATHER("MERRIWEATHER"),
}

data class SukoonPreferences(
  val privacyAccepted: Boolean = false,
  val profileCompleted: Boolean = false,
  val userName: String = "",
  val userDob: String = "",
  val healthConditionNote: String = "",
  val accessibilityCategory: AccessibilityCategory = AccessibilityCategory.GENERAL,
  val isUrdu: Boolean = false,
  val accent: AccentOption = AccentOption.TEAL,
  val surfaceMode: SurfaceMode = SurfaceMode.AMOLED_GLASS,
  val fontSize: FontSizeOption = FontSizeOption.MEDIUM,
  val englishFont: EnglishFontOption = EnglishFontOption.NOTO_SANS,
  val largeText: Boolean = false,
  val audioFeedback: Boolean = true,
  val hapticFeedback: Boolean = true,
  val simplifiedLayout: Boolean = false,
  val pinEnabled: Boolean = false,
  val pinHash: String = "",
  val ttsSpeed: Float = 1.0f,
  val notificationsEnabled: Boolean = false,
  val completedLessonIds: Set<String> = emptySet(),
)

class PreferencesManager(private val context: Context) {

  private object Keys {
    val PRIVACY_ACCEPTED = booleanPreferencesKey("privacy_accepted")
    val PROFILE_COMPLETED = booleanPreferencesKey("profile_completed")
    val USER_NAME = stringPreferencesKey("user_name")
    val USER_DOB = stringPreferencesKey("user_dob")
    val HEALTH_CONDITION_NOTE = stringPreferencesKey("health_condition_note")
    val ACCESSIBILITY_CATEGORY = stringPreferencesKey("accessibility_category")
    val IS_URDU = booleanPreferencesKey("is_urdu")
    val ACCENT = stringPreferencesKey("accent")
    val SURFACE_MODE = stringPreferencesKey("surface_mode")
    val FONT_SIZE = stringPreferencesKey("font_size")
    val ENGLISH_FONT = stringPreferencesKey("english_font")
    val LARGE_TEXT = booleanPreferencesKey("large_text")
    val AUDIO_FEEDBACK = booleanPreferencesKey("audio_feedback")
    val HAPTIC_FEEDBACK = booleanPreferencesKey("haptic_feedback")
    val SIMPLIFIED_LAYOUT = booleanPreferencesKey("simplified_layout")
    val PIN_ENABLED = booleanPreferencesKey("pin_enabled")
    val PIN_HASH = stringPreferencesKey("pin_hash")
    val TTS_SPEED = floatPreferencesKey("tts_speed")
    val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
    val COMPLETED_LESSONS = stringSetPreferencesKey("completed_lessons")
  }

  val preferencesFlow: Flow<SukoonPreferences> =
    context.dataStore.data.map { prefs ->
      val accentStr = prefs[Keys.ACCENT] ?: AccentOption.TEAL.key
      val surfaceStr = prefs[Keys.SURFACE_MODE] ?: SurfaceMode.AMOLED_GLASS.key
      val categoryStr = prefs[Keys.ACCESSIBILITY_CATEGORY] ?: AccessibilityCategory.GENERAL.key
      val legacyLargeText = prefs[Keys.LARGE_TEXT] ?: false
      val fontSizeStr = prefs[Keys.FONT_SIZE]
      val resolvedFontSize =
        if (fontSizeStr != null) {
          FontSizeOption.entries.firstOrNull { it.key == fontSizeStr } ?: FontSizeOption.MEDIUM
        } else if (legacyLargeText) {
          FontSizeOption.LARGE
        } else {
          FontSizeOption.MEDIUM
        }
      val englishFontStr = prefs[Keys.ENGLISH_FONT] ?: EnglishFontOption.NOTO_SANS.key
      val resolvedEnglishFont =
        EnglishFontOption.entries.firstOrNull { it.key == englishFontStr }
          ?: EnglishFontOption.NOTO_SANS

      SukoonPreferences(
        privacyAccepted = prefs[Keys.PRIVACY_ACCEPTED] ?: false,
        profileCompleted = prefs[Keys.PROFILE_COMPLETED] ?: false,
        userName = prefs[Keys.USER_NAME] ?: "",
        userDob = prefs[Keys.USER_DOB] ?: "",
        healthConditionNote = prefs[Keys.HEALTH_CONDITION_NOTE] ?: "",
        accessibilityCategory =
          AccessibilityCategory.entries.firstOrNull { it.key == categoryStr }
            ?: AccessibilityCategory.GENERAL,
        isUrdu = prefs[Keys.IS_URDU] ?: false,
        accent = AccentOption.entries.firstOrNull { it.key == accentStr } ?: AccentOption.TEAL,
        surfaceMode =
          SurfaceMode.entries.firstOrNull { it.key == surfaceStr } ?: SurfaceMode.AMOLED_GLASS,
        fontSize = resolvedFontSize,
        englishFont = resolvedEnglishFont,
        largeText = resolvedFontSize == FontSizeOption.LARGE,
        audioFeedback = prefs[Keys.AUDIO_FEEDBACK] ?: true,
        hapticFeedback = prefs[Keys.HAPTIC_FEEDBACK] ?: true,
        simplifiedLayout = prefs[Keys.SIMPLIFIED_LAYOUT] ?: false,
        pinEnabled = prefs[Keys.PIN_ENABLED] ?: false,
        pinHash = prefs[Keys.PIN_HASH] ?: "",
        ttsSpeed = prefs[Keys.TTS_SPEED] ?: 1.0f,
        notificationsEnabled = prefs[Keys.NOTIFICATIONS_ENABLED] ?: false,
        completedLessonIds = prefs[Keys.COMPLETED_LESSONS] ?: emptySet(),
      )
    }

  suspend fun setPrivacyAccepted(accepted: Boolean) {
    context.dataStore.edit { it[Keys.PRIVACY_ACCEPTED] = accepted }
  }

  suspend fun saveUserProfile(
    name: String,
    dob: String,
    healthNote: String,
    category: AccessibilityCategory,
  ) {
    context.dataStore.edit {
      it[Keys.USER_NAME] = name.trim()
      it[Keys.USER_DOB] = dob.trim()
      it[Keys.HEALTH_CONDITION_NOTE] = healthNote.trim()
      it[Keys.ACCESSIBILITY_CATEGORY] = category.key
      it[Keys.PROFILE_COMPLETED] = true
      when (category) {
        AccessibilityCategory.BLIND_LOW_VISION -> {
          it[Keys.LARGE_TEXT] = true
          it[Keys.FONT_SIZE] = FontSizeOption.LARGE.key
          it[Keys.AUDIO_FEEDBACK] = true
        }
        AccessibilityCategory.DEAF_HARD_OF_HEARING -> {
          it[Keys.AUDIO_FEEDBACK] = false
          it[Keys.HAPTIC_FEEDBACK] = true
        }
        else -> Unit
      }
    }
  }

  suspend fun setUrdu(isUrdu: Boolean) {
    context.dataStore.edit { it[Keys.IS_URDU] = isUrdu }
  }

  suspend fun setAccent(accent: AccentOption) {
    context.dataStore.edit { it[Keys.ACCENT] = accent.key }
  }

  suspend fun setSurfaceMode(mode: SurfaceMode) {
    context.dataStore.edit { it[Keys.SURFACE_MODE] = mode.key }
  }

  suspend fun setFontSize(option: FontSizeOption) {
    context.dataStore.edit {
      it[Keys.FONT_SIZE] = option.key
      it[Keys.LARGE_TEXT] = option == FontSizeOption.LARGE
    }
  }

  suspend fun setEnglishFont(option: EnglishFontOption) {
    context.dataStore.edit { it[Keys.ENGLISH_FONT] = option.key }
  }

  suspend fun setLargeText(enabled: Boolean) {
    setFontSize(if (enabled) FontSizeOption.LARGE else FontSizeOption.MEDIUM)
  }

  suspend fun setAudioFeedback(enabled: Boolean) {
    context.dataStore.edit { it[Keys.AUDIO_FEEDBACK] = enabled }
  }

  suspend fun setHapticFeedback(enabled: Boolean) {
    context.dataStore.edit { it[Keys.HAPTIC_FEEDBACK] = enabled }
  }

  suspend fun setSimplifiedLayout(enabled: Boolean) {
    context.dataStore.edit { it[Keys.SIMPLIFIED_LAYOUT] = enabled }
  }

  suspend fun setPinConfig(enabled: Boolean, pinHash: String) {
    context.dataStore.edit {
      it[Keys.PIN_ENABLED] = enabled
      it[Keys.PIN_HASH] = pinHash
    }
  }

  suspend fun setTtsSpeed(speed: Float) {
    context.dataStore.edit { it[Keys.TTS_SPEED] = speed }
  }

  suspend fun setNotificationsEnabled(enabled: Boolean) {
    context.dataStore.edit { it[Keys.NOTIFICATIONS_ENABLED] = enabled }
  }

  suspend fun toggleLessonCompleted(lessonId: String) {
    context.dataStore.edit { prefs ->
      val current = prefs[Keys.COMPLETED_LESSONS] ?: emptySet()
      prefs[Keys.COMPLETED_LESSONS] =
        if (lessonId in current) current - lessonId else current + lessonId
    }
  }

  suspend fun resetAllPreferences() {
    context.dataStore.edit { it.clear() }
  }
}
