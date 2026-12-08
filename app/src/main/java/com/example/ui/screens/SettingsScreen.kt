package com.example.ui.screens

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Contrast
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FontDownload
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Policy
import androidx.compose.material.icons.filled.SaveAlt
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material.icons.filled.ViewAgenda
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.AppStrings
import com.example.data.local.AccentOption
import com.example.data.local.AccessibilityCategory
import com.example.data.local.EnglishFontOption
import com.example.data.local.FontSizeOption
import com.example.data.local.SukoonDatabase
import com.example.data.local.SurfaceMode
import com.example.ui.theme.AccentJewelPicker
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.SukoonCard
import com.example.ui.theme.SukoonDestination
import com.example.ui.theme.SukoonPrimaryButton
import com.example.ui.theme.SukoonRaisedButton
import com.example.ui.theme.SukoonWell
import com.example.ui.theme.englishFontFamilyFor
import com.example.ui.viewmodel.SukoonUiState
import com.example.util.ReminderScheduler
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onNavigate: (SukoonDestination) -> Unit,
  onSaveProfile: (name: String, dob: String, healthNote: String, category: AccessibilityCategory) -> Unit,
  onSelectSurfaceMode: (SurfaceMode) -> Unit,
  onSelectAccent: (AccentOption) -> Unit,
  onToggleLanguage: () -> Unit,
  onSelectFontSize: (FontSizeOption) -> Unit,
  onSelectEnglishFont: (EnglishFontOption) -> Unit,
  onToggleAudio: () -> Unit,
  onToggleHaptics: () -> Unit,
  onToggleSimplified: () -> Unit,
  onSetTtsSpeed: (Float) -> Unit,
  onSetNotificationsEnabled: (Boolean) -> Unit,
  onSendSampleNotification: () -> Unit,
  onEnablePin: (String) -> Unit,
  onDisablePin: () -> Unit,
  buildBackupJson: suspend () -> String,
  onRestoreBackupJson: (String) -> Unit,
  onResetAllData: () -> Unit,
  onShowStatus: (String?) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val prefs = state.prefs
  val isUrdu = prefs.isUrdu
  val context = LocalContext.current
  val scope = rememberCoroutineScope()

  var showEditProfileDialog by remember { mutableStateOf(false) }
  var showSetPinDialog by remember { mutableStateOf(false) }
  var showResetConfirmDialog by remember { mutableStateOf(false) }
  var hasNotifPermission by remember {
    mutableStateOf(ReminderScheduler.hasNotificationPermission(context))
  }

  val notifPermissionLauncher =
    rememberLauncherForActivityResult(
      contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
      hasNotifPermission = granted || ReminderScheduler.hasNotificationPermission(context)
      if (hasNotifPermission) {
        onSetNotificationsEnabled(true)
        onShowStatus(strings.notificationsActive)
      }
    }

  val exportLauncher =
    rememberLauncherForActivityResult(
      contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
      if (uri != null) {
        scope.launch {
          runCatching {
            val json = buildBackupJson()
            context.contentResolver.openOutputStream(uri)?.use { out ->
              out.write(json.toByteArray(Charsets.UTF_8))
            }
          }.onSuccess {
            onShowStatus(if (isUrdu) "مقامی بیک اپ محفوظ ہو گیا" else "Local JSON backup exported")
          }.onFailure {
            onShowStatus(if (isUrdu) "بیک اپ محفوظ نہ ہو سکا" else "Backup export failed")
          }
        }
      }
    }

  val restoreLauncher =
    rememberLauncherForActivityResult(
      contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
      if (uri != null) {
        scope.launch {
          runCatching {
            context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() }
              ?: ""
          }.onSuccess { json ->
            if (json.isNotBlank()) onRestoreBackupJson(json)
          }.onFailure {
            onShowStatus(if (isUrdu) "فائل پڑھی نہ جا سکی" else "Could not read backup file")
          }
        }
      }
    }

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    state.statusBannerMessage?.let { banner ->
      SukoonCard(cornerRadius = 16.dp, contentPadding = PaddingValues(12.dp)) {
        Text(
          text = banner,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.accentText,
        )
      }
    }

    // 1. Personal Profile
    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.Person,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(20.dp),
          )
          Text(
            text = strings.profileSection,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
          )
        }
        Spacer(modifier = Modifier.width(8.dp))
        SukoonRaisedButton(
          onClick = { showEditProfileDialog = true },
          testTagName = "settings_edit_profile_button",
        ) {
          Icon(
            imageVector = Icons.Filled.Edit,
            contentDescription = strings.editProfile,
            tint = tokens.accentText,
            modifier = Modifier.size(16.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = strings.editProfile,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.ink,
          )
        }
      }

      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = "${strings.fullNameLabel}: ${prefs.userName}",
          style = MaterialTheme.typography.bodyMedium,
          color = tokens.ink,
        )
        if (prefs.userDob.isNotBlank()) {
          Text(
            text = "${strings.dobLabel}: ${prefs.userDob}",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )
        }
        Text(
          text = "${strings.tailoredForPrefix} ${strings.categoryTitle(prefs.accessibilityCategory)}",
          style = MaterialTheme.typography.labelSmall,
          color = tokens.accentText,
        )
        if (prefs.healthConditionNote.isNotBlank()) {
          Text(
            text = "${strings.healthConditionLabel}: ${prefs.healthConditionNote}",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )
        }
      }
    }

    // 2. Appearance & Themes
    SukoonCard {
      Text(
        text = strings.appearanceSection,
        style = MaterialTheme.typography.titleMedium,
        color = tokens.ink,
      )
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonRaisedButton(
          onClick = { onSelectSurfaceMode(SurfaceMode.TACTILE_LIGHT) },
          selected = prefs.surfaceMode == SurfaceMode.TACTILE_LIGHT,
          testTagName = "settings_light_mode_button",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.LightMode,
            contentDescription = strings.lightMode,
            tint =
              if (prefs.surfaceMode == SurfaceMode.TACTILE_LIGHT) tokens.accentText
              else tokens.inkMuted,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = strings.lightMode,
            style = MaterialTheme.typography.labelLarge,
            color =
              if (prefs.surfaceMode == SurfaceMode.TACTILE_LIGHT) tokens.ink else tokens.inkMuted,
          )
        }

        SukoonRaisedButton(
          onClick = { onSelectSurfaceMode(SurfaceMode.AMOLED_GLASS) },
          selected = prefs.surfaceMode == SurfaceMode.AMOLED_GLASS,
          testTagName = "settings_dark_mode_button",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.DarkMode,
            contentDescription = strings.darkMode,
            tint =
              if (prefs.surfaceMode == SurfaceMode.AMOLED_GLASS) tokens.accentText
              else tokens.inkMuted,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = strings.darkMode,
            style = MaterialTheme.typography.labelLarge,
            color =
              if (prefs.surfaceMode == SurfaceMode.AMOLED_GLASS) tokens.ink else tokens.inkMuted,
          )
        }
      }

      SukoonRaisedButton(
        onClick = {
          onSelectSurfaceMode(
            if (prefs.surfaceMode == SurfaceMode.HIGH_CONTRAST) SurfaceMode.AMOLED_GLASS
            else SurfaceMode.HIGH_CONTRAST
          )
        },
        selected = prefs.surfaceMode == SurfaceMode.HIGH_CONTRAST,
        testTagName = "settings_high_contrast_button",
        modifier = Modifier.fillMaxWidth(),
      ) {
        Icon(
          imageVector = Icons.Filled.Contrast,
          contentDescription = strings.highContrast,
          tint =
            if (prefs.surfaceMode == SurfaceMode.HIGH_CONTRAST) tokens.accentText
            else tokens.inkMuted,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = strings.highContrast,
          style = MaterialTheme.typography.labelLarge,
          color =
            if (prefs.surfaceMode == SurfaceMode.HIGH_CONTRAST) tokens.ink else tokens.inkMuted,
        )
      }
    }

    AccentJewelPicker(
      strings = strings,
      selected = prefs.accent,
      onSelect = onSelectAccent,
    )

    // 3. Language
    SukoonCard {
      Text(
        text = strings.languageSection,
        style = MaterialTheme.typography.titleMedium,
        color = tokens.ink,
      )
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonRaisedButton(
          onClick = { if (isUrdu) onToggleLanguage() },
          selected = !isUrdu,
          testTagName = "settings_lang_en",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.Translate,
            contentDescription = null,
            tint = if (!isUrdu) tokens.accentText else tokens.inkMuted,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "English",
            style = MaterialTheme.typography.labelLarge,
            color = if (!isUrdu) tokens.ink else tokens.inkMuted,
          )
        }
        SukoonRaisedButton(
          onClick = { if (!isUrdu) onToggleLanguage() },
          selected = isUrdu,
          testTagName = "settings_lang_ur",
          modifier = Modifier.weight(1f),
        ) {
          Text(
            text = "اردو",
            style = MaterialTheme.typography.labelLarge,
            color = if (isUrdu) tokens.ink else tokens.inkMuted,
          )
        }
      }
    }

    // 4. Global Font Size (Small / Medium / Large) & 5. English Font Style (3 Options)
    SukoonCard {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Icon(
          imageVector = Icons.Filled.FormatSize,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(20.dp),
        )
        Text(
          text = strings.fontSizeSection,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        listOf(
          Triple(FontSizeOption.SMALL, strings.fontSizeSmall, "settings_font_small"),
          Triple(FontSizeOption.MEDIUM, strings.fontSizeMedium, "settings_font_medium"),
          Triple(FontSizeOption.LARGE, strings.fontSizeLarge, "settings_font_large"),
        ).forEach { (option, label, tag) ->
          val selected = prefs.fontSize == option
          SukoonRaisedButton(
            onClick = { onSelectFontSize(option) },
            selected = selected,
            testTagName = tag,
            modifier = Modifier.weight(1f),
          ) {
            Text(
              text = label,
              style = MaterialTheme.typography.labelSmall,
              color = if (selected) tokens.ink else tokens.inkMuted,
            )
          }
        }
      }

      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Icon(
          imageVector = Icons.Filled.FontDownload,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(20.dp),
        )
        Text(
          text = strings.englishFontSection,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
      }

      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf(
          Triple(EnglishFontOption.NOTO_SANS, strings.englishFontNoto, "settings_en_font_noto"),
          Triple(
            EnglishFontOption.PLUS_JAKARTA_SANS,
            strings.englishFontJakarta,
            "settings_en_font_jakarta",
          ),
          Triple(
            EnglishFontOption.MERRIWEATHER,
            strings.englishFontMerriweather,
            "settings_en_font_merriweather",
          ),
        ).forEach { (option, label, tag) ->
          val selected = prefs.englishFont == option
          SukoonRaisedButton(
            onClick = { onSelectEnglishFont(option) },
            selected = selected,
            testTagName = tag,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Text(
              text = label,
              style =
                MaterialTheme.typography.labelLarge.copy(
                  fontFamily = englishFontFamilyFor(option)
                ),
              color = if (selected) tokens.ink else tokens.inkMuted,
            )
          }
        }
      }
    }

    // 6. Accessibility & 7. Audio, Vibration & Voice Speed
    SukoonCard {
      Text(
        text = strings.accessibilitySection,
        style = MaterialTheme.typography.titleMedium,
        color = tokens.ink,
      )

      SukoonRaisedButton(
        onClick = onToggleSimplified,
        selected = prefs.simplifiedLayout,
        testTagName = "settings_simplified_layout",
        modifier = Modifier.fillMaxWidth(),
      ) {
        Icon(
          imageVector = Icons.Filled.ViewAgenda,
          contentDescription = null,
          tint = if (prefs.simplifiedLayout) tokens.accentText else tokens.inkMuted,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = strings.simplifiedView,
          style = MaterialTheme.typography.labelLarge,
          color = if (prefs.simplifiedLayout) tokens.ink else tokens.inkMuted,
        )
      }

      Text(
        text = strings.audioVibrationSection,
        style = MaterialTheme.typography.titleMedium,
        color = tokens.ink,
      )

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonRaisedButton(
          onClick = onToggleAudio,
          selected = prefs.audioFeedback,
          testTagName = "settings_audio_toggle",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
            contentDescription = null,
            tint = if (prefs.audioFeedback) tokens.accentText else tokens.inkMuted,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = strings.audioCues,
            style = MaterialTheme.typography.labelSmall,
            color = if (prefs.audioFeedback) tokens.ink else tokens.inkMuted,
          )
        }
        SukoonRaisedButton(
          onClick = onToggleHaptics,
          selected = prefs.hapticFeedback,
          testTagName = "settings_haptics_toggle",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.Vibration,
            contentDescription = null,
            tint = if (prefs.hapticFeedback) tokens.accentText else tokens.inkMuted,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = strings.hapticCues,
            style = MaterialTheme.typography.labelSmall,
            color = if (prefs.hapticFeedback) tokens.ink else tokens.inkMuted,
          )
        }
      }

      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = strings.ttsSpeedLabel,
          style = MaterialTheme.typography.labelSmall,
          color = tokens.inkMuted,
        )
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          listOf(0.75f to "0.75x", 1.0f to "1.0x", 1.25f to "1.25x").forEach { (speed, label) ->
            SukoonRaisedButton(
              onClick = { onSetTtsSpeed(speed) },
              selected = prefs.ttsSpeed == speed,
              testTagName = "settings_tts_speed_$label",
              modifier = Modifier.weight(1f),
            ) {
              Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = if (prefs.ttsSpeed == speed) tokens.ink else tokens.inkMuted,
              )
            }
          }
        }
      }
    }

    // 8. Daily Wellness Reminders (3 Automated Local Notifications)
    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = strings.notificationsSection,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
          modifier = Modifier.weight(1f),
        )
        Icon(
          imageVector =
            if (prefs.notificationsEnabled && hasNotifPermission)
              Icons.Filled.NotificationsActive
            else Icons.Filled.Notifications,
          contentDescription = strings.notificationsSection,
          tint = tokens.accentText,
          modifier = Modifier.size(20.dp),
        )
      }

      Text(
        text = strings.threeDailyRemindersDesc,
        style = MaterialTheme.typography.bodyMedium,
        color = tokens.inkMuted,
      )

      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        Text(strings.reminderMorningLabel, style = MaterialTheme.typography.labelSmall, color = tokens.ink)
        Text(strings.reminderAfternoonLabel, style = MaterialTheme.typography.labelSmall, color = tokens.ink)
        Text(strings.reminderEveningLabel, style = MaterialTheme.typography.labelSmall, color = tokens.ink)
      }

      val remindersReady = prefs.notificationsEnabled && hasNotifPermission
      SukoonPrimaryButton(
        onClick = {
          if (remindersReady) {
            onSetNotificationsEnabled(false)
          } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !hasNotifPermission) {
            notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
          } else {
            onSetNotificationsEnabled(true)
            onShowStatus(strings.notificationsActive)
          }
        },
        testTagName = "settings_notifications_toggle",
        modifier = Modifier.fillMaxWidth(),
      ) {
        Text(
          text = if (remindersReady) strings.notificationsActive else strings.allowNotifications,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.onPrimary,
        )
      }

      if (remindersReady) {
        SukoonRaisedButton(
          onClick = onSendSampleNotification,
          testTagName = "settings_send_test_notification",
          modifier = Modifier.fillMaxWidth(),
        ) {
          Text(
            text = strings.sendSampleNotification,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.ink,
          )
        }
      }
    }

    // 9. Privacy & Offline Security
    SukoonCard {
      Text(
        text = strings.privacyBackupSection,
        style = MaterialTheme.typography.titleMedium,
        color = tokens.ink,
      )

      SukoonRaisedButton(
        onClick = { onNavigate(SukoonDestination.PRIVACY_SECURITY) },
        testTagName = "settings_open_privacy_security",
        modifier = Modifier.fillMaxWidth(),
      ) {
        Icon(
          imageVector = Icons.Filled.Policy,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = strings.pagePrivacySecurity,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.ink,
        )
      }

      SukoonRaisedButton(
        onClick = {
          if (prefs.pinEnabled) onDisablePin() else showSetPinDialog = true
        },
        selected = prefs.pinEnabled,
        testTagName = "settings_pin_toggle",
        modifier = Modifier.fillMaxWidth(),
      ) {
        Icon(
          imageVector = if (prefs.pinEnabled) Icons.Filled.Lock else Icons.Filled.LockOpen,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = if (prefs.pinEnabled) strings.pinLockOn else strings.pinLockOff,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.ink,
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonPrimaryButton(
          onClick = {
            exportLauncher.launch("sukoon_backup_${SukoonDatabase.todayDateKey()}.json")
          },
          testTagName = "settings_export_backup",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.SaveAlt,
            contentDescription = null,
            tint = tokens.onPrimary,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = strings.exportBackup,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.onPrimary,
          )
        }

        SukoonRaisedButton(
          onClick = { restoreLauncher.launch(arrayOf("application/json", "*/*")) },
          testTagName = "settings_restore_backup",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.UploadFile,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = strings.restoreBackup,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.ink,
          )
        }
      }

      SukoonRaisedButton(
        onClick = { showResetConfirmDialog = true },
        testTagName = "settings_reset_all_data",
        modifier = Modifier.fillMaxWidth(),
      ) {
        Icon(
          imageVector = Icons.Filled.DeleteForever,
          contentDescription = strings.resetAllData,
          tint = tokens.warning,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = strings.resetAllData,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.warning,
        )
      }
    }

    // 10. About Application
    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Image(
          painter = painterResource(id = R.drawable.img_sukoon_logo_1796648302744),
          contentDescription = strings.appTitle,
          contentScale = ContentScale.Crop,
          modifier =
            Modifier
              .size(52.dp)
              .clip(RoundedCornerShape(14.dp))
              .border(1.dp, tokens.cardBorder, RoundedCornerShape(14.dp)),
        )
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
          Text(
            text = strings.appTitle,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
          )
          Text(
            text = "${strings.appVersionLabel} • ${strings.creatorName}",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.accentText,
          )
        }
      }

      SukoonRaisedButton(
        onClick = { onNavigate(SukoonDestination.ABOUT_APP) },
        testTagName = "settings_open_about_app",
        modifier = Modifier.fillMaxWidth(),
      ) {
        Icon(
          imageVector = Icons.Filled.Info,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = strings.pageAboutApp,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.ink,
        )
      }
    }
  }

  // Edit Profile Dialog (Opaque Background + Keyboard Aware)
  if (showEditProfileDialog) {
    var editName by remember { mutableStateOf(prefs.userName) }
    var editDob by remember { mutableStateOf(prefs.userDob) }
    var editHealthNote by remember { mutableStateOf(prefs.healthConditionNote) }
    var editCategory by remember { mutableStateOf(prefs.accessibilityCategory) }
    var showDobPicker by remember { mutableStateOf(false) }

    AlertDialog(
      onDismissRequest = { showEditProfileDialog = false },
      containerColor = tokens.dialogOpaqueBg,
      titleContentColor = tokens.ink,
      textContentColor = tokens.ink,
      title = { Text(strings.editProfile) },
      text = {
        Column(
          modifier =
            Modifier
              .heightIn(max = 420.dp)
              .verticalScroll(rememberScrollState())
              .imePadding(),
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          OutlinedTextField(
            value = editName,
            onValueChange = { editName = it },
            label = { Text(strings.fullNameLabel) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
          )
          SukoonRaisedButton(
            onClick = { showDobPicker = true },
            selected = editDob.isNotBlank(),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Icon(
              imageVector = Icons.Filled.CalendarMonth,
              contentDescription = strings.dobLabel,
              tint = tokens.accentText,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = editDob.ifBlank { strings.dobSelectHint },
              style = MaterialTheme.typography.bodyMedium,
              color = tokens.ink,
            )
          }
          OutlinedTextField(
            value = editHealthNote,
            onValueChange = { editHealthNote = it },
            label = { Text(strings.healthConditionLabel) },
            placeholder = { Text(strings.healthConditionHint) },
            minLines = 2,
            maxLines = 3,
            modifier = Modifier.fillMaxWidth(),
          )
          Text(
            text = strings.categoryHeading,
            style = MaterialTheme.typography.labelLarge,
          )
          AccessibilityCategorySelector(
            strings = strings,
            selected = editCategory,
            onSelect = { editCategory = it },
          )
        }
      },
      confirmButton = {
        TextButton(
          enabled = editName.trim().isNotEmpty(),
          onClick = {
            onSaveProfile(editName, editDob, editHealthNote, editCategory)
            showEditProfileDialog = false
          },
        ) {
          Text(strings.save)
        }
      },
      dismissButton = {
        TextButton(onClick = { showEditProfileDialog = false }) { Text(strings.cancel) }
      },
    )

    if (showDobPicker) {
      val pickerState = rememberDatePickerState()
      DatePickerDialog(
        onDismissRequest = { showDobPicker = false },
        confirmButton = {
          TextButton(
            onClick = {
              pickerState.selectedDateMillis?.let { millis ->
                editDob = SimpleDateFormat("dd MMM yyyy", Locale.US).format(Date(millis))
              }
              showDobPicker = false
            }
          ) {
            Text(strings.save)
          }
        },
        dismissButton = {
          TextButton(onClick = { showDobPicker = false }) { Text(strings.cancel) }
        },
      ) {
        DatePicker(state = pickerState)
      }
    }
  }

  // Set 4-Digit PIN Dialog (Opaque + Keyboard Aware)
  if (showSetPinDialog) {
    var pinInput by remember { mutableStateOf("") }
    AlertDialog(
      onDismissRequest = { showSetPinDialog = false },
      containerColor = tokens.dialogOpaqueBg,
      titleContentColor = tokens.ink,
      textContentColor = tokens.ink,
      title = { Text(strings.setPinTitle) },
      text = {
        Column(
          modifier = Modifier.imePadding(),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Text(strings.enter4Digits, style = MaterialTheme.typography.bodyMedium)
          OutlinedTextField(
            value = pinInput,
            onValueChange = { next ->
              if (next.length <= 4 && next.all { it.isDigit() }) pinInput = next
            },
            label = { Text(strings.enter4Digits) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
          )
        }
      },
      confirmButton = {
        TextButton(
          onClick = {
            if (pinInput.length == 4) {
              onEnablePin(pinInput)
              showSetPinDialog = false
            }
          }
        ) {
          Text(strings.save)
        }
      },
      dismissButton = {
        TextButton(onClick = { showSetPinDialog = false }) { Text(strings.cancel) }
      },
    )
  }

  // Clear / Reset All Data Confirmation Dialog (Opaque)
  if (showResetConfirmDialog) {
    AlertDialog(
      onDismissRequest = { showResetConfirmDialog = false },
      containerColor = tokens.dialogOpaqueBg,
      titleContentColor = tokens.ink,
      textContentColor = tokens.ink,
      title = { Text(strings.resetConfirmTitle) },
      text = { Text(strings.resetConfirmBody) },
      confirmButton = {
        TextButton(
          onClick = {
            showResetConfirmDialog = false
            onResetAllData()
          }
        ) {
          Text(strings.resetConfirmAction, color = tokens.warning)
        }
      },
      dismissButton = {
        TextButton(onClick = { showResetConfirmDialog = false }) { Text(strings.cancel) }
      },
    )
  }
}
