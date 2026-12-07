package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.data.content.AppStrings
import com.example.data.content.QuotePeriod
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.NotoNastaliqUrduFamily
import com.example.ui.theme.NotoSansFamily
import com.example.ui.theme.SukoonCard
import com.example.ui.theme.SukoonPrimaryButton
import com.example.ui.theme.SukoonRaisedButton
import com.example.ui.theme.SukoonWell
import com.example.ui.viewmodel.SukoonUiState

@Composable
fun MotivationCalmScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onSelectPeriod: (QuotePeriod) -> Unit,
  onNextQuote: () -> Unit,
  onToggleSpeak: () -> Unit,
  onToggleBreathing: () -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val isUrdu = state.prefs.isUrdu
  val quote = state.activeQuote
  val quoteFontFamily = if (isUrdu) NotoNastaliqUrduFamily else NotoSansFamily

  val calmDaysCount =
    state.recentWellness.count { it.moodKey == "CALM" || it.calmSessionsCompleted > 0 }
  val moodDaysCount = state.recentWellness.size
  val routineCount =
    state.recentWellness.count { it.nashtaDone || it.lunchDone || it.dinnerDone || it.waterGlasses > 0 }

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonRaisedButton(
          onClick = { onSelectPeriod(QuotePeriod.MORNING) },
          selected = state.selectedPeriod == QuotePeriod.MORNING,
          modifier = Modifier.weight(1f),
        ) {
          Text(strings.morning, style = MaterialTheme.typography.labelLarge, color = tokens.ink)
        }
        SukoonRaisedButton(
          onClick = { onSelectPeriod(QuotePeriod.EVENING) },
          selected = state.selectedPeriod == QuotePeriod.EVENING,
          modifier = Modifier.weight(1f),
        ) {
          Text(strings.evening, style = MaterialTheme.typography.labelLarge, color = tokens.ink)
        }
      }

      SukoonWell(modifier = Modifier.fillMaxWidth(), contentPadding = PaddingValues(16.dp)) {
        Text(
          text = if (isUrdu) quote.textUr else quote.textEn,
          style = MaterialTheme.typography.headlineMedium.copy(fontFamily = quoteFontFamily),
          color = tokens.ink,
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonPrimaryButton(
          onClick = onToggleSpeak,
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = if (state.isSpeaking) Icons.Filled.Stop else Icons.Filled.VolumeUp,
            contentDescription = strings.listen,
            tint = tokens.onPrimary,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = if (state.isSpeaking) strings.stopAudio else strings.listen,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.onPrimary,
          )
        }
        SukoonRaisedButton(
          onClick = onNextQuote,
          modifier = Modifier.weight(1f),
        ) {
          Text(strings.nextQuote, style = MaterialTheme.typography.labelLarge, color = tokens.ink)
        }
      }
    }

    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = strings.gentleRecap,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
          )
          Text(
            text = strings.steadyKind,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )
        }
        Icon(
          imageVector = Icons.Filled.Spa,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(20.dp),
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonWell(modifier = Modifier.weight(1f)) {
          Text(
            text = "$calmDaysCount",
            style = MaterialTheme.typography.displaySmall,
            color = tokens.ink,
          )
          Text(
            text = strings.calmDays,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )
        }
        SukoonWell(modifier = Modifier.weight(1f)) {
          Text(
            text = "$moodDaysCount",
            style = MaterialTheme.typography.displaySmall,
            color = tokens.ink,
          )
          Text(
            text = strings.moodDays,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )
        }
        SukoonWell(modifier = Modifier.weight(1f)) {
          Text(
            text = "$routineCount",
            style = MaterialTheme.typography.displaySmall,
            color = tokens.ink,
          )
          Text(
            text = strings.routine,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )
        }
      }

      SukoonRaisedButton(
        onClick = onToggleBreathing,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Text(
          text = if (state.breathing.isRunning) strings.stopCalm else strings.startCalm,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.ink,
        )
      }
    }

    SukoonCard {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Icon(
          imageVector = Icons.Filled.EmojiEvents,
          contentDescription = strings.myWins,
          tint = tokens.success,
          modifier = Modifier.size(20.dp),
        )
        Text(
          text = "${strings.myWins} (${state.personalWins.size})",
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
      }
      if (state.personalWins.isEmpty()) {
        Text(
          text = strings.noEntriesYet,
          style = MaterialTheme.typography.bodyMedium,
          color = tokens.inkMuted,
        )
      } else {
        state.personalWins.take(3).forEach { win ->
          SukoonWell(modifier = Modifier.fillMaxWidth()) {
            Text(
              text = win.body,
              style = MaterialTheme.typography.bodyMedium,
              color = tokens.ink,
            )
          }
        }
      }
    }
  }
}
