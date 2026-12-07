package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.data.content.AppStrings
import com.example.data.local.JournalEntryEntity
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.SukoonCard
import com.example.ui.theme.SukoonPrimaryButton
import com.example.ui.theme.SukoonRaisedButton
import com.example.ui.theme.SukoonWell
import com.example.ui.viewmodel.SukoonUiState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun PersonalDiaryScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onAddEntry: (title: String, body: String, moodTag: String, isPersonalWin: Boolean) -> Unit,
  onUpdateEntry: (JournalEntryEntity) -> Unit,
  onDeleteEntry: (Long) -> Unit,
  onVerifyPinAndUnlock: (String) -> Boolean,
  onLockNow: () -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val isUrdu = state.prefs.isUrdu
  val dateFormatter = remember { SimpleDateFormat("dd MMM yyyy • hh:mm a", Locale.US) }

  var showAddDialog by remember { mutableStateOf(false) }
  var editingEntry by remember { mutableStateOf<JournalEntryEntity?>(null) }
  var filterWinsOnly by remember { mutableStateOf(false) }
  var pinAttempt by remember { mutableStateOf("") }
  var pinError by remember { mutableStateOf(false) }

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    if (state.prefs.pinEnabled && !state.journalUnlockedInSession) {
      SukoonCard {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Icon(
            imageVector = Icons.Filled.Lock,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(28.dp),
          )
          Column {
            Text(
              text = strings.unlockTitle,
              style = MaterialTheme.typography.titleMedium,
              color = tokens.ink,
            )
            Text(
              text = strings.unlockSubtitle,
              style = MaterialTheme.typography.labelSmall,
              color = tokens.inkMuted,
            )
          }
        }

        OutlinedTextField(
          value = pinAttempt,
          onValueChange = { next ->
            if (next.length <= 4 && next.all { it.isDigit() }) {
              pinAttempt = next
              pinError = false
            }
          },
          label = { Text(strings.unlockSubtitle) },
          singleLine = true,
          visualTransformation = PasswordVisualTransformation(),
          modifier = Modifier.fillMaxWidth().testTag("diary_unlock_pin_input"),
        )

        if (pinError) {
          Text(
            text = strings.wrongPin,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.warning,
          )
        }

        SukoonPrimaryButton(
          onClick = {
            if (onVerifyPinAndUnlock(pinAttempt)) {
              pinAttempt = ""
              pinError = false
            } else {
              pinError = true
            }
          },
          testTagName = "diary_unlock_button",
          modifier = Modifier.fillMaxWidth(),
        ) {
          Icon(
            imageVector = Icons.Filled.LockOpen,
            contentDescription = null,
            tint = tokens.onPrimary,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = if (isUrdu) "ڈائری کھولیں" else "Unlock Diary",
            style = MaterialTheme.typography.labelLarge,
            color = tokens.onPrimary,
          )
        }
      }
      return
    }

    // Header Actions Card
    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = strings.personalDiary,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
          )
          Text(
            text =
              if (isUrdu) "${state.journalEntries.size} محفوظ تحریریں"
              else "${state.journalEntries.size} saved entries",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )
        }
        if (state.prefs.pinEnabled) {
          SukoonRaisedButton(
            onClick = onLockNow,
            testTagName = "diary_lock_now_button",
          ) {
            Icon(
              imageVector = Icons.Filled.Lock,
              contentDescription = strings.pinLockOn,
              tint = tokens.accentText,
              modifier = Modifier.size(18.dp),
            )
          }
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonPrimaryButton(
          onClick = { showAddDialog = true },
          testTagName = "diary_new_entry_button",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = null,
            tint = tokens.onPrimary,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = strings.addEntry,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.onPrimary,
          )
        }

        SukoonRaisedButton(
          onClick = { filterWinsOnly = !filterWinsOnly },
          selected = filterWinsOnly,
          testTagName = "diary_filter_wins_button",
        ) {
          Icon(
            imageVector = Icons.Filled.EmojiEvents,
            contentDescription = strings.personalWinBadge,
            tint = if (filterWinsOnly) tokens.accentText else tokens.inkMuted,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = strings.personalWinBadge,
            style = MaterialTheme.typography.labelSmall,
            color = if (filterWinsOnly) tokens.ink else tokens.inkMuted,
          )
        }
      }
    }

    val visibleEntries =
      if (filterWinsOnly) state.journalEntries.filter { it.isPersonalWin }
      else state.journalEntries

    if (visibleEntries.isEmpty()) {
      SukoonCard {
        SukoonWell(modifier = Modifier.fillMaxWidth(), contentPadding = PaddingValues(16.dp)) {
          Text(
            text = strings.noEntriesYet,
            style = MaterialTheme.typography.bodyMedium,
            color = tokens.inkMuted,
          )
        }
      }
    } else {
      visibleEntries.forEach { entry ->
        SukoonCard(modifier = Modifier.testTag("diary_entry_card_${entry.id}")) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Column(modifier = Modifier.weight(1f)) {
              if (entry.title.isNotBlank()) {
                Text(
                  text = entry.title,
                  style = MaterialTheme.typography.titleMedium,
                  color = tokens.ink,
                )
              }
              Text(
                text = dateFormatter.format(Date(entry.createdAt)),
                style = MaterialTheme.typography.labelSmall,
                color = tokens.accentText,
              )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
              if (entry.isPersonalWin) {
                Icon(
                  imageVector = Icons.Filled.EmojiEvents,
                  contentDescription = strings.personalWinBadge,
                  tint = tokens.success,
                  modifier = Modifier.size(20.dp),
                )
              }
              IconButton(
                onClick = { editingEntry = entry },
                modifier = Modifier.defaultMinSize(48.dp, 48.dp).testTag("diary_edit_${entry.id}"),
              ) {
                Icon(
                  imageVector = Icons.Filled.Edit,
                  contentDescription = strings.editEntry,
                  tint = tokens.accentText,
                )
              }
              IconButton(
                onClick = { onDeleteEntry(entry.id) },
                modifier = Modifier.defaultMinSize(48.dp, 48.dp).testTag("diary_delete_${entry.id}"),
              ) {
                Icon(
                  imageVector = Icons.Filled.Delete,
                  contentDescription = strings.delete,
                  tint = tokens.inkMuted,
                )
              }
            }
          }

          SukoonWell(modifier = Modifier.fillMaxWidth()) {
            Text(
              text = entry.body,
              style = MaterialTheme.typography.bodyMedium,
              color = tokens.ink,
            )
          }

          Text(
            text = "${strings.moodLoggedPrefix} ${moodLabel(entry.moodTag, strings)}",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )
        }
      }
    }
  }

  if (showAddDialog) {
    DiaryEntryEditorDialog(
      dialogTitle = strings.addEntry,
      strings = strings,
      initialTitle = "",
      initialBody = "",
      initialMoodTag = state.todayWellness.moodKey,
      initialIsWin = false,
      onDismiss = { showAddDialog = false },
      onConfirm = { title, body, mood, isWin ->
        onAddEntry(title, body, mood, isWin)
        showAddDialog = false
      },
    )
  }

  editingEntry?.let { current ->
    DiaryEntryEditorDialog(
      dialogTitle = strings.editEntry,
      strings = strings,
      initialTitle = current.title,
      initialBody = current.body,
      initialMoodTag = current.moodTag,
      initialIsWin = current.isPersonalWin,
      onDismiss = { editingEntry = null },
      onConfirm = { title, body, mood, isWin ->
        onUpdateEntry(
          current.copy(
            title = title.trim(),
            body = body.trim(),
            moodTag = mood,
            isPersonalWin = isWin,
          )
        )
        editingEntry = null
      },
    )
  }
}

