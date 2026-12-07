package com.example.ui.screens

import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Cyclone
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.content.AppStrings
import com.example.data.content.QuotePeriod
import com.example.data.local.AccentOption
import com.example.ui.theme.AccentJewelPicker
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.SukoonCard
import com.example.ui.theme.SukoonPrimaryButton
import com.example.ui.theme.SukoonRaisedButton
import com.example.ui.theme.SukoonWell
import com.example.ui.viewmodel.BreathingPhase
import com.example.ui.viewmodel.SukoonUiState

@Composable
fun DashboardScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onSelectAccent: (AccentOption) -> Unit,
  onSelectPeriod: (QuotePeriod) -> Unit,
  onNextQuote: () -> Unit,
  onToggleFavorite: () -> Unit,
  onToggleSpeakQuote: () -> Unit,
  onInstantBoost: () -> Unit,
  onDismissBoost: () -> Unit,
  onToggleBreathing: () -> Unit,
  onAddWater: () -> Unit,
  onToggleMeal: (String) -> Unit,
  onAdjustSleep: (Int) -> Unit,
  onLogMood: (String) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val context = LocalContext.current
  val isUrdu = state.prefs.isUrdu
  val simplified = state.prefs.simplifiedLayout
  val quote = state.activeQuote
  val isSaved = quote.id in state.favoriteQuoteIds

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // 1. Tactile Accent Color Selector
    if (!simplified) {
      AccentJewelPicker(
        strings = strings,
        selected = state.prefs.accent,
        onSelect = onSelectAccent,
      )
    }

    // Instant Boost Grounding Card (when active)
    AnimatedVisibility(visible = state.activeBoostPrompt != null) {
      state.activeBoostPrompt?.let { prompt ->
        SukoonCard(modifier = Modifier.testTag("instant_boost_card")) {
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
                imageVector = Icons.Filled.Bolt,
                contentDescription = null,
                tint = tokens.accentText,
              )
              Text(
                text = if (isUrdu) prompt.titleUr else prompt.titleEn,
                style = MaterialTheme.typography.titleMedium,
                color = tokens.ink,
              )
            }
            IconButton(
              onClick = onDismissBoost,
              modifier = Modifier.testTag("dismiss_boost_button"),
            ) {
              Icon(
                imageVector = Icons.Filled.Close,
                contentDescription = strings.cancel,
                tint = tokens.inkMuted,
              )
            }
          }
          SukoonWell(modifier = Modifier.fillMaxWidth()) {
            Text(
              text = if (isUrdu) prompt.bodyUr else prompt.bodyEn,
              style = MaterialTheme.typography.bodyMedium,
              color = tokens.ink,
            )
          }
          SukoonPrimaryButton(
            onClick = onInstantBoost,
            testTagName = "another_boost_button",
            modifier = Modifier.fillMaxWidth(),
          ) {
            Text(
              text = strings.nextQuote,
              style = MaterialTheme.typography.labelLarge,
              color = tokens.onPrimary,
            )
          }
        }
      }
    }

    // 2. Daily Companion Motivation & Instant Boost
    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonRaisedButton(
          onClick = { onSelectPeriod(QuotePeriod.MORNING) },
          selected = state.selectedPeriod == QuotePeriod.MORNING,
          testTagName = "quote_period_morning",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.WbSunny,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = strings.morning,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.ink,
          )
        }
        SukoonRaisedButton(
          onClick = { onSelectPeriod(QuotePeriod.EVENING) },
          selected = state.selectedPeriod == QuotePeriod.EVENING,
          testTagName = "quote_period_evening",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.NightsStay,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = strings.evening,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.ink,
          )
        }
      }

      SukoonWell(modifier = Modifier.fillMaxWidth(), contentPadding = PaddingValues(16.dp)) {
        Text(
          text = if (isUrdu) quote.categoryUr else quote.categoryEn,
          style = MaterialTheme.typography.labelSmall,
          color = tokens.accentText,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = "\"${if (isUrdu) quote.textUr else quote.textEn}\"",
          style = MaterialTheme.typography.headlineMedium,
          color = tokens.ink,
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonPrimaryButton(
          onClick = onInstantBoost,
          testTagName = "instant_boost_button",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.Bolt,
            contentDescription = null,
            tint = tokens.onPrimary,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = strings.instantBoost,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.onPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }

        SukoonRaisedButton(
          onClick = onToggleSpeakQuote,
          selected = state.isSpeaking,
          testTagName = "dashboard_listen_button",
        ) {
          Icon(
            imageVector = if (state.isSpeaking) Icons.Filled.Stop else Icons.Filled.VolumeUp,
            contentDescription = if (state.isSpeaking) strings.stopAudio else strings.listen,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = if (state.isSpeaking) strings.stopAudio else strings.listen,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.ink,
          )
        }
      }

      if (!simplified) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          SukoonRaisedButton(
            onClick = onNextQuote,
            testTagName = "home_next_quote_button",
            modifier = Modifier.weight(1f),
          ) {
            Icon(
              imageVector = Icons.Filled.Refresh,
              contentDescription = strings.nextQuote,
              tint = tokens.accentText,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = strings.nextQuote,
              style = MaterialTheme.typography.labelSmall,
              color = tokens.ink,
            )
          }
          SukoonRaisedButton(
            onClick = onToggleFavorite,
            selected = isSaved,
            testTagName = "home_favorite_quote_button",
            modifier = Modifier.weight(1f),
          ) {
            Icon(
              imageVector = if (isSaved) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
              contentDescription = strings.favoriteSaved,
              tint = if (isSaved) tokens.accentText else tokens.inkMuted,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = strings.favoriteSaved,
              style = MaterialTheme.typography.labelSmall,
              color = tokens.ink,
            )
          }
          SukoonRaisedButton(
            onClick = {
              val shareBody = if (isUrdu) quote.textUr else quote.textEn
              val intent =
                Intent(Intent.ACTION_SEND).apply {
                  type = "text/plain"
                  putExtra(Intent.EXTRA_TEXT, "$shareBody — Sukoon (سکون)")
                }
              context.startActivity(Intent.createChooser(intent, strings.share))
            },
            testTagName = "home_share_quote_button",
            modifier = Modifier.weight(1f),
          ) {
            Icon(
              imageVector = Icons.Filled.Share,
              contentDescription = strings.share,
              tint = tokens.accentText,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = strings.share,
              style = MaterialTheme.typography.labelSmall,
              color = tokens.ink,
            )
          }
        }
      }
    }

    // 3. Guided Calm Breathing 4-4-6 (Visual-first for Deaf/HoH + Audio/Haptic for others)
    val breathing = state.breathing
    val phaseText =
      when (breathing.phase) {
        BreathingPhase.READY -> strings.phaseReady
        BreathingPhase.INHALE -> strings.phaseInhale
        BreathingPhase.HOLD -> strings.phaseHold
        BreathingPhase.EXHALE -> strings.phaseExhale
      }
    val targetProgress =
      when (breathing.phase) {
        BreathingPhase.READY -> 0.25f
        BreathingPhase.INHALE -> 1.0f
        BreathingPhase.HOLD -> 0.85f
        BreathingPhase.EXHALE -> 0.3f
      }
    val animatedProgress by
      animateFloatAsState(
        targetValue = targetProgress,
        animationSpec = tween(durationMillis = 900),
        label = "breathProgress",
      )

    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = strings.guidedBreathing,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
          )
          Text(
            text = strings.breathingSub,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )
        }
        Icon(
          imageVector = Icons.Filled.Air,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(22.dp),
        )
      }

      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = if (breathing.isRunning) "$phaseText (${breathing.phaseSecondsLeft}s)" else phaseText,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.accentText,
          )
          val mins = breathing.totalSecondsRemaining / 60
          val secs = breathing.totalSecondsRemaining % 60
          Text(
            text = "%d:%02d".format(mins, secs),
            style = MaterialTheme.typography.labelLarge,
            color = tokens.ink,
          )
        }
        Box(
          modifier =
            Modifier
              .fillMaxWidth()
              .height(14.dp)
              .clip(CircleShape)
              .background(tokens.raisedTop)
              .border(1.dp, tokens.wellBorder, CircleShape)
              .padding(2.dp),
        ) {
          Box(
            modifier =
              Modifier
                .fillMaxWidth(animatedProgress)
                .fillMaxHeight()
                .clip(CircleShape)
                .background(Brush.horizontalGradient(listOf(tokens.accent.base, tokens.accent.highlight))),
          )
        }
      }

      SukoonPrimaryButton(
        onClick = onToggleBreathing,
        testTagName = "home_breathing_toggle_button",
        modifier = Modifier.fillMaxWidth(),
      ) {
        Icon(
          imageVector = if (breathing.isRunning) Icons.Filled.Pause else Icons.Filled.PlayArrow,
          contentDescription = null,
          tint = tokens.onPrimary,
          modifier = Modifier.size(20.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = if (breathing.isRunning) strings.stopCalm else strings.startCalm,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.onPrimary,
        )
      }
    }

    // 4. Water, Home Meals & Rest
    val sleepHours = state.todayWellness.sleepMinutes / 60
    val sleepMins = state.todayWellness.sleepMinutes % 60
    Row(
      modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      SukoonCard(modifier = Modifier.weight(1f).fillMaxHeight()) {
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
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(20.dp),
          )
        }
        SukoonWell(modifier = Modifier.fillMaxWidth()) {
          Row(verticalAlignment = Alignment.Bottom) {
            Text(
              text = "${state.todayWellness.waterGlasses}",
              style = MaterialTheme.typography.displaySmall,
              color = tokens.ink,
            )
            Text(
              text = "/${state.todayWellness.targetWaterGlasses}",
              style = MaterialTheme.typography.bodyMedium,
              color = tokens.inkMuted,
              modifier = Modifier.padding(bottom = 4.dp),
            )
          }
        }
        Spacer(modifier = Modifier.weight(1f))
        SukoonRaisedButton(
          onClick = onAddWater,
          testTagName = "dashboard_add_water_button",
          modifier = Modifier.fillMaxWidth(),
        ) {
          Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = strings.addGlass,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.ink,
          )
        }
      }

      SukoonCard(modifier = Modifier.weight(1f).fillMaxHeight()) {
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
            contentDescription = null,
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
        Spacer(modifier = Modifier.weight(1f))
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          SukoonRaisedButton(
            onClick = { onAdjustSleep(-30) },
            testTagName = "home_sleep_minus",
            modifier = Modifier.weight(1f),
          ) {
            Text("-30m", style = MaterialTheme.typography.labelSmall, color = tokens.ink)
          }
          SukoonRaisedButton(
            onClick = { onAdjustSleep(30) },
            testTagName = "home_sleep_plus",
            modifier = Modifier.weight(1f),
          ) {
            Text("+30m", style = MaterialTheme.typography.labelSmall, color = tokens.ink)
          }
        }
      }
    }

    if (!simplified) {
      SukoonCard {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Icon(
            imageVector = Icons.Filled.Restaurant,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(20.dp),
          )
          Text(
            text = strings.homeMealsRest,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
          )
        }
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          val meals =
            listOf(
              Triple("NASHTA", strings.nashta, state.todayWellness.nashtaDone),
              Triple("LUNCH", strings.lunch, state.todayWellness.lunchDone),
              Triple("DINNER", strings.dinner, state.todayWellness.dinnerDone),
            )
          meals.forEach { (key, label, done) ->
            SukoonRaisedButton(
              onClick = { onToggleMeal(key) },
              selected = done,
              testTagName = "home_meal_${key.lowercase()}",
              modifier = Modifier.weight(1f),
            ) {
              Text(
                text = if (done) "$label ✓" else label,
                style = MaterialTheme.typography.labelSmall,
                color = if (done) tokens.ink else tokens.inkMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
          }
        }
      }
    }

    // 5. One-Tap Mood Check-In
    val activeMood = state.todayWellness.moodKey
    val moodDisplayName = moodLabel(activeMood, strings)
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
          modifier = Modifier.weight(1f),
        )
        Text(
          text = "${strings.moodLoggedPrefix} $moodDisplayName",
          style = MaterialTheme.typography.labelSmall,
          color = tokens.accentText,
        )
      }

      val moodItems =
        listOf(
          Triple("CALM", strings.moodCalm, Icons.Filled.Spa),
          Triple("TIRED", strings.moodTired, Icons.Filled.Bedtime),
          Triple("DETERMINED", strings.moodDetermined, Icons.Filled.EmojiEvents),
          Triple("OVERWHELMED", strings.moodOverwhelmed, Icons.Filled.Cyclone),
        )

      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        moodItems.chunked(2).forEach { rowItems ->
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            rowItems.forEach { (key, label, icon) ->
              val selected = activeMood == key
              SukoonRaisedButton(
                onClick = { onLogMood(key) },
                selected = selected,
                testTagName = "dashboard_mood_${key.lowercase()}",
                modifier = Modifier.weight(1f),
              ) {
                Icon(
                  imageVector = icon,
                  contentDescription = null,
                  tint = if (selected) tokens.accentText else tokens.inkMuted,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = label,
                  style = MaterialTheme.typography.labelLarge,
                  color = if (selected) tokens.ink else tokens.inkMuted,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
              }
            }
          }
        }
      }
    }
  }
}

fun moodLabel(moodKey: String, strings: AppStrings): String =
  when (moodKey) {
    "TIRED" -> strings.moodTired
    "DETERMINED" -> strings.moodDetermined
    "OVERWHELMED" -> strings.moodOverwhelmed
    else -> strings.moodCalm
  }

fun moodIcon(moodKey: String): ImageVector =
  when (moodKey) {
    "TIRED" -> Icons.Filled.Bedtime
    "DETERMINED" -> Icons.Filled.EmojiEvents
    "OVERWHELMED" -> Icons.Filled.Cyclone
    else -> Icons.Filled.Spa
  }
