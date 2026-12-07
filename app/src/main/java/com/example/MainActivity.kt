package com.example

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.content.BilingualStrings
import com.example.data.local.SurfaceMode
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.HealthMoodScreen
import com.example.ui.screens.JournalCareScreen
import com.example.ui.screens.MotivationCalmScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.SukoonBottomNav
import com.example.ui.theme.SukoonHeader
import com.example.ui.theme.SukoonTab
import com.example.ui.theme.SukoonTheme
import com.example.ui.viewmodel.SukoonViewModel

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent { SukoonApp() }
  }
}

@Composable
fun SukoonApp(viewModel: SukoonViewModel = viewModel()) {
  val state by viewModel.uiState.collectAsStateWithLifecycle()
  val prefs = state.prefs
  val strings = BilingualStrings.forLanguage(prefs.isUrdu)
  val isLightMode = prefs.surfaceMode == SurfaceMode.TACTILE_LIGHT

  val view = LocalView.current
  if (!view.isInEditMode) {
    SideEffect {
      val window = (view.context as? Activity)?.window ?: return@SideEffect
      val controller = WindowCompat.getInsetsController(window, view)
      controller.isAppearanceLightStatusBars = isLightMode
      controller.isAppearanceLightNavigationBars = isLightMode
    }
  }

  BackHandler(enabled = state.showSettings || state.currentTab != SukoonTab.DASHBOARD) {
    if (state.showSettings) {
      viewModel.closeSettings()
    } else {
      viewModel.selectTab(SukoonTab.DASHBOARD)
    }
  }

  SukoonTheme(
    surfaceMode = prefs.surfaceMode,
    accentOption = prefs.accent,
    isUrdu = prefs.isUrdu,
    largeText = prefs.largeText,
  ) {
    val tokens = LocalSukoonTokens.current
    val pageTitle =
      if (state.showSettings) {
        strings.pageSettings
      } else {
        when (state.currentTab) {
          SukoonTab.DASHBOARD -> {
            val name =
              if (prefs.isUrdu) state.caregiverProfile.userNameUr
              else state.caregiverProfile.userNameEn
            "${strings.greetingPrefix} $name"
          }
          SukoonTab.MOTIVATION -> strings.pageMotivation
          SukoonTab.HEALTH -> strings.pageHealth
          SukoonTab.JOURNAL -> strings.pageJournal
        }
      }

    Box(
      modifier =
        Modifier
          .fillMaxSize()
          .background(tokens.canvasBg)
          .drawBehind {
            if (tokens.surfaceMode == SurfaceMode.AMOLED_GLASS) {
              drawCircle(
                brush =
                  Brush.radialGradient(
                    colors = listOf(tokens.accent.glow, Color.Transparent),
                    center = Offset(size.width * 0.85f, size.height * 0.12f),
                    radius = size.width * 0.85f,
                  ),
                center = Offset(size.width * 0.85f, size.height * 0.12f),
                radius = size.width * 0.85f,
              )
            }
          },
      contentAlignment = Alignment.TopCenter,
    ) {
      Scaffold(
        modifier = Modifier.fillMaxSize().widthIn(max = 600.dp),
        containerColor = Color.Transparent,
        topBar = {
          Column(modifier = Modifier.fillMaxWidth()) {
            SukoonHeader(
              title = pageTitle,
              strings = strings,
              prefs = prefs,
              isSettingsScreen = state.showSettings,
              onNavigateBack = viewModel::closeSettings,
              onToggleLanguage = viewModel::toggleLanguage,
              onToggleThemeMode = viewModel::toggleDarkLightMode,
              onOpenSettings = viewModel::openSettings,
            )
          }
        },
        bottomBar = {
          if (!state.showSettings) {
            SukoonBottomNav(
              currentTab = state.currentTab,
              strings = strings,
              onSelectTab = viewModel::selectTab,
            )
          }
        },
      ) { innerPadding ->
        val routeKey = if (state.showSettings) "SETTINGS" else state.currentTab.name
        Crossfade(
          targetState = routeKey,
          modifier = Modifier.fillMaxSize().padding(innerPadding),
          label = "screenTransition",
        ) { key ->
          LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
          ) {
            item {
              if (key == "SETTINGS") {
                SettingsScreen(
                  state = state,
                  strings = strings,
                  onSelectSurfaceMode = viewModel::selectSurfaceMode,
                  onSelectAccent = viewModel::selectAccent,
                  onToggleLanguage = viewModel::toggleLanguage,
                  onToggleLargeText = viewModel::toggleLargeText,
                  onToggleAudio = viewModel::toggleAudioFeedback,
                  onToggleHaptics = viewModel::toggleHapticFeedback,
                  onToggleSimplified = viewModel::toggleSimplifiedLayout,
                  onSetTtsSpeed = viewModel::setTtsSpeed,
                  onEnablePin = viewModel::enableOrChangePin,
                  onDisablePin = viewModel::disablePin,
                  buildBackupJson = viewModel::buildBackupJson,
                  onRestoreBackupJson = viewModel::restoreFromBackupJson,
                  onShowStatus = viewModel::setStatusBanner,
                )
              } else {
                when (SukoonTab.valueOf(key)) {
                  SukoonTab.DASHBOARD ->
                    DashboardScreen(
                      state = state,
                      strings = strings,
                      onSelectAccent = viewModel::selectAccent,
                      onToggleSpeakQuote = viewModel::toggleSpeakActiveQuote,
                      onInstantBoost = viewModel::triggerInstantBoost,
                      onDismissBoost = viewModel::dismissInstantBoost,
                      onOpenCalm2m = {
                        viewModel.selectTab(SukoonTab.MOTIVATION)
                        if (!state.breathing.isRunning) {
                          viewModel.toggleBreathingTimer()
                        }
                      },
                      onAddWater = { viewModel.updateWater(1) },
                      onLogMood = viewModel::logMood,
                      onToggleSmallStep = viewModel::toggleSmallStep,
                      onMarkMedTaken = viewModel::markMedicationTaken,
                      onPlayMedAudio = viewModel::playMedicationAudioAlert,
                    )

                  SukoonTab.MOTIVATION ->
                    MotivationCalmScreen(
                      state = state,
                      strings = strings,
                      onSelectPeriod = viewModel::selectQuotePeriod,
                      onNextQuote = viewModel::nextQuote,
                      onToggleFavorite = viewModel::toggleFavoriteQuote,
                      onToggleSpeak = viewModel::toggleSpeakActiveQuote,
                      onSetTtsSpeed = viewModel::setTtsSpeed,
                      onToggleBreathing = viewModel::toggleBreathingTimer,
                    )

                  SukoonTab.HEALTH ->
                    HealthMoodScreen(
                      state = state,
                      strings = strings,
                      onLogMood = viewModel::logMood,
                      onUpdateWater = viewModel::updateWater,
                      onAddStretch = viewModel::addStretchMinutes,
                      onToggleMeal = viewModel::toggleMeal,
                      onAdjustSleep = viewModel::adjustSleep,
                      onMarkMedTaken = viewModel::markMedicationTaken,
                      onSnoozeMed = viewModel::snoozeMedication,
                      onPlayMedAudio = viewModel::playMedicationAudioAlert,
                      onAddMedication = viewModel::addMedication,
                    )

                  SukoonTab.JOURNAL ->
                    JournalCareScreen(
                      state = state,
                      strings = strings,
                      onAddJournalEntry = viewModel::addJournalEntry,
                      onDeleteJournalEntry = viewModel::deleteJournalEntry,
                      onSaveCaregiverProfile = viewModel::saveCaregiverProfile,
                      onEnablePin = viewModel::enableOrChangePin,
                      onDisablePin = viewModel::disablePin,
                      onVerifyPinAndUnlock = viewModel::verifyPinAndUnlock,
                      onLockNow = viewModel::lockJournalNow,
                      buildBackupJson = viewModel::buildBackupJson,
                      onRestoreBackupJson = viewModel::restoreFromBackupJson,
                      onShowStatus = viewModel::setStatusBanner,
                    )
                }
              }
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
          }
        }
      }
    }
  }
}
