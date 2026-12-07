package com.example.ui.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Accessibility
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Cyclone
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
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
fun HealthMoodScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onLogMood: (String) -> Unit,
  onUpdateWater: (Int) -> Unit,
  onAddStretch: (Int) -> Unit,
  onToggleMeal: (String) -> Unit,
  onAdjustSleep: (Int) -> Unit,
  onMarkMedTaken: (MedicationReminderEntity) -> Unit,
  onSnoozeMed: (MedicationReminderEntity) -> Unit,
  onPlayMedAudio: (MedicationReminderEntity) -> Unit,
  onAddMedication: (String, String, String, String, Boolean) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val isUrdu = state.prefs.isUrdu
  val todayKey = SukoonDatabase.todayDateKey()
  var showAddMedDialog by remember { mutableStateOf(false) }

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // 1. Mood & Energy Check-In + 7-Day Trend Strip
    val activeMood = state.todayWellness.moodKey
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
          text = moodLabel(activeMood, strings),
          style = MaterialTheme.typography.labelSmall,
          color = tokens.accentText,
        )
      }

      val moodOptions =
        listOf(
          Triple("CALM", strings.moodCalm, Icons.Filled.Spa),
          Triple("TIRED", strings.moodTired, Icons.Filled.Bedtime),
          Triple("DETERMINED", strings.moodDetermined, Icons.Filled.EmojiEvents),
          Triple("OVERWHELMED", strings.moodOverwhelmed, Icons.Filled.Cyclone),
        )

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        moodOptions.forEach { (key, label, icon) ->
          val selected = activeMood == key
          val shape = RoundedCornerShape(14.dp)
          Column(
            modifier =
              Modifier
                .weight(1f)
                .testTag("health_mood_${key.lowercase()}")
                .defaultMinSize(minHeight = 60.dp)
                .clip(shape)
                .background(
                  Brush.verticalGradient(
                    if (selected) listOf(tokens.wellTop, tokens.wellBottom)
                    else listOf(tokens.raisedTop, tokens.raisedBottom)
                  )
                )
                .border(if (selected) 1.5.dp else 1.dp, if (selected) tokens.accentText else tokens.raisedBorder, shape)
                .clickable(role = Role.RadioButton) { onLogMood(key) }
                .padding(vertical = 8.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
          ) {
            Icon(
              imageVector = icon,
              contentDescription = label,
              tint = if (selected) tokens.accentText else tokens.inkMuted,
              modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = label,
              style = MaterialTheme.typography.labelSmall,
              color = if (selected) tokens.ink else tokens.inkMuted,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
        }
      }

      // Soft 7-day trend strip
      if (state.recentWellness.isNotEmpty()) {
        SukoonWell(modifier = Modifier.fillMaxWidth()) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            state.recentWellness.take(7).reversed().forEach { day ->
              Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp),
              ) {
                Icon(
                  imageVector = moodIcon(day.moodKey),
                  contentDescription = moodLabel(day.moodKey, strings),
                  tint = if (day.dateKey == todayKey) tokens.accentText else tokens.inkMuted,
                  modifier = Modifier.size(16.dp),
                )
                Text(
                  text = day.dateKey.takeLast(2),
                  style = MaterialTheme.typography.labelSmall,
                  color = tokens.inkMuted,
                )
              }
            }
          }
        }
      }
    }

    // 2. Water Intake & Light Stretch (Side-by-side equal height cards)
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
            text = strings.waterIntake,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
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
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          SukoonRaisedButton(
            onClick = { onUpdateWater(-1) },
            testTagName = "health_water_minus",
          ) {
            Icon(
              imageVector = Icons.Filled.Remove,
              contentDescription = "-1",
              tint = tokens.inkMuted,
              modifier = Modifier.size(18.dp),
            )
          }
          SukoonPrimaryButton(
            onClick = { onUpdateWater(1) },
            testTagName = "health_water_plus",
            modifier = Modifier.weight(1f),
          ) {
            Text(
              text = strings.addGlass,
              style = MaterialTheme.typography.labelLarge,
              color = tokens.onPrimary,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
        }
      }

      SukoonCard(modifier = Modifier.weight(1f).fillMaxHeight()) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = strings.lightStretch,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
          )
          Icon(
            imageVector = Icons.Filled.Accessibility,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(20.dp),
          )
        }
        SukoonWell(modifier = Modifier.fillMaxWidth()) {
          Row(verticalAlignment = Alignment.Bottom) {
            Text(
              text = "${state.todayWellness.stretchMinutes}",
              style = MaterialTheme.typography.displaySmall,
              color = tokens.ink,
            )
            Text(
              text = " min",
              style = MaterialTheme.typography.bodyMedium,
              color = tokens.inkMuted,
              modifier = Modifier.padding(bottom = 4.dp),
            )
          }
        }
        Text(
          text = strings.stretchSub,
          style = MaterialTheme.typography.labelSmall,
          color = tokens.inkMuted,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )
        Spacer(modifier = Modifier.weight(1f))
        SukoonRaisedButton(
          onClick = { onAddStretch(10) },
          testTagName = "health_log_stretch_button",
          modifier = Modifier.fillMaxWidth(),
        ) {
          Text(
            text = strings.log10m,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.ink,
          )
        }
      }
    }

    // 3. Home Meals & Rest / Sleep
    val sleepH = state.todayWellness.sleepMinutes / 60
    val sleepM = state.todayWellness.sleepMinutes % 60
    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = strings.homeMealsRest,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
        Text(
          text = "${strings.sleepAdjust}: ${sleepH}h ${sleepM}m",
          style = MaterialTheme.typography.labelSmall,
          color = tokens.accentText,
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
            testTagName = "meal_toggle_${key.lowercase()}",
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

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        SukoonRaisedButton(
          onClick = { onAdjustSleep(-30) },
          testTagName = "sleep_minus_30",
          modifier = Modifier.weight(1f),
        ) {
          Text(
            text = "-30m ${strings.restLabel}",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )
        }
        SukoonRaisedButton(
          onClick = { onAdjustSleep(30) },
          testTagName = "sleep_plus_30",
          modifier = Modifier.weight(1f),
        ) {
          Text(
            text = "+30m ${strings.restLabel}",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.ink,
          )
        }
      }
    }

    // 4. Medication & Appointment Reminders
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Text(
        text = strings.medsAndAllergies,
        style = MaterialTheme.typography.titleMedium,
        color = tokens.ink,
      )
      SukoonRaisedButton(
        onClick = { showAddMedDialog = true },
        testTagName = "add_med_reminder_button",
      ) {
        Icon(
          imageVector = Icons.Filled.Add,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.size(4.dp))
        Text(
          text = strings.addReminder,
          style = MaterialTheme.typography.labelSmall,
          color = tokens.ink,
        )
      }
    }

    state.medications.forEach { med ->
      val isTaken = med.lastTakenDateKey == todayKey
      SukoonCard {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f),
          ) {
            SukoonWell(cornerRadius = 14.dp, contentPadding = PaddingValues(10.dp)) {
              Icon(
                imageVector = if (med.isAppointment) Icons.Filled.Event else Icons.Filled.Medication,
                contentDescription = null,
                tint = tokens.accentText,
                modifier = Modifier.size(22.dp),
              )
            }
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = if (isUrdu) med.titleUr else med.titleEn,
                style = MaterialTheme.typography.titleMedium,
                color = tokens.ink,
              )
              Text(
                text = "${med.timeLabel} • ${if (isUrdu) med.instructionUr else med.instructionEn}",
                style = MaterialTheme.typography.bodyMedium,
                color = tokens.inkMuted,
              )
              if (med.snoozedNote.isNotBlank() && !isTaken) {
                Text(
                  text = med.snoozedNote,
                  style = MaterialTheme.typography.labelSmall,
                  color = tokens.warning,
                )
              }
            }
          }
          Text(
            text = if (isTaken) strings.takenToday else strings.upcoming,
            style = MaterialTheme.typography.labelSmall,
            color = if (isTaken) tokens.success else tokens.warning,
          )
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          SukoonPrimaryButton(
            onClick = { onMarkMedTaken(med) },
            testTagName = "med_mark_taken_${med.id}",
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
            onClick = { onSnoozeMed(med) },
            testTagName = "med_snooze_${med.id}",
          ) {
            Text(
              text = strings.snooze15m,
              style = MaterialTheme.typography.labelSmall,
              color = tokens.ink,
            )
          }
          SukoonRaisedButton(
            onClick = { onPlayMedAudio(med) },
            testTagName = "med_audio_${med.id}",
          ) {
            Icon(
              imageVector = Icons.Filled.NotificationsActive,
              contentDescription = strings.audioCues,
              tint = tokens.accentText,
              modifier = Modifier.size(18.dp),
            )
          }
        }
      }
    }
  }

  if (showAddMedDialog) {
    var title by remember { mutableStateOf("") }
    var instruction by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("08:00 PM") }
    var isAppointment by remember { mutableStateOf(false) }

    AlertDialog(
      onDismissRequest = { showAddMedDialog = false },
      title = { Text(text = strings.addReminder) },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text(if (isUrdu) "دوا یا اپائنٹمنٹ کا نام" else "Medication or Appointment") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
          )
          OutlinedTextField(
            value = time,
            onValueChange = { time = it },
            label = { Text(if (isUrdu) "وقت (مثلاً 08:00 PM)" else "Time (e.g. 08:00 PM)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
          )
          OutlinedTextField(
            value = instruction,
            onValueChange = { instruction = it },
            label = { Text(if (isUrdu) "ہدایت" else "Instruction / Clinic Note") },
            modifier = Modifier.fillMaxWidth(),
          )
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.clickable { isAppointment = !isAppointment },
          ) {
            Checkbox(checked = isAppointment, onCheckedChange = { isAppointment = it })
            Text(if (isUrdu) "ڈاکٹر اپائنٹمنٹ ہے" else "Doctor / Therapy Appointment")
          }
        }
      },
      confirmButton = {
        TextButton(
          onClick = {
            if (title.isNotBlank()) {
              onAddMedication(title, title, instruction, time, isAppointment)
              showAddMedDialog = false
            }
          }
        ) {
          Text(strings.save)
        }
      },
      dismissButton = {
        TextButton(onClick = { showAddMedDialog = false }) { Text(strings.cancel) }
      },
    )
  }
}
