package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.data.content.AppStrings
import com.example.data.local.JournalEntryEntity
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.SukoonCard
import com.example.ui.theme.SukoonWell
import com.example.ui.viewmodel.SukoonUiState

@Composable
fun JournalCareScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onAddEntry: (title: String, body: String, moodTag: String, isPersonalWin: Boolean) -> Unit,
  onUpdateEntry: (JournalEntryEntity) -> Unit,
  onDeleteEntry: (Long) -> Unit,
  onVerifyPinAndUnlock: (String) -> Boolean,
  onLockNow: () -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val moodSummary: Map<String, Int> =
    state.recentMoods.groupingBy<com.example.data.local.MoodCheckInEntity, String> { it.moodKey }.eachCount()

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    if (moodSummary.isNotEmpty()) {
      SukoonCard {
        Text(
          text = strings.gentleRecap,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
        SukoonWell(modifier = Modifier.fillMaxWidth()) {
          moodSummary.entries.forEach { entry ->
            Text(
              text = "${moodLabel(entry.key, strings)}: ${entry.value}",
              style = MaterialTheme.typography.bodyMedium,
              color = tokens.inkMuted,
            )
          }
        }
      }
    }

    PersonalDiaryScreen(
      state = state,
      strings = strings,
      onAddEntry = onAddEntry,
      onUpdateEntry = onUpdateEntry,
      onDeleteEntry = onDeleteEntry,
      onVerifyPinAndUnlock = onVerifyPinAndUnlock,
      onLockNow = onLockNow,
    )
  }
}
