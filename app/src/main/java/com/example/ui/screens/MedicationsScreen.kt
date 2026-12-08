package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material3.AlertDialog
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.content.AppStrings
import com.example.data.local.MedicationReminderEntity
import com.example.data.local.SukoonDatabase
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.SukoonCard
import com.example.ui.theme.SukoonPrimaryButton
import com.example.ui.theme.SukoonRaisedButton
import com.example.ui.theme.SukoonWell
import com.example.ui.viewmodel.SukoonUiState

@Composable
fun MedicationsScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onAddMedication: (title: String, note: String, timeLabel: String) -> Unit,
  onUpdateMedication: (MedicationReminderEntity) -> Unit,
  onDeleteMedication: (Long) -> Unit,
  onMarkTaken: (MedicationReminderEntity) -> Unit,
  onPlayAlert: (MedicationReminderEntity) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val todayKey = SukoonDatabase.todayDateKey()
  var showAddDialog by remember { mutableStateOf(false) }
  var editingMed by remember { mutableStateOf<MedicationReminderEntity?>(null) }

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // Non-Medical Personal Notes Disclaimer Banner + Add Button
    SukoonCard {
      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Icon(
            imageVector = Icons.Filled.Info,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Text(
            text = strings.medsBanner,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.ink,
          )
        }
      }

      SukoonPrimaryButton(
        onClick = { showAddDialog = true },
        testTagName = "meds_add_entry_button",
        modifier = Modifier.fillMaxWidth(),
      ) {
        Icon(
          imageVector = Icons.Filled.Add,
          contentDescription = null,
          tint = tokens.onPrimary,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = strings.addMedication,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.onPrimary,
        )
      }
    }

    if (state.medications.isEmpty()) {
      SukoonCard {
        SukoonWell(modifier = Modifier.fillMaxWidth(), contentPadding = PaddingValues(18.dp)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.Medication,
              contentDescription = null,
              tint = tokens.accentText,
              modifier = Modifier.size(28.dp),
            )
            Text(
              text = strings.noMedsYet,
              style = MaterialTheme.typography.bodyMedium,
              color = tokens.inkMuted,
            )
          }
        }
      }
    } else {
      state.medications.forEach { med ->
        val isTaken = med.lastTakenDateKey == todayKey
        SukoonCard(modifier = Modifier.testTag("med_card_${med.id}")) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = med.title,
                style = MaterialTheme.typography.titleMedium,
                color = tokens.ink,
              )
              Text(
                text = med.timeLabel,
                style = MaterialTheme.typography.labelSmall,
                color = if (isTaken) tokens.success else tokens.accentText,
              )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
              IconButton(
                onClick = { editingMed = med },
                modifier = Modifier.defaultMinSize(48.dp, 48.dp).testTag("med_edit_${med.id}"),
              ) {
                Icon(
                  imageVector = Icons.Filled.Edit,
                  contentDescription = strings.editMedication,
                  tint = tokens.accentText,
                )
              }
              IconButton(
                onClick = { onDeleteMedication(med.id) },
                modifier = Modifier.defaultMinSize(48.dp, 48.dp).testTag("med_delete_${med.id}"),
              ) {
                Icon(
                  imageVector = Icons.Filled.Delete,
                  contentDescription = strings.delete,
                  tint = tokens.inkMuted,
                )
              }
            }
          }

          if (med.note.isNotBlank()) {
            SukoonWell(modifier = Modifier.fillMaxWidth()) {
              Text(
                text = med.note,
                style = MaterialTheme.typography.bodyMedium,
                color = tokens.ink,
              )
            }
          }

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            SukoonPrimaryButton(
              onClick = { onMarkTaken(med) },
              testTagName = "med_mark_taken_${med.id}",
              modifier = Modifier.weight(1f),
            ) {
              Icon(
                imageVector = Icons.Filled.CheckCircle,
                contentDescription = null,
                tint = tokens.onPrimary,
                modifier = Modifier.size(18.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = if (isTaken) strings.takenToday else strings.markTaken,
                style = MaterialTheme.typography.labelLarge,
                color = tokens.onPrimary,
              )
            }
            SukoonRaisedButton(
              onClick = { onPlayAlert(med) },
              testTagName = "med_alert_${med.id}",
            ) {
              Icon(
                imageVector = Icons.Filled.NotificationsActive,
                contentDescription = strings.audioCues,
                tint = tokens.accentText,
                modifier = Modifier.size(20.dp),
              )
            }
          }
        }
      }
    }
  }

  if (showAddDialog) {
    MedicationEditorDialog(
      dialogTitle = strings.addMedication,
      strings = strings,
      initialName = "",
      initialTime = "08:00 AM",
      initialNote = "",
      onDismiss = { showAddDialog = false },
      onConfirm = { name, time, note ->
        onAddMedication(name, note, time)
        showAddDialog = false
      },
    )
  }

  editingMed?.let { current ->
    MedicationEditorDialog(
      dialogTitle = strings.editMedication,
      strings = strings,
      initialName = current.title,
      initialTime = current.timeLabel,
      initialNote = current.note,
      onDismiss = { editingMed = null },
      onConfirm = { name, time, note ->
        onUpdateMedication(
          current.copy(
            title = name.trim(),
            timeLabel = time.trim().ifBlank { "08:00 AM" },
            note = note.trim(),
          )
        )
        editingMed = null
      },
    )
  }
}

@Composable
private fun MedicationEditorDialog(
  dialogTitle: String,
  strings: AppStrings,
  initialName: String,
  initialTime: String,
  initialNote: String,
  onDismiss: () -> Unit,
  onConfirm: (name: String, time: String, note: String) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  var name by remember { mutableStateOf(initialName) }
  var time by remember { mutableStateOf(initialTime) }
  var note by remember { mutableStateOf(initialNote) }

  AlertDialog(
    onDismissRequest = onDismiss,
    containerColor = tokens.dialogOpaqueBg,
    titleContentColor = tokens.ink,
    textContentColor = tokens.ink,
    title = { Text(dialogTitle) },
    text = {
      Column(
        modifier =
          Modifier
            .heightIn(max = 380.dp)
            .verticalScroll(rememberScrollState())
            .imePadding(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        OutlinedTextField(
          value = name,
          onValueChange = { name = it },
          label = { Text(strings.medNameHint) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth().testTag("med_dialog_name_input"),
        )
        OutlinedTextField(
          value = time,
          onValueChange = { time = it },
          label = { Text(strings.medTimeHint) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth().testTag("med_dialog_time_input"),
        )
        OutlinedTextField(
          value = note,
          onValueChange = { note = it },
          label = { Text(strings.medNoteHint) },
          minLines = 2,
          maxLines = 4,
          modifier = Modifier.fillMaxWidth().testTag("med_dialog_note_input"),
        )
      }
    },
    confirmButton = {
      TextButton(
        enabled = name.trim().isNotEmpty(),
        onClick = { onConfirm(name, time, note) },
      ) {
        Text(strings.save)
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) { Text(strings.cancel) }
    },
  )
}
