package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Cyclone
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbTwilight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.content.AppStrings
import com.example.data.content.QuotePeriod
import com.example.data.local.AccentOption
import com.example.data.local.MedicationReminderEntity
import com.example.data.local.SmallStepEntity
import com.example.data.local.SukoonDatabase
import com.example.ui.theme.AccentJewelPicker
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.SukoonCard
import com.example.ui.theme.SukoonPrimaryButton
import com.example.ui.theme.SukoonRaisedButton
import com.example.ui.theme.SukoonWell
import com.example.ui.viewmodel.SukoonUiState

@Composable
fun DashboardScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onSelectAccent: (AccentOption) -> Unit,
  onToggleSpeakQuote: () -> Unit,
  onInstantBoost: () -> Unit,
  onDismissBoost: () -> Unit,
  onOpenCalm2m: () -> Unit,
  onAddWater: () -> Unit,
  onLogMood: (String) -> Unit,
  onToggleSmallStep: (SmallStepEntity) -> Unit,
  onMarkMedTaken: (MedicationReminderEntity) -> Unit,
  onPlayMedAudio: (MedicationReminderEntity) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val isUrdu = state.prefs.isUrdu
  val simplified = state.prefs.simplifiedLayout
  val quote = state.activeQuote
  val todayKey = SukoonDatabase.todayDateKey()

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // 1. Tactile Accent Jewel Picker
    if (!simplified) {
      AccentJewelPicker(
        strings = strings,
        selected = state.prefs.accent,
        onSelect = onSelectAccent,
      )
    }

    // Instant Boost Grounding Overlay Card (when active)
    AnimatedVisibility(visible = state.activeBoostPrompt != null) {
      state.activeBoostPrompt?.let { prompt ->
        SukoonCard(
          modifier = Modifier.testTag("instant_boost_card"),
        ) {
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
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            SukoonPrimaryButton(
              onClick = {
                val text =
                  if (isUrdu) "${prompt.titleUr}۔ ${prompt.bodyUr}"
                  else "${prompt.titleEn}. ${prompt.bodyEn}"
                // Handled by listen button or instant boost next
                onInstantBoost()
              },
              testTagName = "another_boost_button",
              modifier = Modifier.weight(1f),
            ) {
              Text(
                text = strings.nextQuote,
                style = MaterialTheme.typography.labelLarge,
                color = tokens.onPrimary,
              )
            }
            SukoonRaisedButton(
              onClick = onOpenCalm2m,
              testTagName = "boost_open_calm_button",
              modifier = Modifier.weight(1f),
            ) {
              Text(
                text = strings.calm2m,
                style = MaterialTheme.typography.labelLarge,
                color = tokens.ink,
              )
            }
          }
        }
      }
    }

    // 2. Hero: Daily Resilience & Instant Boost
    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Icon(
            imageVector = Icons.Filled.WbTwilight,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(20.dp),
          )
          Text(
            text =
              if (isUrdu) quote.categoryUr
              else if (state.selectedPeriod == QuotePeriod.MORNING) quote.categoryEn
              else quote.categoryEn,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.accentText,
          )
        }
        SukoonRaisedButton(
          onClick = onToggleSpeakQuote,
          selected = state.isSpeaking,
          testTagName = "dashboard_listen_button",
        ) {
          Icon(
            imageVector = if (state.isSpeaking) Icons.Filled.Stop else Icons.Filled.VolumeUp,
            contentDescription = strings.listen,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.size(6.dp))
          Text(
            text = if (state.isSpeaking) strings.stopAudio else strings.listen,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.ink,
          )
        }
      }

      SukoonWell(modifier = Modifier.fillMaxWidth(), contentPadding = PaddingValues(16.dp)) {
        Text(
          text = "\"${if (isUrdu) quote.textUr else quote.textEn}\"",
          style = MaterialTheme.typography.headlineMedium,
          color = tokens.ink,
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        SukoonPrimaryButton(
          onClick = onInstantBoost,
          testTagName = "instant_boost_button",
          modifier = Modifier.weight(1.2f),
        ) {
          Icon(
            imageVector = Icons.Filled.Bolt,
            contentDescription = null,
            tint = tokens.onPrimary,
            modifier = Modifier.size(20.dp),
          )
          Spacer(modifier = Modifier.size(6.dp))
          Text(
            text = strings.instantBoost,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.onPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
        SukoonRaisedButton(
          onClick = onOpenCalm2m,
          testTagName = "dashboard_calm_2m_button",
          modifier = Modifier.weight(0.9f),
        ) {
          Icon(
            imageVector = Icons.Filled.Air,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.size(6.dp))
          Text(
            text = strings.calm2m,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.ink,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }
    }

    // 3. Recessed Gauge Summary Cards (Water & Gentle Week)
    val calmDaysCount =
      state.recentWellness.count { it.moodKey == "CALM" || it.calmSessionsCompleted > 0 }.coerceAtLeast(1)
    val sleepHours = state.todayWellness.sleepMinutes / 60
    val sleepMins = state.todayWellness.sleepMinutes % 60
    val nextMealLabel =
      when {
        !state.todayWellness.nashtaDone -> if (isUrdu) "${strings.nashta} • 08:30 AM" else "Nashta • 08:30 AM"
        !state.todayWellness.lunchDone -> if (isUrdu) "${strings.lunch} • 01:30 PM" else "Lunch • 01:30 PM"
        !state.todayWellness.dinnerDone -> if (isUrdu) "${strings.dinner} • 08:00 PM" else "Dinner • 08:00 PM"
        else -> if (isUrdu) "تمام کھانے مکمل ✓" else "Meals Complete ✓"
      }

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
          Text(
            text = nextMealLabel,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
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
          Spacer(modifier = Modifier.size(4.dp))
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
            text = strings.gentleWeek,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
          )
          Icon(
            imageVector = Icons.Filled.Spa,
            contentDescription = null,
            tint = tokens.success,
            modifier = Modifier.size(20.dp),
          )
        }
        SukoonWell(modifier = Modifier.fillMaxWidth()) {
          Row(verticalAlignment = Alignment.Bottom) {
            Text(
              text = "$calmDaysCount",
              style = MaterialTheme.typography.displaySmall,
              color = tokens.ink,
            )
            Text(
              text = " ${strings.daysLabel}",
              style = MaterialTheme.typography.bodyMedium,
              color = tokens.inkMuted,
              modifier = Modifier.padding(bottom = 4.dp),
            )
          }
          Text(
            text = "${strings.restLabel}: ${sleepHours}h ${sleepMins}m",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
        Spacer(modifier = Modifier.weight(1f))
        // Recessed progress bar
        val progress = (calmDaysCount / 7f).coerceIn(0.15f, 1f)
        Box(
          modifier =
            Modifier
              .fillMaxWidth()
              .height(16.dp)
              .clip(CircleShape)
              .background(Brush.verticalGradient(listOf(tokens.wellTop, tokens.wellBottom)))
              .border(1.dp, tokens.wellBorder, CircleShape)
              .padding(3.dp),
        ) {
          Box(
            modifier =
              Modifier
                .fillMaxWidth(progress)
                .fillMaxHeight()
                .clip(CircleShape)
                .background(Brush.horizontalGradient(listOf(tokens.accent.base, tokens.accent.highlight)))
          )
        }
      }
    }

    // 4. Small Steps Micro-Goals (1-3 gentle actions, no pressure)
    if (!simplified && state.smallSteps.isNotEmpty()) {
      SukoonCard {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = strings.smallSteps,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
          )
          Text(
            text = "${state.smallSteps.count { it.isCompleted }}/${state.smallSteps.size}",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.accentText,
          )
        }
        Text(
          text = strings.smallStepsSub,
          style = MaterialTheme.typography.labelSmall,
          color = tokens.inkMuted,
        )
        state.smallSteps.take(3).forEach { step ->
          val shape = RoundedCornerShape(14.dp)
          Row(
            modifier =
              Modifier
                .fillMaxWidth()
                .testTag("small_step_${step.id}")
                .defaultMinSize(minHeight = 48.dp)
                .clip(shape)
                .background(
                  Brush.verticalGradient(
                    if (step.isCompleted) listOf(tokens.wellTop, tokens.wellBottom)
                    else listOf(tokens.raisedTop, tokens.raisedBottom)
                  )
                )
                .border(1.dp, if (step.isCompleted) tokens.wellBorder else tokens.raisedBorder, shape)
                .clickable(role = Role.Checkbox) { onToggleSmallStep(step) }
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Icon(
              imageVector =
                if (step.isCompleted) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
              contentDescription = null,
              tint = if (step.isCompleted) tokens.success else tokens.accentText,
              modifier = Modifier.size(22.dp),
            )
            Text(
              text = if (isUrdu) step.titleUr else step.titleEn,
              style =
                MaterialTheme.typography.bodyMedium.copy(
                  textDecoration = if (step.isCompleted) TextDecoration.LineThrough else TextDecoration.None
                ),
              color = if (step.isCompleted) tokens.inkMuted else tokens.ink,
              modifier = Modifier.weight(1f),
            )
          }
        }
      }
    }

    // 5. One-Tap Tactile Mood Check-In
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
                Spacer(modifier = Modifier.size(6.dp))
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

    // 6. Upcoming Medication Reminder
    val upcomingMed =
      state.medications.firstOrNull { it.lastTakenDateKey != todayKey } ?: state.medications.firstOrNull()
    upcomingMed?.let { med ->
      val isTaken = med.lastTakenDateKey == todayKey
      SukoonCard {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f),
          ) {
            SukoonWell(
              cornerRadius = 14.dp,
              contentPadding = PaddingValues(10.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.Medication,
                contentDescription = null,
                tint = tokens.accentText,
                modifier = Modifier.size(24.dp),
              )
            }
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = if (isUrdu) med.titleUr else med.titleEn,
                style = MaterialTheme.typography.titleMedium,
                color = tokens.ink,
              )
              Text(
                text = if (isUrdu) med.instructionUr else med.instructionEn,
                style = MaterialTheme.typography.bodyMedium,
                color = tokens.inkMuted,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
              )
            }
          }
          Text(
            text = med.timeLabel,
            style = MaterialTheme.typography.labelLarge,
            color = if (isTaken) tokens.success else tokens.warning,
          )
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          SukoonPrimaryButton(
            onClick = { onMarkMedTaken(med) },
            testTagName = "dashboard_mark_med_button",
            modifier = Modifier.weight(1f),
          ) {
            Icon(
              imageVector = Icons.Filled.CheckCircle,
              contentDescription = null,
              tint = tokens.onPrimary,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.size(6.dp))
            Text(
              text = if (isTaken) strings.takenToday else strings.markTaken,
              style = MaterialTheme.typography.labelLarge,
              color = tokens.onPrimary,
            )
          }
          SukoonRaisedButton(
            onClick = { onPlayMedAudio(med) },
            testTagName = "dashboard_med_audio_button",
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
