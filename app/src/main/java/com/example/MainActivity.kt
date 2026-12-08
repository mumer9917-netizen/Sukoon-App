package com.example

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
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
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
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
import com.example.ui.screens.AboutAppScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.ExerciseScreen
import com.example.ui.screens.IslamicSeriesScreen
import com.example.ui.screens.MedicationsScreen
import com.example.ui.screens.MeditationScreen
import com.example.ui.screens.MoodHistoryScreen
import com.example.ui.screens.MotivationCourseScreen
import com.example.ui.screens.NourishmentScreen
import com.example.ui.screens.PersonalDiaryScreen
import com.example.ui.screens.PrivacyConsentScreen
import com.example.ui.screens.PrivacySecurityScreen
import com.example.ui.screens.ProfileSetupScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.SukoonBottomNav
import com.example.ui.theme.SukoonDestination
import com.example.ui.theme.SukoonDrawerSheet
import com.example.ui.theme.SukoonHeader
import com.example.ui.theme.SukoonTheme
import com.example.ui.viewmodel.SukoonViewModel
import kotlinx.coroutines.launch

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
  val scope = rememberCoroutineScope()
  val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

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

  BackHandler(enabled = onboardingComplete && (drawerState.isOpen || state.isSearchOpen || state.currentDestination != SukoonDestination.HOME)) {
    when {
      drawerState.isOpen -> scope.launch { drawerState.close() }
      state.isSearchOpen -> viewModel.toggleSearch()
      else -> viewModel.navigateBack()
    }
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
          when (state.currentDestination) {
            SukoonDestination.HOME -> {
              val displayName = prefs.userName.trim()
              if (displayName.isNotEmpty()) "${strings.greetingPrefix} $displayName"
              else strings.greetingPrefix.trimEnd(',', '،')
            }
            SukoonDestination.DIARY -> strings.pageDiary
            SukoonDestination.EXERCISE -> strings.pageExercise
            SukoonDestination.MEDS -> strings.pageMeds
            SukoonDestination.SETTINGS -> strings.pageSettings
            SukoonDestination.MEDITATION -> strings.pageMeditation
            SukoonDestination.MOTIVATION_COURSE -> strings.pageMotivationCourse
            SukoonDestination.NOURISHMENT -> strings.pageNourishment
            SukoonDestination.MOOD_HISTORY -> strings.pageMoodHistory
            SukoonDestination.ISLAMIC_SERIES -> strings.browseIslamicSeries
            SukoonDestination.ABOUT_APP -> strings.pageAboutApp
            SukoonDestination.PRIVACY_SECURITY -> strings.pagePrivacySecurity
          }

        val pageSubtitle =
          when (state.currentDestination) {
            SukoonDestination.HOME -> strings.companionTagline
            SukoonDestination.EXERCISE ->
              "${strings.tailoredForPrefix} ${strings.categoryTitle(prefs.accessibilityCategory)}"
            else -> null
          }

        val primaryTabs =
          setOf(
            SukoonDestination.HOME,
            SukoonDestination.DIARY,
            SukoonDestination.EXERCISE,
            SukoonDestination.MEDS,
            SukoonDestination.SETTINGS,
          )
        val showBackButton = state.currentDestination !in primaryTabs

        ModalNavigationDrawer(
          drawerState = drawerState,
          drawerContent = {
            SukoonDrawerSheet(
              currentDestination = state.currentDestination,
              strings = strings,
              prefs = prefs,
              onSelectDestination = { dest ->
                scope.launch { drawerState.close() }
                viewModel.navigateTo(dest)
              },
            )
          },
        ) {
          Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            Scaffold(
              modifier = Modifier.fillMaxSize().widthIn(max = 600.dp),
              containerColor = Color.Transparent,
              topBar = {
                Column(modifier = Modifier.fillMaxWidth()) {
                  SukoonHeader(
                    title = pageTitle,
                    subtitle = pageSubtitle,
                    strings = strings,
                    showBackButton = showBackButton,
                    isSearchOpen = state.isSearchOpen,
                    searchQuery = state.searchQuery,
                    onOpenDrawer = { scope.launch { drawerState.open() } },
                    onNavigateBack = viewModel::navigateBack,
                    onToggleSearch = viewModel::toggleSearch,
                    onSearchQueryChange = viewModel::updateSearchQuery,
                    onSelectSearchDestination = viewModel::navigateTo,
                  )
                }
              },
              bottomBar = {
                SukoonBottomNav(
                  currentDestination = state.currentDestination,
                  strings = strings,
                  isUrdu = prefs.isUrdu,
                  onSelectDestination = viewModel::navigateTo,
                )
              },
            ) { innerPadding ->
              Crossfade(
                targetState = state.currentDestination,
                animationSpec = tween(durationMillis = 160),
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                label = "screenTransition",
              ) { dest ->
                LazyColumn(
                  modifier = Modifier.fillMaxSize(),
                  contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
                ) {
                  item {
                    when (dest) {
                      SukoonDestination.HOME ->
                        DashboardScreen(
                          state = state,
                          strings = strings,
                          onNavigate = viewModel::navigateTo,
                          onNextQuote = viewModel::nextQuote,
                          onNextIslamicDay = viewModel::nextIslamicDay,
                          onToggleFavorite = viewModel::toggleFavoriteQuote,
                          onToggleSpeakQuote = viewModel::toggleSpeakActiveQuote,
                          onSpeakText = viewModel::speakText,
                          onInstantBoost = viewModel::triggerInstantBoost,
                          onDismissBoost = viewModel::dismissInstantBoost,
                          onAddWater = viewModel::updateWater,
                          onToggleMeal = viewModel::toggleMeal,
                          onAdjustSleep = viewModel::adjustSleep,
                          onLogMood = viewModel::logMood,
                        )

                      SukoonDestination.DIARY ->
                        PersonalDiaryScreen(
                          state = state,
                          strings = strings,
                          onAddEntry = viewModel::addJournalEntry,
                          onUpdateEntry = viewModel::updateJournalEntry,
                          onDeleteEntry = viewModel::deleteJournalEntry,
                          onVerifyPinAndUnlock = viewModel::verifyPinAndUnlock,
                          onLockNow = viewModel::lockJournalNow,
                        )

                      SukoonDestination.EXERCISE ->
                        ExerciseScreen(
                          state = state,
                          strings = strings,
                          onToggleExerciseTimer = viewModel::toggleExerciseTimer,
                          onSpeakExercise = viewModel::speakText,
                          onAddStretchMinutes = viewModel::addStretchMinutes,
                        )

                      SukoonDestination.MEDS ->
                        MedicationsScreen(
                          state = state,
                          strings = strings,
                          onAddMedication = viewModel::addMedication,
                          onUpdateMedication = viewModel::updateMedication,
                          onDeleteMedication = viewModel::deleteMedication,
                          onMarkTaken = viewModel::markMedicationTaken,
                          onPlayAlert = viewModel::playMedicationAlert,
                        )

                      SukoonDestination.SETTINGS ->
                        SettingsScreen(
                          state = state,
                          strings = strings,
                          onNavigate = viewModel::navigateTo,
                          onSaveProfile = viewModel::saveUserProfile,
                          onSelectSurfaceMode = viewModel::selectSurfaceMode,
                          onSelectAccent = viewModel::selectAccent,
                          onToggleLanguage = viewModel::toggleLanguage,
                          onToggleLargeText = viewModel::toggleLargeText,
                          onToggleAudio = viewModel::toggleAudioFeedback,
                          onToggleHaptics = viewModel::toggleHapticFeedback,
                          onToggleSimplified = viewModel::toggleSimplifiedLayout,
                          onSetTtsSpeed = viewModel::setTtsSpeed,
                          onSetNotificationsEnabled = viewModel::setNotificationsEnabled,
                          onSendSampleNotification = viewModel::sendSampleNotification,
                          onEnablePin = viewModel::enableOrChangePin,
                          onDisablePin = viewModel::disablePin,
                          buildBackupJson = viewModel::buildBackupJson,
                          onRestoreBackupJson = viewModel::restoreFromBackupJson,
                          onResetAllData = viewModel::resetAllLocalData,
                          onShowStatus = viewModel::setStatusBanner,
                        )

                      SukoonDestination.MEDITATION ->
                        MeditationScreen(
                          state = state,
                          strings = strings,
                          onToggleBreathing = viewModel::toggleBreathingTimer,
                          onSpeakText = viewModel::speakText,
                        )

                      SukoonDestination.MOTIVATION_COURSE ->
                        MotivationCourseScreen(
                          state = state,
                          strings = strings,
                          onToggleLessonCompleted = viewModel::toggleLessonCompleted,
                          onSpeakText = viewModel::speakText,
                        )

                      SukoonDestination.NOURISHMENT ->
                        NourishmentScreen(
                          state = state,
                          strings = strings,
                        )

                      SukoonDestination.MOOD_HISTORY ->
                        MoodHistoryScreen(
                          state = state,
                          strings = strings,
                          onLogMood = viewModel::logMood,
                        )

                      SukoonDestination.ISLAMIC_SERIES ->
                        IslamicSeriesScreen(
                          state = state,
                          strings = strings,
                          onSpeakText = viewModel::speakText,
                        )

                      SukoonDestination.ABOUT_APP ->
                        AboutAppScreen(strings = strings)

                      SukoonDestination.PRIVACY_SECURITY ->
                        PrivacySecurityScreen(
                          state = state,
                          strings = strings,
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
  }
}
