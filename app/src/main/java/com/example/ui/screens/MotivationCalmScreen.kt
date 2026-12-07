package com.example.ui.screens

import android.content.Intent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.NavigateNext
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.content.AppStrings
import com.example.data.content.QuotePeriod
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.NotoSansArabicFamily
import com.example.ui.theme.SukoonCard
import com.example.ui.theme.SukoonPrimaryButton
import com.example.ui.theme.SukoonRaisedButton
import com.example.ui.theme.SukoonWell
import com.example.ui.viewmodel.BreathingPhase
import com.example.ui.viewmodel.SukoonUiState

@Composable
fun MotivationCalmScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onSelectPeriod: (QuotePeriod) -> Unit,
  onNextQuote: () -> Unit,
  onToggleFavorite: () -> Unit,
  onToggleSpeak: () -> Unit,
  onSetTtsSpeed: (Float) -> Unit,
  onToggleBreathing: () -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val context = LocalContext.current
  val quote = state.activeQuote
  val isSaved = quote.id in state.favoriteQuoteIds
  var showWinsDialog by remember { mutableStateOf(false) }

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // 1. Morning / Evening Resilience & Offline TTS Card
    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          SukoonRaisedButton(
            onClick = { onSelectPeriod(QuotePeriod.MORNING) },
            selected = state.selectedPeriod == QuotePeriod.MORNING,
            testTagName = "period_morning_button",
          ) {
            Text(
              text = strings.morning,
              style = MaterialTheme.typography.labelSmall,
              color = if (state.selectedPeriod == QuotePeriod.MORNING) tokens.ink else tokens.inkMuted,
            )
          }
          SukoonRaisedButton(
            onClick = { onSelectPeriod(QuotePeriod.EVENING) },
            selected = state.selectedPeriod == QuotePeriod.EVENING,
            testTagName = "period_evening_button",
          ) {
            Text(
              text = strings.evening,
              style = MaterialTheme.typography.labelSmall,
              color = if (state.selectedPeriod == QuotePeriod.EVENING) tokens.ink else tokens.inkMuted,
            )
          }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
          SukoonRaisedButton(
            onClick = onToggleFavorite,
            selected = isSaved,
            testTagName = "quote_favorite_button",
          ) {
            Icon(
              imageVector = if (isSaved) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
              contentDescription = strings.favoriteSaved,
              tint = if (isSaved) tokens.accentText else tokens.inkMuted,
              modifier = Modifier.size(18.dp),
            )
          }
          SukoonRaisedButton(
            onClick = {
              val shareText = "${quote.textEn}\n\n${quote.textUr}\n\n— Sukoon"
              val intent =
                Intent(Intent.ACTION_SEND).apply {
                  type = "text/plain"
                  putExtra(Intent.EXTRA_TEXT, shareText)
                }
              context.startActivity(Intent.createChooser(intent, strings.share))
            },
            testTagName = "quote_share_button",
          ) {
            Icon(
              imageVector = Icons.Filled.Share,
              contentDescription = strings.share,
              tint = tokens.inkMuted,
              modifier = Modifier.size(18.dp),
            )
          }
        }
      }

      // Bilingual Quote Well (English + clean readable standard Urdu)
      SukoonWell(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(16.dp),
      ) {
        Text(
          text = "\"${quote.textEn}\"",
          style = MaterialTheme.typography.headlineMedium,
          color = tokens.ink,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = quote.textUr,
          style =
            MaterialTheme.typography.titleMedium.copy(
              fontFamily = NotoSansArabicFamily,
            ),
          color = tokens.inkMuted,
          modifier = Modifier.fillMaxWidth(),
        )
      }

      // TTS Play/Stop + Speed controls + Next Quote
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        SukoonPrimaryButton(
          onClick = onToggleSpeak,
          testTagName = "motivation_tts_button",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = if (state.isSpeaking) Icons.Filled.Stop else Icons.Filled.PlayArrow,
            contentDescription = null,
            tint = tokens.onPrimary,
            modifier = Modifier.size(20.dp),
          )
          Spacer(modifier = Modifier.size(6.dp))
          Text(
            text = if (state.isSpeaking) strings.stopAudio else strings.listen,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.onPrimary,
          )
        }

        SukoonRaisedButton(
          onClick = { onSetTtsSpeed(0.75f) },
          selected = state.prefs.ttsSpeed == 0.75f,
          testTagName = "tts_speed_slow",
        ) {
          Text(
            text = "0.75x",
            style = MaterialTheme.typography.labelSmall,
            color = if (state.prefs.ttsSpeed == 0.75f) tokens.ink else tokens.inkMuted,
          )
        }
        SukoonRaisedButton(
          onClick = { onSetTtsSpeed(1.0f) },
          selected = state.prefs.ttsSpeed == 1.0f,
          testTagName = "tts_speed_normal",
        ) {
          Text(
            text = "1.0x",
            style = MaterialTheme.typography.labelSmall,
            color = if (state.prefs.ttsSpeed == 1.0f) tokens.ink else tokens.inkMuted,
          )
        }
        SukoonRaisedButton(
          onClick = onNextQuote,
          testTagName = "next_quote_button",
        ) {
          Icon(
            imageVector = Icons.Filled.NavigateNext,
            contentDescription = strings.nextQuote,
            tint = tokens.accentText,
            modifier = Modifier.size(20.dp),
          )
        }
      }
    }

    // 2. Tactile Breathing Dial & Calm Timer
    val breathing = state.breathing
    val targetScale =
      when (breathing.phase) {
        BreathingPhase.INHALE -> 1.12f
        BreathingPhase.HOLD -> 1.12f
        BreathingPhase.EXHALE -> 0.88f
        BreathingPhase.READY -> 1.0f
      }
    val dialScale by animateFloatAsState(
      targetValue = targetScale,
      animationSpec = tween(durationMillis = 900),
      label = "breathingDialScale",
    )
    val phaseText =
      when (breathing.phase) {
        BreathingPhase.INHALE -> "${strings.phaseInhale} (${breathing.phaseSecondsLeft}s)"
        BreathingPhase.HOLD -> "${strings.phaseHold} (${breathing.phaseSecondsLeft}s)"
        BreathingPhase.EXHALE -> "${strings.phaseExhale} (${breathing.phaseSecondsLeft}s)"
        BreathingPhase.READY -> strings.phaseReady
      }
    val mins = breathing.totalSecondsRemaining / 60
    val secs = breathing.totalSecondsRemaining % 60
    val timerFormatted = "%02d:%02d".format(mins, secs)

    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = strings.guidedBreathing,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
        Text(
          text =
            if (state.prefs.audioFeedback || state.prefs.hapticFeedback)
              "${strings.audioCues} • ${strings.hapticCues}"
            else strings.phaseReady,
          style = MaterialTheme.typography.labelSmall,
          color = tokens.accentText,
        )
      }

      Box(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        contentAlignment = Alignment.Center,
      ) {
        // Outer recessed well ring
        Box(
          modifier =
            Modifier
              .size(164.dp)
              .scale(dialScale)
              .clip(CircleShape)
              .background(Brush.verticalGradient(listOf(tokens.wellTop, tokens.wellBottom)))
              .border(2.dp, tokens.accentText.copy(alpha = 0.55f), CircleShape)
              .padding(12.dp),
          contentAlignment = Alignment.Center,
        ) {
          // Inner raised tactile dial
          Column(
            modifier =
              Modifier
                .size(140.dp)
                .clip(CircleShape)
                .background(Brush.verticalGradient(listOf(tokens.cardTop, tokens.cardBottom)))
                .border(1.dp, tokens.cardBorder, CircleShape),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
          ) {
            Text(
              text = phaseText,
              style = MaterialTheme.typography.titleMedium,
              color = tokens.accentText,
              textAlign = TextAlign.Center,
            )
            Text(
              text = timerFormatted,
              style = MaterialTheme.typography.displaySmall,
              color = tokens.ink,
            )
          }
        }
      }

      Text(
        text = strings.breathingSub,
        style = MaterialTheme.typography.bodyMedium,
        color = tokens.inkMuted,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth(),
      )

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        SukoonPrimaryButton(
          onClick = onToggleBreathing,
          testTagName = "start_calm_breathing_button",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = if (breathing.isRunning) Icons.Filled.Stop else Icons.Filled.Air,
            contentDescription = null,
            tint = tokens.onPrimary,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.size(6.dp))
          Text(
            text = if (breathing.isRunning) strings.stopCalm else strings.startCalm,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.onPrimary,
          )
        }

        SukoonRaisedButton(
          onClick = { showWinsDialog = true },
          testTagName = "my_wins_button",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.Bolt,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.size(6.dp))
          Text(
            text = strings.myWins,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.ink,
          )
        }
      }
    }

    // 3. Gentle Weekly Recap (No harsh scoring or failure states)
    val recentCount = state.recentWellness.size.coerceAtLeast(1)
    val moodDays = state.recentWellness.count { it.moodKey.isNotBlank() }.coerceAtLeast(1)
    val calmDays = state.recentWellness.count { it.calmSessionsCompleted > 0 || it.moodKey == "CALM" }
    val mealsCompleted =
      state.recentWellness.sumOf {
        (if (it.nashtaDone) 1 else 0) + (if (it.lunchDone) 1 else 0) + (if (it.dinnerDone) 1 else 0)
      }
    val routinePercent = ((mealsCompleted.toFloat() / (recentCount * 3f)) * 100f).toInt().coerceIn(50, 100)

    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = strings.gentleRecap,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
        Text(
          text = strings.steadyKind,
          style = MaterialTheme.typography.labelSmall,
          color = tokens.success,
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        RecapStatTile(
          value = "$moodDays/${recentCount.coerceAtMost(7)}",
          label = strings.moodDays,
          modifier = Modifier.weight(1f),
        )
        RecapStatTile(
          value = "$routinePercent%",
          label = strings.routine,
          modifier = Modifier.weight(1f),
        )
        RecapStatTile(
          value = "$calmDays",
          label = strings.calmDays,
          modifier = Modifier.weight(1f),
        )
      }
    }
  }

  if (showWinsDialog) {
    AlertDialog(
      onDismissRequest = { showWinsDialog = false },
      title = { Text(text = strings.myWins) },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          val wins = state.personalWins
          if (wins.isEmpty()) {
            Text(text = strings.noEntriesYet)
          } else {
            wins.take(5).forEach { win ->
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
      },
      confirmButton = {
        TextButton(onClick = { showWinsDialog = false }) {
          Text(text = strings.cancel)
        }
      },
    )
  }
}

@Composable
private fun RecapStatTile(
  value: String,
  label: String,
  modifier: Modifier = Modifier,
) {
  val tokens = LocalSukoonTokens.current
  SukoonWell(
    modifier = modifier,
    cornerRadius = 14.dp,
    contentPadding = PaddingValues(10.dp),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth(),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
      Text(
        text = value,
        style = MaterialTheme.typography.headlineMedium,
        color = tokens.ink,
      )
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall,
        color = tokens.inkMuted,
        textAlign = TextAlign.Center,
      )
    }
  }
}
