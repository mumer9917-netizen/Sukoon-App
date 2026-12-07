package com.example.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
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

data class SukoonPreferences(
  val isUrdu: Boolean = false,
  val accent: AccentOption = AccentOption.TEAL,
  val surfaceMode: SurfaceMode = SurfaceMode.AMOLED_GLASS,
  val largeText: Boolean = false,
  val audioFeedback: Boolean = true,
  val hapticFeedback: Boolean = true,
  val simplifiedLayout: Boolean = false,
  val pinEnabled: Boolean = false,
  val pinHash: String = "",
  val ttsSpeed: Float = 1.0f,
)

class PreferencesManager(private val context: Context) {

  private object Keys {
    val IS_URDU = booleanPreferencesKey("is_urdu")
    val ACCENT = stringPreferencesKey("accent")
    val SURFACE_MODE = stringPreferencesKey("surface_mode")
    val LARGE_TEXT = booleanPreferencesKey("large_text")
    val AUDIO_FEEDBACK = booleanPreferencesKey("audio_feedback")
    val HAPTIC_FEEDBACK = booleanPreferencesKey("haptic_feedback")
    val SIMPLIFIED_LAYOUT = booleanPreferencesKey("simplified_layout")
    val PIN_ENABLED = booleanPreferencesKey("pin_enabled")
    val PIN_HASH = stringPreferencesKey("pin_hash")
    val TTS_SPEED = floatPreferencesKey("tts_speed")
  }

  val preferencesFlow: Flow<SukoonPreferences> =
    context.dataStore.data.map { prefs ->
      val accentStr = prefs[Keys.ACCENT] ?: AccentOption.TEAL.key
      val surfaceStr = prefs[Keys.SURFACE_MODE] ?: SurfaceMode.AMOLED_GLASS.key
      SukoonPreferences(
        isUrdu = prefs[Keys.IS_URDU] ?: false,
        accent = AccentOption.entries.firstOrNull { it.key == accentStr } ?: AccentOption.TEAL,
        surfaceMode =
          SurfaceMode.entries.firstOrNull { it.key == surfaceStr } ?: SurfaceMode.AMOLED_GLASS,
        largeText = prefs[Keys.LARGE_TEXT] ?: false,
        audioFeedback = prefs[Keys.AUDIO_FEEDBACK] ?: true,
        hapticFeedback = prefs[Keys.HAPTIC_FEEDBACK] ?: true,
        simplifiedLayout = prefs[Keys.SIMPLIFIED_LAYOUT] ?: false,
        pinEnabled = prefs[Keys.PIN_ENABLED] ?: false,
        pinHash = prefs[Keys.PIN_HASH] ?: "",
        ttsSpeed = prefs[Keys.TTS_SPEED] ?: 1.0f,
      )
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

  suspend fun setLargeText(enabled: Boolean) {
    context.dataStore.edit { it[Keys.LARGE_TEXT] = enabled }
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
}
