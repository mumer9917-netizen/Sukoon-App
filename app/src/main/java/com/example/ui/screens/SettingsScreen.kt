package com.example.ui.screens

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Contrast
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.SaveAlt
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material.icons.filled.ViewAgenda
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.AppStrings
import com.example.data.local.AccentOption
import com.example.data.local.SukoonDatabase
import com.example.data.local.SurfaceMode
import com.example.ui.theme.AccentJewelPicker
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.SukoonCard
import com.example.ui.theme.SukoonPrimaryButton
import com.example.ui.theme.SukoonRaisedButton
import com.example.ui.theme.SukoonWell
import com.example.ui.viewmodel.SukoonUiState
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onSelectSurfaceMode: (SurfaceMode) -> Unit,
  onSelectAccent: (AccentOption) -> Unit,
  onToggleLanguage: () -> Unit,
  onToggleLargeText: () -> Unit,
  onToggleAudio: () -> Unit,
  onToggleHaptics: () -> Unit,
  onToggleSimplified: () -> Unit,
  onSetTtsSpeed: (Float) -> Unit,
  onEnablePin: (String) -> Unit,
  onDisablePin: () -> Unit,
  buildBackupJson: suspend () -> String,
  onRestoreBackupJson: (String) -> Unit,
  onShowStatus: (String) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val prefs = state.prefs
  val isUrdu = prefs.isUrdu
  val context = LocalContext.current
  val scope = rememberCoroutineScope()
  var showSetPinDialog by remember { mutableStateOf(false) }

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

    // 1. Brand Logo & App Identity Card
    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Image(
          painter = painterResource(id = R.drawable.img_sukoon_logo_1796648302744),
          contentDescription = strings.aboutSukoon,
          contentScale = ContentScale.Crop,
          modifier =
            Modifier
              .size(64.dp)
              .clip(RoundedCornerShape(16.dp))
              .border(1.dp, tokens.cardBorder, RoundedCornerShape(16.dp)),
        )
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            text = strings.aboutSukoon,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
          )
          Text(
            text = strings.appVersionLabel,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )
        }
      }
    }

    // 2. Light Mode / Dark Mode / High Contrast Selector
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

    // 3. Accent Color Jewel Picker
    AccentJewelPicker(
      strings = strings,
      selected = prefs.accent,
      onSelect = onSelectAccent,
    )

    // 4. Language & Accessibility Profile
    SukoonCard {
      Text(
        text = strings.a11yTitle,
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

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonRaisedButton(
          onClick = onToggleLargeText,
          selected = prefs.largeText,
          testTagName = "settings_large_text",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.FormatSize,
            contentDescription = null,
            tint = if (prefs.largeText) tokens.accentText else tokens.inkMuted,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = strings.largeText,
            style = MaterialTheme.typography.labelSmall,
            color = if (prefs.largeText) tokens.ink else tokens.inkMuted,
          )
        }
        SukoonRaisedButton(
          onClick = onToggleSimplified,
          selected = prefs.simplifiedLayout,
          testTagName = "settings_simplified_layout",
          modifier = Modifier.weight(1f),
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
            style = MaterialTheme.typography.labelSmall,
            color = if (prefs.simplifiedLayout) tokens.ink else tokens.inkMuted,
          )
        }
      }
    }

    // 5. Voice & Sensory Feedback
    SukoonCard {
      Text(
        text = strings.voiceAndFeedback,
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
            imageVector = Icons.Filled.VolumeUp,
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

    // 6. Privacy PIN Lock & Local Backup
    SukoonCard {
      Text(
        text = strings.privacyAndBackup,
        style = MaterialTheme.typography.titleMedium,
        color = tokens.ink,
      )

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
            text = strings.backupRestore,
            style = MaterialTheme.typography.labelLarge,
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
    }
  }

  if (showSetPinDialog) {
    var pinInput by remember { mutableStateOf("") }
    AlertDialog(
      onDismissRequest = { showSetPinDialog = false },
      title = { Text(strings.setPinTitle) },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text(strings.enter4Digits, style = MaterialTheme.typography.bodyMedium)
          OutlinedTextField(
            value = pinInput,
            onValueChange = { next ->
              if (next.length <= 4 && next.all { it.isDigit() }) pinInput = next
            },
            label = { Text("PIN (4 digits)") },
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
}
