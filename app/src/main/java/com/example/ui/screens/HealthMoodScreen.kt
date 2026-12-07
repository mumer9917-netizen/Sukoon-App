package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.data.content.AppStrings
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.SukoonCard
import com.example.ui.theme.SukoonRaisedButton
import com.example.ui.theme.SukoonWell
import com.example.ui.viewmodel.SukoonUiState

@Composable
fun HealthMoodScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onAddWater: () -> Unit,
  onAdjustSleep: (Int) -> Unit,
  onLogMood: (String) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val sleepHours = state.todayWellness.sleepMinutes / 60
  val sleepMins = state.todayWellness.sleepMinutes % 60

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = strings.water,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
        Icon(
          imageVector = Icons.Filled.WaterDrop,
          contentDescription = strings.water,
          tint = tokens.accentText,
          modifier = Modifier.size(20.dp),
        )
      }
      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = "${state.todayWellness.waterGlasses} / ${state.todayWellness.targetWaterGlasses}",
          style = MaterialTheme.typography.displaySmall,
          color = tokens.ink,
        )
      }
      SukoonRaisedButton(
        onClick = onAddWater,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Icon(
          imageVector = Icons.Filled.Add,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = strings.addGlass,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.ink,
        )
      }
    }

    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = strings.restLabel,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
        Icon(
          imageVector = Icons.Filled.Bedtime,
          contentDescription = strings.restLabel,
          tint = tokens.accentText,
          modifier = Modifier.size(20.dp),
        )
      }
      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = "${sleepHours}h ${sleepMins}m",
          style = MaterialTheme.typography.headlineMedium,
          color = tokens.ink,
        )
      }
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonRaisedButton(
          onClick = { onAdjustSleep(-30) },
          modifier = Modifier.weight(1f),
        ) {
          Text("-30m", style = MaterialTheme.typography.labelSmall, color = tokens.ink)
        }
        SukoonRaisedButton(
          onClick = { onAdjustSleep(30) },
          modifier = Modifier.weight(1f),
        ) {
          Text("+30m", style = MaterialTheme.typography.labelSmall, color = tokens.ink)
        }
      }
    }

    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = strings.moodHeading,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
        Icon(
          imageVector = Icons.Filled.Spa,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(20.dp),
        )
      }
      val moodOptions: List<Pair<String, String>> =
        listOf(
          "CALM" to strings.moodCalm,
          "TIRED" to strings.moodTired,
          "DETERMINED" to strings.moodDetermined,
          "OVERWHELMED" to strings.moodOverwhelmed,
        )
      moodOptions.chunked(2).forEach { pairRow ->
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          pairRow.forEach { (key, label) ->
            SukoonRaisedButton(
              onClick = { onLogMood(key) },
              selected = state.todayWellness.moodKey == key,
              modifier = Modifier.weight(1f),
            ) {
              Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = tokens.ink,
              )
            }
          }
        }
      }
    }
  }
}