@Composable
private fun DiaryEntryEditorDialog(
  dialogTitle: String,
  strings: AppStrings,
  initialTitle: String,
  initialBody: String,
  initialMoodTag: String,
  initialIsWin: Boolean,
  onDismiss: () -> Unit,
  onConfirm: (title: String, body: String, moodTag: String, isWin: Boolean) -> Unit,
) {
  var title by remember { mutableStateOf(initialTitle) }
  var body by remember { mutableStateOf(initialBody) }
  var isWin by remember { mutableStateOf(initialIsWin) }

  AlertDialog(
    onDismissRequest = onDismiss,
    title = { Text(dialogTitle) },
    text = {
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedTextField(
          value = title,
          onValueChange = { title = it },
          label = { Text(strings.entryTitleHint) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth().testTag("diary_editor_title"),
        )
        OutlinedTextField(
          value = body,
          onValueChange = { body = it },
          label = { Text(strings.writeNoteHint) },
          minLines = 3,
          maxLines = 6,
          modifier = Modifier.fillMaxWidth().testTag("diary_editor_body"),
        )
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Checkbox(
            checked = isWin,
            onCheckedChange = { isWin = it },
          )
          Text(
            text = strings.markAsWin,
            style = MaterialTheme.typography.bodyMedium,
          )
        }
      }
    },
    confirmButton = {
      TextButton(
        enabled = body.trim().isNotEmpty(),
        onClick = { onConfirm(title, body, initialMoodTag, isWin) },
      ) {
        Text(strings.save)
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) { Text(strings.cancel) }
    },
  )
}
