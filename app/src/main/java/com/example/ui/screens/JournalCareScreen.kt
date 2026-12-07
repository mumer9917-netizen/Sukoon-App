package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Backspace
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material.icons.filled.SaveAlt
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.content.AppStrings
import com.example.data.local.CaregiverProfileEntity
import com.example.data.local.SukoonDatabase
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.SukoonCard
import com.example.ui.theme.SukoonPrimaryButton
import com.example.ui.theme.SukoonRaisedButton
import com.example.ui.theme.SukoonWell
import com.example.ui.viewmodel.SukoonUiState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.launch

@Composable
fun JournalCareScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onAddJournalEntry: (String, String, Boolean) -> Unit,
  onDeleteJournalEntry: (Long) -> Unit,
  onSaveCaregiverProfile: (CaregiverProfileEntity) -> Unit,
  onEnablePin: (String) -> Unit,
  onDisablePin: () -> Unit,
  onVerifyPinAndUnlock: (String) -> Boolean,
  onLockNow: () -> Unit,
  buildBackupJson: suspend () -> String,
  onRestoreBackupJson: (String) -> Unit,
  onShowStatus: (String) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val context = LocalContext.current
  val scope = rememberCoroutineScope()
  val isUrdu = state.prefs.isUrdu

  var showAddNoteDialog by remember { mutableStateOf(false) }
  var showSetPinDialog by remember { mutableStateOf(false) }
  var showBackupDialog by remember { mutableStateOf(false) }
  var showEditCaregiverDialog by remember { mutableStateOf(false) }

  // SAF Export Launcher (Zero Storage Permissions Required)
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

  // SAF Restore Launcher (Zero Storage Permissions Required)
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

  // Local Offline PIN Lock Gate if enabled and not yet unlocked in session
  if (state.prefs.pinEnabled && !state.journalUnlockedInSession) {
    PinUnlockGate(
      strings = strings,
      onVerifyPin = onVerifyPinAndUnlock,
    )
    return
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

    // 1. Offline Personal Diary & Local PIN Lock
    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Icon(
            imageVector = if (state.prefs.pinEnabled) Icons.Filled.Lock else Icons.Filled.LockOpen,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(20.dp),
          )
          Text(
            text = strings.personalDiary,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
          )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
          if (state.prefs.pinEnabled) {
            SukoonRaisedButton(
              onClick = onLockNow,
              testTagName = "lock_diary_now_button",
            ) {
              Icon(
                imageVector = Icons.Filled.Lock,
                contentDescription = strings.pinLockOn,
                tint = tokens.accentText,
                modifier = Modifier.size(16.dp),
              )
            }
          }
          SukoonRaisedButton(
            onClick = {
              if (state.prefs.pinEnabled) onDisablePin() else showSetPinDialog = true
            },
            selected = state.prefs.pinEnabled,
            testTagName = "pin_lock_toggle_button",
          ) {
            Text(
              text = if (state.prefs.pinEnabled) strings.pinLockOn else strings.pinLockOff,
              style = MaterialTheme.typography.labelSmall,
              color = tokens.ink,
            )
          }
        }
      }

      if (state.journalEntries.isEmpty()) {
        SukoonWell(modifier = Modifier.fillMaxWidth()) {
          Text(
            text = strings.noEntriesYet,
            style = MaterialTheme.typography.bodyMedium,
            color = tokens.inkMuted,
          )
        }
      } else {
        val dateFmt = remember { SimpleDateFormat("dd MMM • hh:mm a", Locale.getDefault()) }
        state.journalEntries.take(6).forEach { entry ->
          SukoonWell(modifier = Modifier.fillMaxWidth()) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Text(
                  text = dateFmt.format(Date(entry.createdAt)),
                  style = MaterialTheme.typography.labelSmall,
                  color = tokens.inkMuted,
                )
                if (entry.isPersonalWin) {
                  Icon(
                    imageVector = Icons.Filled.EmojiEvents,
                    contentDescription = strings.personalWinBadge,
                    tint = tokens.accentText,
                    modifier = Modifier.size(14.dp),
                  )
                }
              }
              IconButton(
                onClick = { onDeleteJournalEntry(entry.id) },
                modifier = Modifier.size(28.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.DeleteOutline,
                  contentDescription = "Delete",
                  tint = tokens.inkMuted,
                  modifier = Modifier.size(16.dp),
                )
              }
            }
            Text(
              text = entry.body,
              style = MaterialTheme.typography.bodyMedium,
              color = tokens.ink,
            )
          }
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        SukoonPrimaryButton(
          onClick = { showAddNoteDialog = true },
          testTagName = "journal_add_note_button",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.EditNote,
            contentDescription = null,
            tint = tokens.onPrimary,
            modifier = Modifier.size(20.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = strings.addNote,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.onPrimary,
          )
        }
        SukoonRaisedButton(
          onClick = { showBackupDialog = true },
          testTagName = "journal_backup_button",
        ) {
          Text(
            text = strings.backupRestore,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.ink,
          )
        }
      }
    }

    // 2. Caregiver & Health Handover Summary
    val caregiver = state.caregiverProfile
    val calmCount = state.recentWellness.count { it.moodKey == "CALM" || it.calmSessionsCompleted > 0 }
    val totalDays = state.recentWellness.size.coerceAtLeast(1)
    val medsSummary =
      state.medications.joinToString(" • ") { med ->
        val name = if (isUrdu) med.titleUr else med.titleEn
        "$name (${med.timeLabel})"
      }

    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = strings.caregiverHandover,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Text(
            text = strings.offlineSummary,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.accentText,
          )
          IconButton(
            onClick = { showEditCaregiverDialog = true },
            modifier = Modifier.testTag("edit_caregiver_button"),
          ) {
            Icon(
              imageVector = Icons.Filled.Edit,
              contentDescription = strings.editCaregiver,
              tint = tokens.accentText,
              modifier = Modifier.size(18.dp),
            )
          }
        }
      }

      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = strings.recentMoodTrend,
              style = MaterialTheme.typography.labelSmall,
              color = tokens.inkMuted,
            )
            Text(
              text =
                if (isUrdu) "${moodLabel(state.todayWellness.moodKey, strings)} ($calmCount / $totalDays دن)"
                else "${moodLabel(state.todayWellness.moodKey, strings)} ($calmCount of $totalDays days)",
              style = MaterialTheme.typography.titleMedium,
              color = tokens.ink,
            )
          }
          Icon(
            imageVector = Icons.Filled.TrendingUp,
            contentDescription = null,
            tint = tokens.success,
            modifier = Modifier.size(24.dp),
          )
        }
      }

      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = strings.medsAndAllergies,
          style = MaterialTheme.typography.labelSmall,
          color = tokens.inkMuted,
        )
        Text(
          text = medsSummary.ifBlank { "-" },
          style = MaterialTheme.typography.bodyMedium,
          color = tokens.ink,
        )
        Text(
          text = "${strings.allergyPrefix} ${if (isUrdu) caregiver.allergiesUr else caregiver.allergiesEn}",
          style = MaterialTheme.typography.labelSmall,
          color = tokens.warning,
        )
        val notes = if (isUrdu) caregiver.specialNotesUr else caregiver.specialNotesEn
        if (notes.isNotBlank()) {
          Text(
            text = "${strings.specialNotesLabel} $notes",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )
        }
      }

      // Emergency & Family Contact
      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
            val relation =
              if (isUrdu) caregiver.emergencyRelationUr else caregiver.emergencyRelationEn
            Text(
              text = "${strings.familyContact} ($relation)",
              style = MaterialTheme.typography.labelSmall,
              color = tokens.inkMuted,
            )
            Text(
              text = "${caregiver.emergencyName} • ${caregiver.emergencyPhone}",
              style = MaterialTheme.typography.titleMedium,
              color = tokens.ink,
            )
          }
          SukoonPrimaryButton(
            onClick = {
              val dialIntent =
                Intent(Intent.ACTION_DIAL, Uri.parse("tel:${caregiver.emergencyPhone}"))
              context.startActivity(dialIntent)
            },
            testTagName = "call_emergency_contact_button",
          ) {
            Icon(
              imageVector = Icons.Filled.Call,
              contentDescription = strings.callContact,
              tint = tokens.onPrimary,
              modifier = Modifier.size(20.dp),
            )
          }
        }
      }
    }
  }

  // Add Diary Note Dialog
  if (showAddNoteDialog) {
    var noteText by remember { mutableStateOf("") }
    var isWin by remember { mutableStateOf(false) }

    AlertDialog(
      onDismissRequest = { showAddNoteDialog = false },
      title = { Text(strings.addNote) },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = noteText,
            onValueChange = { noteText = it },
            placeholder = { Text(strings.writeNoteHint) },
            minLines = 3,
            modifier = Modifier.fillMaxWidth(),
          )
          Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = isWin, onCheckedChange = { isWin = it })
            Text(strings.markAsWin)
          }
        }
      },
      confirmButton = {
        TextButton(
          onClick = {
            if (noteText.isNotBlank()) {
              onAddJournalEntry(noteText, state.todayWellness.moodKey, isWin)
              showAddNoteDialog = false
            }
          }
        ) {
          Text(strings.save)
        }
      },
      dismissButton = {
        TextButton(onClick = { showAddNoteDialog = false }) { Text(strings.cancel) }
      },
    )
  }

  // Set 4-Digit Local PIN Dialog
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

  // Local Backup & Restore Dialog
  if (showBackupDialog) {
    AlertDialog(
      onDismissRequest = { showBackupDialog = false },
      title = { Text(strings.backupRestore) },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          SukoonPrimaryButton(
            onClick = {
              showBackupDialog = false
              val fileName = "sukoon_backup_${SukoonDatabase.todayDateKey()}.json"
              exportLauncher.launch(fileName)
            },
            testTagName = "export_backup_button",
            modifier = Modifier.fillMaxWidth(),
          ) {
            Icon(Icons.Filled.SaveAlt, contentDescription = null, tint = tokens.onPrimary)
            Spacer(modifier = Modifier.width(8.dp))
            Text(strings.exportBackup, color = tokens.onPrimary)
          }
          SukoonRaisedButton(
            onClick = {
              showBackupDialog = false
              restoreLauncher.launch(arrayOf("application/json", "*/*"))
            },
            testTagName = "restore_backup_button",
            modifier = Modifier.fillMaxWidth(),
          ) {
            Icon(Icons.Filled.UploadFile, contentDescription = null, tint = tokens.accentText)
            Spacer(modifier = Modifier.width(8.dp))
            Text(strings.restoreBackup, color = tokens.ink)
          }
        }
      },
      confirmButton = {
        TextButton(onClick = { showBackupDialog = false }) { Text(strings.cancel) }
      },
    )
  }

  // Edit Caregiver & User Profile Dialog
  if (showEditCaregiverDialog) {
    val current = state.caregiverProfile
    var userName by remember { mutableStateOf(if (isUrdu) current.userNameUr else current.userNameEn) }
    var allergies by remember { mutableStateOf(if (isUrdu) current.allergiesUr else current.allergiesEn) }
    var notes by remember { mutableStateOf(if (isUrdu) current.specialNotesUr else current.specialNotesEn) }
    var emergencyName by remember { mutableStateOf(current.emergencyName) }
    var emergencyPhone by remember { mutableStateOf(current.emergencyPhone) }

    AlertDialog(
      onDismissRequest = { showEditCaregiverDialog = false },
      title = { Text(strings.editCaregiver) },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          OutlinedTextField(
            value = userName,
            onValueChange = { userName = it },
            label = { Text(if (isUrdu) "نام" else "Your Name") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
          )
          OutlinedTextField(
            value = allergies,
            onValueChange = { allergies = it },
            label = { Text(strings.allergyPrefix) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
          )
          OutlinedTextField(
            value = notes,
            onValueChange = { notes = it },
            label = { Text(strings.specialNotesLabel) },
            modifier = Modifier.fillMaxWidth(),
          )
          OutlinedTextField(
            value = emergencyName,
            onValueChange = { emergencyName = it },
            label = { Text(strings.familyContact) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
          )
          OutlinedTextField(
            value = emergencyPhone,
            onValueChange = { emergencyPhone = it },
            label = { Text(if (isUrdu) "فون نمبر" else "Phone Number") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
          )
        }
      },
      confirmButton = {
        TextButton(
          onClick = {
            val updated =
              if (isUrdu) {
                current.copy(
                  userNameUr = userName.ifBlank { current.userNameUr },
                  allergiesUr = allergies,
                  specialNotesUr = notes,
                  emergencyName = emergencyName,
                  emergencyPhone = emergencyPhone,
                )
              } else {
                current.copy(
                  userNameEn = userName.ifBlank { current.userNameEn },
                  allergiesEn = allergies,
                  specialNotesEn = notes,
                  emergencyName = emergencyName,
                  emergencyPhone = emergencyPhone,
                )
              }
            onSaveCaregiverProfile(updated)
            showEditCaregiverDialog = false
          }
        ) {
          Text(strings.save)
        }
      },
      dismissButton = {
        TextButton(onClick = { showEditCaregiverDialog = false }) { Text(strings.cancel) }
      },
    )
  }
}

@Composable
private fun PinUnlockGate(
  strings: AppStrings,
  onVerifyPin: (String) -> Boolean,
) {
  val tokens = LocalSukoonTokens.current
  var enteredPin by remember { mutableStateOf("") }
  var hasError by remember { mutableStateOf(false) }

  SukoonCard {
    Column(
      modifier = Modifier.fillMaxWidth(),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Icon(
        imageVector = Icons.Filled.Lock,
        contentDescription = null,
        tint = tokens.accentText,
        modifier = Modifier.size(36.dp),
      )
      Text(
        text = strings.unlockTitle,
        style = MaterialTheme.typography.headlineMedium,
        color = tokens.ink,
        textAlign = TextAlign.Center,
      )
      Text(
        text = strings.unlockSubtitle,
        style = MaterialTheme.typography.bodyMedium,
        color = tokens.inkMuted,
        textAlign = TextAlign.Center,
      )

      SukoonWell(contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)) {
        Text(
          text = "•".repeat(enteredPin.length).padEnd(4, '○'),
          style = MaterialTheme.typography.displaySmall,
          color = tokens.ink,
        )
      }

      if (hasError) {
        Text(
          text = strings.wrongPin,
          style = MaterialTheme.typography.labelSmall,
          color = tokens.warning,
        )
      }

      val rows = listOf(listOf("1", "2", "3"), listOf("4", "5", "6"), listOf("7", "8", "9"))
      rows.forEach { row ->
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          row.forEach { digit ->
            SukoonRaisedButton(
              onClick = {
                hasError = false
                if (enteredPin.length < 4) {
                  val next = enteredPin + digit
                  enteredPin = next
                  if (next.length == 4) {
                    if (!onVerifyPin(next)) {
                      hasError = true
                      enteredPin = ""
                    }
                  }
                }
              },
              testTagName = "pin_key_$digit",
              modifier = Modifier.weight(1f),
            ) {
              Text(
                text = digit,
                style = MaterialTheme.typography.titleMedium,
                color = tokens.ink,
              )
            }
          }
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonRaisedButton(
          onClick = {
            enteredPin = ""
            hasError = false
          },
          modifier = Modifier.weight(1f),
        ) {
          Text(strings.clear, style = MaterialTheme.typography.labelSmall, color = tokens.inkMuted)
        }
        SukoonRaisedButton(
          onClick = {
            hasError = false
            if (enteredPin.length < 4) {
              val next = enteredPin + "0"
              enteredPin = next
              if (next.length == 4 && !onVerifyPin(next)) {
                hasError = true
                enteredPin = ""
              }
            }
          },
          testTagName = "pin_key_0",
          modifier = Modifier.weight(1f),
        ) {
          Text("0", style = MaterialTheme.typography.titleMedium, color = tokens.ink)
        }
        SukoonRaisedButton(
          onClick = {
            if (enteredPin.isNotEmpty()) enteredPin = enteredPin.dropLast(1)
          },
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.Backspace,
            contentDescription = strings.clear,
            tint = tokens.inkMuted,
            modifier = Modifier.size(18.dp),
          )
        }
      }
    }
  }
}
