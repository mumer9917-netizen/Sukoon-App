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
import com.example.ui.screens.ExerciseScreen
import com.example.ui.screens.MedicationsScreen
import com.example.ui.screens.PersonalDiaryScreen
import com.example.ui.screens.PrivacyConsentScreen
import com.example.ui.screens.ProfileSetupScreen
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

  val onboardingComplete = prefs.privacyAccepted && prefs.profileCompleted

  BackHandler(enabled = onboardingComplete && state.currentTab != SukoonTab.HOME) {
    viewModel.selectTab(SukoonTab.HOME)
  }

  SukoonTheme(
    surfaceMode = prefs.surfaceMode,
    accentOption = prefs.accent,
    isUrdu = prefs.isUrdu,
    largeText = prefs.largeText,
  ) {
    val tokens = LocalSukoonTokens.current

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
      if (!state.isPreferencesLoaded) {
        Box(modifier = Modifier.fillMaxSize())
      } else if (!prefs.privacyAccepted) {
        Box(modifier = Modifier.fillMaxSize().widthIn(max = 600.dp)) {
          PrivacyConsentScreen(
            strings = strings,
            prefs = prefs,
            onToggleLanguage = viewModel::toggleLanguage,
            onToggleThemeMode = viewModel::toggleDarkLightMode,
            onAcceptAndContinue = viewModel::acceptPrivacyPolicy,
          )
        }
      } else if (!prefs.profileCompleted) {
        Box(modifier = Modifier.fillMaxSize().widthIn(max = 600.dp)) {
          ProfileSetupScreen(
            strings = strings,
            prefs = prefs,
            onToggleLanguage = viewModel::toggleLanguage,
            onToggleThemeMode = viewModel::toggleDarkLightMode,
            onSaveProfile = viewModel::saveUserProfile,
          )
        }
      } else {
        val pageTitle =
          when (state.currentTab) {
            SukoonTab.HOME -> {
              val displayName = prefs.userName.trim()
              if (displayName.isNotEmpty()) "${strings.greetingPrefix} $displayName"
              else strings.greetingPrefix.trimEnd(',', '،')
            }
            SukoonTab.DIARY -> strings.pageDiary
            SukoonTab.EXERCISE -> strings.pageExercise
            SukoonTab.MEDS -> strings.pageMeds
            SukoonTab.SETTINGS -> strings.pageSettings
          }

        val pageSubtitle =
          when (state.currentTab) {
            SukoonTab.HOME -> strings.companionTagline
            SukoonTab.EXERCISE -> "${strings.tailoredForPrefix} ${strings.categoryTitle(prefs.accessibilityCategory)}"
            else -> null
          }

        Scaffold(
          modifier = Modifier.fillMaxSize().widthIn(max = 600.dp),
          containerColor = Color.Transparent,
          topBar = {
            Column(modifier = Modifier.fillMaxWidth()) {
              SukoonHeader(
                title = pageTitle,
                subtitle = pageSubtitle,
                strings = strings,
                prefs = prefs,
                onToggleLanguage = viewModel::toggleLanguage,
                onToggleThemeMode = viewModel::toggleDarkLightMode,
              )
            }
          },
          bottomBar = {
            SukoonBottomNav(
              currentTab = state.currentTab,
              strings = strings,
              isUrdu = prefs.isUrdu,
              onSelectTab = viewModel::selectTab,
            )
          },
        ) { innerPadding ->
          Crossfade(
            targetState = state.currentTab,
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            label = "screenTransition",
          ) { tab ->
            LazyColumn(
              modifier = Modifier.fillMaxSize(),
              contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            ) {
              item {
                when (tab) {
                  SukoonTab.HOME ->
                    DashboardScreen(
                      state = state,
                      strings = strings,
                      onSelectAccent = viewModel::selectAccent,
                      onSelectPeriod = viewModel::selectQuotePeriod,
                      onNextQuote = viewModel::nextQuote,
                      onToggleFavorite = viewModel::toggleFavoriteQuote,
                      onToggleSpeakQuote = viewModel::toggleSpeakActiveQuote,
                      onInstantBoost = viewModel::triggerInstantBoost,
                      onDismissBoost = viewModel::dismissInstantBoost,
                      onToggleBreathing = viewModel::toggleBreathingTimer,
                      onAddWater = { viewModel.updateWater(1) },
                      onToggleMeal = viewModel::toggleMeal,
                      onAdjustSleep = viewModel::adjustSleep,
                      onLogMood = viewModel::logMood,
                    )

                  SukoonTab.DIARY ->
                    PersonalDiaryScreen(
                      state = state,
                      strings = strings,
                      onAddEntry = viewModel::addJournalEntry,
                      onUpdateEntry = viewModel::updateJournalEntry,
                      onDeleteEntry = viewModel::deleteJournalEntry,
                      onVerifyPinAndUnlock = viewModel::verifyPinAndUnlock,
                      onLockNow = viewModel::lockJournalNow,
                    )

                  SukoonTab.EXERCISE ->
                    ExerciseScreen(
                      state = state,
                      strings = strings,
                      onToggleExerciseTimer = viewModel::toggleExerciseTimer,
                      onSpeakExercise = viewModel::speakText,
                      onAddStretchMinutes = viewModel::addStretchMinutes,
                    )

                  SukoonTab.MEDS ->
                    MedicationsScreen(
                      state = state,
                      strings = strings,
                      onAddMedication = viewModel::addMedication,
                      onUpdateMedication = viewModel::updateMedication,
                      onDeleteMedication = viewModel::deleteMedication,
                      onMarkTaken = viewModel::markMedicationTaken,
                      onPlayAlert = viewModel::playMedicationAlert,
                    )

                  SukoonTab.SETTINGS ->
                    SettingsScreen(
                      state = state,
                      strings = strings,
                      onSaveProfile = viewModel::saveUserProfile,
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
                      onResetAllData = viewModel::resetAllLocalData,
                      onShowStatus = viewModel::setStatusBanner,
                    )
                }
              }
              item { Spacer(modifier = Modifier.height(16.dp)) }
            }
          }
        }
      }
    }
  }
}
