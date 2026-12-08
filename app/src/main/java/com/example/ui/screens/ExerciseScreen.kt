package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.content.AppStrings
import com.example.data.content.TailoredExercise
import com.example.data.content.TailoredExerciseCatalog
import com.example.data.local.AccessibilityCategory
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.SukoonCard
import com.example.ui.theme.SukoonPrimaryButton
import com.example.ui.theme.SukoonRaisedButton
import com.example.ui.theme.SukoonWell
import com.example.ui.viewmodel.SukoonUiState

@Composable
fun ExerciseScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onToggleExerciseTimer: (TailoredExercise) -> Unit,
  onSpeakExercise: (String) -> Unit,
  onAddStretchMinutes: (Int) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val isUrdu = state.prefs.isUrdu
  val category = state.prefs.accessibilityCategory
  val exercises = TailoredExerciseCatalog.exercisesFor(category)
  val categoryLabel = strings.categoryTitle(category)

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // Profile Tailoring, Scope Note & Daily Activity Counter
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
          SukoonWell(cornerRadius = 12.dp, contentPadding = PaddingValues(10.dp)) {
            Icon(
              imageVector = Icons.Filled.AccessibilityNew,
              contentDescription = null,
              tint = tokens.accentText,
              modifier = Modifier.size(22.dp),
            )
          }
          Column {
            Text(
              text = strings.tailoredForPrefix,
              style = MaterialTheme.typography.labelSmall,
              color = tokens.inkMuted,
            )
            Text(
              text = categoryLabel,
              style = MaterialTheme.typography.titleMedium,
              color = tokens.ink,
            )
          }
        }
        Spacer(modifier = Modifier.width(8.dp))
        SukoonWell(cornerRadius = 12.dp, contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)) {
          Text(
            text = "${state.todayWellness.stretchMinutes}m",
            style = MaterialTheme.typography.titleMedium,
            color = tokens.accentText,
          )
        }
      }

      if (state.prefs.healthConditionNote.isNotBlank()) {
        SukoonWell(modifier = Modifier.fillMaxWidth()) {
          Text(
            text = "${strings.healthConditionLabel}: ${state.prefs.healthConditionNote}",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.accentText,
          )
        }
      }

      // Gentle Safety Reminder & Explicit Scope Note
      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Icon(
            imageVector = Icons.Filled.Info,
            contentDescription = null,
            tint = tokens.warning,
            modifier = Modifier.size(18.dp),
          )
          Text(
            text = strings.safetyReminder,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.ink,
          )
        }
        Text(
          text = strings.exerciseScopeNote,
          style = MaterialTheme.typography.labelSmall,
          color = tokens.inkMuted,
        )
      }

      SukoonRaisedButton(
        onClick = { onAddStretchMinutes(10) },
        testTagName = "exercise_log_10m_button",
        modifier = Modifier.fillMaxWidth(),
      ) {
        Icon(
          imageVector = Icons.Filled.Timer,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = strings.completeExercise,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.ink,
        )
      }
    }

    // Tailored Exercise Cards
    exercises.forEach { exercise ->
      val title = if (isUrdu) exercise.titleUr else exercise.titleEn
      val steps = if (isUrdu) exercise.stepsUr else exercise.stepsEn
      val visualCue = if (isUrdu) exercise.visualCueUr else exercise.visualCueEn
      val isRunning = state.exerciseTimer.activeExerciseId == exercise.id
      val isDone = exercise.id in state.exerciseTimer.completedExerciseIds

      SukoonCard(modifier = Modifier.testTag("exercise_card_${exercise.id}")) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = title,
              style = MaterialTheme.typography.titleMedium,
              color = tokens.ink,
            )
            Text(
              text = visualCue,
              style = MaterialTheme.typography.labelSmall,
              color = tokens.accentText,
            )
          }
          Spacer(modifier = Modifier.width(8.dp))
          if (isDone) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.CheckCircle,
                contentDescription = strings.completedLabel,
                tint = tokens.success,
                modifier = Modifier.size(18.dp),
              )
              Text(
                text = strings.completedLabel,
                style = MaterialTheme.typography.labelSmall,
                color = tokens.success,
              )
            }
          } else {
            Text(
              text = "${exercise.durationSec}s",
              style = MaterialTheme.typography.labelLarge,
              color = tokens.inkMuted,
            )
          }
        }

        if (isRunning) {
          val total = state.exerciseTimer.totalSeconds.coerceAtLeast(1)
          val rem = state.exerciseTimer.secondsRemaining
          val progress = ((total - rem).toFloat() / total.toFloat()).coerceIn(0.08f, 1f)
          SukoonWell(modifier = Modifier.fillMaxWidth()) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = visualCue,
                style = MaterialTheme.typography.labelSmall,
                color = tokens.accentText,
                modifier = Modifier.weight(1f),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "${rem}s",
                style = MaterialTheme.typography.titleMedium,
                color = tokens.ink,
              )
            }
            Box(
              modifier =
                Modifier
                  .fillMaxWidth()
                  .height(12.dp)
                  .clip(CircleShape)
                  .background(tokens.raisedTop)
                  .border(1.dp, tokens.wellBorder, CircleShape)
                  .padding(2.dp),
            ) {
              Box(
                modifier =
                  Modifier
                    .fillMaxWidth(progress)
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(
                      Brush.horizontalGradient(listOf(tokens.accent.base, tokens.accent.highlight))
                    ),
              )
            }
          }
        }

        SukoonWell(modifier = Modifier.fillMaxWidth()) {
          steps.forEachIndexed { idx, stepText ->
            Text(
              text = "${idx + 1}. $stepText",
              style = MaterialTheme.typography.bodyMedium,
              color = tokens.ink,
            )
          }
        }

        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
          val narrow = maxWidth < 320.dp && category != AccessibilityCategory.DEAF_HARD_OF_HEARING
          if (narrow) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
              SukoonPrimaryButton(
                onClick = { onToggleExerciseTimer(exercise) },
                testTagName = "exercise_timer_${exercise.id}",
                modifier = Modifier.fillMaxWidth(),
              ) {
                Icon(
                  imageVector = if (isRunning) Icons.Filled.Stop else Icons.Filled.PlayArrow,
                  contentDescription = null,
                  tint = tokens.onPrimary,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = if (isRunning) strings.stopStepTimer else strings.startStepTimer,
                  style = MaterialTheme.typography.labelLarge,
                  color = tokens.onPrimary,
                )
              }
              SukoonRaisedButton(
                onClick = {
                  val sep = if (isUrdu) "۔ " else ". "
                  onSpeakExercise("$title$sep${steps.joinToString(sep)}")
                },
                testTagName = "exercise_speak_${exercise.id}",
                modifier = Modifier.fillMaxWidth(),
              ) {
                Icon(
                  imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                  contentDescription = strings.readStepsAloud,
                  tint = tokens.accentText,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = strings.readStepsAloud,
                  style = MaterialTheme.typography.labelSmall,
                  color = tokens.ink,
                )
              }
            }
          } else {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              SukoonPrimaryButton(
                onClick = { onToggleExerciseTimer(exercise) },
                testTagName = "exercise_timer_${exercise.id}",
                modifier = Modifier.weight(1f),
              ) {
                Icon(
                  imageVector = if (isRunning) Icons.Filled.Stop else Icons.Filled.PlayArrow,
                  contentDescription = null,
                  tint = tokens.onPrimary,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = if (isRunning) strings.stopStepTimer else strings.startStepTimer,
                  style = MaterialTheme.typography.labelLarge,
                  color = tokens.onPrimary,
                )
              }

              if (category != AccessibilityCategory.DEAF_HARD_OF_HEARING) {
                SukoonRaisedButton(
                  onClick = {
                    val sep = if (isUrdu) "۔ " else ". "
                    onSpeakExercise("$title$sep${steps.joinToString(sep)}")
                  },
                  testTagName = "exercise_speak_${exercise.id}",
                ) {
                  Icon(
                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                    contentDescription = strings.readStepsAloud,
                    tint = tokens.accentText,
                    modifier = Modifier.size(18.dp),
                  )
                  Spacer(modifier = Modifier.width(4.dp))
                  Text(
                    text = strings.readStepsAloud,
                    style = MaterialTheme.typography.labelSmall,
                    color = tokens.ink,
                  )
                }
              }
            }
          }
        }
      }
    }
  }
}
