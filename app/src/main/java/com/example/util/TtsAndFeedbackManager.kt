package com.example.util

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import java.util.Locale
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TtsAndFeedbackManager(private val context: Context) {

  private val _isSpeaking = MutableStateFlow(false)
  val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

  private var tts: TextToSpeech? = null
  private var ttsReady = false

  init {
    tts =
      TextToSpeech(context.applicationContext) { status ->
        ttsReady = status == TextToSpeech.SUCCESS
        if (ttsReady) {
          tts?.setOnUtteranceProgressListener(
            object : UtteranceProgressListener() {
              override fun onStart(utteranceId: String?) {
                _isSpeaking.value = true
              }

              override fun onDone(utteranceId: String?) {
                _isSpeaking.value = false
              }

              @Deprecated("Deprecated in Java")
              override fun onError(utteranceId: String?) {
                _isSpeaking.value = false
              }
            }
          )
        }
      }
  }

  fun speak(text: String, isUrdu: Boolean, speed: Float) {
    if (!ttsReady || text.isBlank()) {
      _isSpeaking.value = false
      return
    }
    val engine = tts ?: return
    val targetLocale = if (isUrdu) Locale.forLanguageTag("ur-PK") else Locale.US
    val langResult = engine.setLanguage(targetLocale)
    if (langResult == TextToSpeech.LANG_MISSING_DATA || langResult == TextToSpeech.LANG_NOT_SUPPORTED) {
      if (isUrdu) {
        val fallbackUr = engine.setLanguage(Locale.forLanguageTag("ur"))
        if (fallbackUr == TextToSpeech.LANG_MISSING_DATA || fallbackUr == TextToSpeech.LANG_NOT_SUPPORTED) {
          engine.setLanguage(Locale.US)
        }
      } else {
        engine.setLanguage(Locale.getDefault())
      }
    }
    engine.setSpeechRate(speed.coerceIn(0.6f, 1.5f))
    _isSpeaking.value = true
    engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "sukoon_tts_${System.currentTimeMillis()}")
  }

  fun stopSpeaking() {
    tts?.stop()
    _isSpeaking.value = false
  }

  fun vibrateGentle(enabled: Boolean, durationMs: Long = 55L) {
    if (!enabled) return
    runCatching {
      if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        val manager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
        manager?.defaultVibrator?.vibrate(
          VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE)
        )
      } else {
        @Suppress("DEPRECATION")
        val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
          vibrator?.vibrate(
            VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE)
          )
        } else {
          @Suppress("DEPRECATION")
          vibrator?.vibrate(durationMs)
        }
      }
    }
  }

  fun playCalmChime(enabled: Boolean, highTone: Boolean = false) {
    if (!enabled) return
    runCatching {
      val gen = ToneGenerator(AudioManager.STREAM_NOTIFICATION, 45)
      val tone = if (highTone) ToneGenerator.TONE_PROP_BEEP2 else ToneGenerator.TONE_PROP_BEEP
      gen.startTone(tone, 180)
      android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({ gen.release() }, 260)
    }
  }

  fun shutdown() {
    tts?.stop()
    tts?.shutdown()
    tts = null
  }
}
