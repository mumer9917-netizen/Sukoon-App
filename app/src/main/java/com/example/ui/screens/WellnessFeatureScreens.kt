package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalDining
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.content.AppStrings
import com.example.data.content.MotivationCourseCatalog
import com.example.data.content.NutritionAndBmiCatalog
import com.example.data.content.OfflineMotivationCatalog
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.SukoonCard
import com.example.ui.theme.SukoonPrimaryButton
import com.example.ui.theme.SukoonRaisedButton
import com.example.ui.theme.SukoonWell
import com.example.ui.viewmodel.BreathingPhase
import com.example.ui.viewmodel.SukoonUiState
import java.util.Locale

@Composable
fun MeditationScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onToggleBreathing: () -> Unit,
  onSpeakText: (String) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val isUrdu = state.prefs.isUrdu
  val breathing = state.breathing
  var promptIdx by remember { mutableIntStateOf(0) }
  val prompts = OfflineMotivationCatalog.groundingPrompts
  val activePrompt = prompts[promptIdx.mod(prompts.size)]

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
      label = "meditationBreath",
    )

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    SukoonCard {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Icon(
          imageVector = Icons.Filled.SelfImprovement,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(24.dp),
        )
        Text(
          text = strings.pageMeditation,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
      }
      Text(
        text = strings.meditationIntro,
        style = MaterialTheme.typography.bodyMedium,
        color = tokens.inkMuted,
      )
    }

    // 4-4-6 Breathing Timer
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
            text = String.format(Locale.US, "%d:%02d", mins, secs),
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
        testTagName = "meditation_breathing_toggle",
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

    // Grounding Prompts Card
    SukoonCard {
      Text(
        text = strings.groundingSectionTitle,
        style = MaterialTheme.typography.titleMedium,
        color = tokens.ink,
      )
      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = if (isUrdu) activePrompt.titleUr else activePrompt.titleEn,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.accentText,
        )
        Text(
          text = if (isUrdu) activePrompt.bodyUr else activePrompt.bodyEn,
          style = MaterialTheme.typography.bodyMedium,
          color = tokens.ink,
        )
      }
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonRaisedButton(
          onClick = { promptIdx += 1 },
          testTagName = "meditation_next_grounding",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.Refresh,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(strings.tryGrounding, style = MaterialTheme.typography.labelSmall, color = tokens.ink)
        }
        SukoonRaisedButton(
          onClick = {
            val txt =
              if (isUrdu) "${activePrompt.titleUr}۔ ${activePrompt.bodyUr}"
              else "${activePrompt.titleEn}. ${activePrompt.bodyEn}"
            onSpeakText(txt)
          },
          testTagName = "meditation_speak_grounding",
        ) {
          Icon(
            imageVector = if (state.isSpeaking) Icons.Filled.Stop else Icons.AutoMirrored.Filled.VolumeUp,
            contentDescription = strings.listen,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
        }
      }
    }
  }
}

@Composable
fun MotivationCourseScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onToggleLessonCompleted: (String) -> Unit,
  onSpeakText: (String) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val isUrdu = state.prefs.isUrdu
  val lessons = MotivationCourseCatalog.lessons
  val completedCount = lessons.count { it.id in state.prefs.completedLessonIds }
  val progress = if (lessons.isEmpty()) 0f else completedCount.toFloat() / lessons.size.toFloat()

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    SukoonCard {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Icon(
          imageVector = Icons.Filled.School,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(24.dp),
        )
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = strings.pageMotivationCourse,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
          )
          Text(
            text = strings.courseSubtitle,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )
        }
      }

      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = "${strings.lessonsProgressPrefix} $completedCount / ${lessons.size}",
          style = MaterialTheme.typography.labelLarge,
          color = tokens.accentText,
        )
        Box(
          modifier =
            Modifier
              .fillMaxWidth()
              .height(10.dp)
              .clip(CircleShape)
              .background(tokens.raisedTop)
              .border(1.dp, tokens.wellBorder, CircleShape),
        ) {
          Box(
            modifier =
              Modifier
                .fillMaxWidth(progress.coerceAtLeast(0.04f))
                .fillMaxHeight()
                .clip(CircleShape)
                .background(Brush.horizontalGradient(listOf(tokens.accent.base, tokens.accent.highlight))),
          )
        }
      }
    }

    lessons.forEach { lesson ->
      val done = lesson.id in state.prefs.completedLessonIds
      val title = if (isUrdu) lesson.titleUr else lesson.titleEn
      val summary = if (isUrdu) lesson.summaryUr else lesson.summaryEn
      val reflection = if (isUrdu) lesson.reflectionUr else lesson.reflectionEn
      val actionStep = if (isUrdu) lesson.actionStepUr else lesson.actionStepEn

      SukoonCard(modifier = Modifier.testTag("course_lesson_${lesson.id}")) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "${lesson.sessionNumber}. $title",
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
            modifier = Modifier.weight(1f),
          )
          Text(
            text = "${lesson.durationMin}m",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.accentText,
          )
        }

        SukoonWell(modifier = Modifier.fillMaxWidth()) {
          Text(text = summary, style = MaterialTheme.typography.bodyMedium, color = tokens.ink)
          Text(text = reflection, style = MaterialTheme.typography.labelSmall, color = tokens.accentText)
          Text(text = actionStep, style = MaterialTheme.typography.labelSmall, color = tokens.inkMuted)
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          SukoonPrimaryButton(
            onClick = { onToggleLessonCompleted(lesson.id) },
            testTagName = "course_complete_${lesson.id}",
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
              text = if (done) strings.lessonCompleted else strings.markLessonDone,
              style = MaterialTheme.typography.labelLarge,
              color = tokens.onPrimary,
            )
          }
          SukoonRaisedButton(
            onClick = { onSpeakText("$title. $summary. $actionStep") },
            testTagName = "course_speak_${lesson.id}",
          ) {
            Icon(
              imageVector = if (state.isSpeaking) Icons.Filled.Stop else Icons.AutoMirrored.Filled.VolumeUp,
              contentDescription = strings.listen,
              tint = tokens.accentText,
              modifier = Modifier.size(18.dp),
            )
          }
        }
      }
    }
  }
}

/**
 * Independent Nutrition section covering balanced meals, hydration tracking, BMI, and nutrients.
 * Strictly separated from Quranic verses, Hadith, or Islamic stories.
 */
@Composable
fun NourishmentScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onAddWater: (Int) -> Unit,
  onToggleMeal: (String) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val isUrdu = state.prefs.isUrdu
  var selectedSubTab by remember { mutableIntStateOf(0) } // 0=Meals & Water, 1=BMI, 2=Nutrients
  var heightText by remember { mutableStateOf("") }
  var weightText by remember { mutableStateOf("") }
  var computedBmi by remember { mutableStateOf<Float?>(null) }

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    SukoonCard(contentPadding = PaddingValues(10.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        listOf(
          0 to strings.tabBarakah,
          1 to strings.tabBmi,
          2 to strings.tabNutrients,
        ).forEach { (idx, label) ->
          SukoonRaisedButton(
            onClick = { selectedSubTab = idx },
            selected = selectedSubTab == idx,
            testTagName = "nourishment_tab_$idx",
            modifier = Modifier.weight(1f),
          ) {
            Text(
              text = label,
              style = MaterialTheme.typography.labelSmall,
              color = if (selectedSubTab == idx) tokens.ink else tokens.inkMuted,
            )
          }
        }
      }
    }

    when (selectedSubTab) {
      0 -> {
        // Real Daily Hydration & Meal Tracking inside Nutrition
        SukoonCard {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = strings.nutritionHydrationTitle,
              style = MaterialTheme.typography.titleMedium,
              color = tokens.ink,
              modifier = Modifier.weight(1f),
            )
            Icon(
              imageVector = Icons.Filled.WaterDrop,
              contentDescription = strings.waterIntakeTitle,
              tint = tokens.accentText,
              modifier = Modifier.size(20.dp),
            )
          }

          SukoonWell(modifier = Modifier.fillMaxWidth()) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = strings.waterIntakeTitle,
                style = MaterialTheme.typography.labelLarge,
                color = tokens.ink,
              )
              Text(
                text = "${state.todayWellness.waterGlasses} / ${state.todayWellness.targetWaterGlasses}",
                style = MaterialTheme.typography.titleMedium,
                color = tokens.accentText,
              )
            }
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              SukoonRaisedButton(
                onClick = { onAddWater(-1) },
                testTagName = "nutrition_water_minus",
              ) {
                Icon(
                  imageVector = Icons.Filled.Remove,
                  contentDescription = strings.waterIntakeTitle,
                  tint = tokens.inkMuted,
                  modifier = Modifier.size(18.dp),
                )
              }
              SukoonPrimaryButton(
                onClick = { onAddWater(1) },
                testTagName = "nutrition_water_plus",
                modifier = Modifier.weight(1f),
              ) {
                Icon(
                  imageVector = Icons.Filled.Add,
                  contentDescription = null,
                  tint = tokens.onPrimary,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = strings.addGlass,
                  style = MaterialTheme.typography.labelLarge,
                  color = tokens.onPrimary,
                )
              }
            }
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
                testTagName = "nutrition_meal_${key.lowercase()}",
                modifier = Modifier.weight(1f),
              ) {
                Text(
                  text = if (done) "$label ✓" else label,
                  style = MaterialTheme.typography.labelSmall,
                  color = if (done) tokens.ink else tokens.inkMuted,
                )
              }
            }
          }
        }

        NutritionAndBmiCatalog.healthyEatingTips.forEach { tip ->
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
                text = if (isUrdu) tip.titleUr else tip.titleEn,
                style = MaterialTheme.typography.titleMedium,
                color = tokens.ink,
              )
            }
            SukoonWell(modifier = Modifier.fillMaxWidth()) {
              Text(
                text = if (isUrdu) tip.bodyUr else tip.bodyEn,
                style = MaterialTheme.typography.bodyMedium,
                color = tokens.ink,
              )
            }
          }
        }
      }

      1 -> {
        SukoonCard {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.MonitorWeight,
              contentDescription = null,
              tint = tokens.accentText,
              modifier = Modifier.size(22.dp),
            )
            Text(
              text = strings.bmiExplanationTitle,
              style = MaterialTheme.typography.titleMedium,
              color = tokens.ink,
            )
          }
          SukoonWell(modifier = Modifier.fillMaxWidth()) {
            Text(
              text = if (isUrdu) NutritionAndBmiCatalog.bmiGuideUr else NutritionAndBmiCatalog.bmiGuideEn,
              style = MaterialTheme.typography.bodyMedium,
              color = tokens.ink,
            )
          }

          BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val narrow = maxWidth < 340.dp
            if (narrow) {
              Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                  value = heightText,
                  onValueChange = { heightText = it },
                  label = { Text(strings.heightCmLabel) },
                  keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                  singleLine = true,
                  modifier = Modifier.fillMaxWidth().testTag("bmi_height_input"),
                )
                OutlinedTextField(
                  value = weightText,
                  onValueChange = { weightText = it },
                  label = { Text(strings.weightKgLabel) },
                  keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                  singleLine = true,
                  modifier = Modifier.fillMaxWidth().testTag("bmi_weight_input"),
                )
              }
            } else {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                OutlinedTextField(
                  value = heightText,
                  onValueChange = { heightText = it },
                  label = { Text(strings.heightCmLabel) },
                  keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                  singleLine = true,
                  modifier = Modifier.weight(1f).testTag("bmi_height_input"),
                )
                OutlinedTextField(
                  value = weightText,
                  onValueChange = { weightText = it },
                  label = { Text(strings.weightKgLabel) },
                  keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                  singleLine = true,
                  modifier = Modifier.weight(1f).testTag("bmi_weight_input"),
                )
              }
            }
          }

          SukoonPrimaryButton(
            onClick = {
              val h = heightText.trim().toFloatOrNull() ?: 0f
              val w = weightText.trim().toFloatOrNull() ?: 0f
              computedBmi = NutritionAndBmiCatalog.calculateBmi(w, h)
            },
            testTagName = "bmi_calculate_button",
            modifier = Modifier.fillMaxWidth(),
          ) {
            Text(
              text = strings.calculateBmi,
              style = MaterialTheme.typography.labelLarge,
              color = tokens.onPrimary,
            )
          }

          computedBmi?.let { bmi ->
            SukoonWell(modifier = Modifier.fillMaxWidth()) {
              Text(
                text = "${strings.yourBmiResult}: ${String.format(Locale.US, "%.1f", bmi)}",
                style = MaterialTheme.typography.headlineMedium,
                color = tokens.accentText,
              )
              Text(
                text = NutritionAndBmiCatalog.bmiCategoryLabel(bmi, isUrdu),
                style = MaterialTheme.typography.labelLarge,
                color = tokens.ink,
              )
            }
          }
        }

        SukoonCard {
          Text(
            text = strings.bmiChartTitle,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
          )
          SukoonWell(modifier = Modifier.fillMaxWidth()) {
            NutritionAndBmiCatalog.internationalBmiChart.forEach { row ->
              Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Text(
                  text = "${row.heightCm} cm",
                  style = MaterialTheme.typography.labelLarge,
                  color = tokens.ink,
                )
                Text(
                  text = row.idealRangeKg,
                  style = MaterialTheme.typography.bodyMedium,
                  color = tokens.accentText,
                )
              }
            }
          }
        }
      }

      else -> {
        SukoonCard {
          Text(
            text = strings.nutrientsIntro,
            style = MaterialTheme.typography.bodyMedium,
            color = tokens.inkMuted,
          )
        }
        val iconsList =
          listOf(
            Icons.Filled.FitnessCenter,
            Icons.Filled.Bolt,
            Icons.Filled.WbSunny,
            Icons.Filled.Spa,
            Icons.Filled.LocalDining,
          )
        NutritionAndBmiCatalog.nutrientGroups.forEachIndexed { index, nutrient ->
          SukoonCard {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Icon(
                imageVector = iconsList[index.mod(iconsList.size)],
                contentDescription = null,
                tint = tokens.accentText,
                modifier = Modifier.size(22.dp),
              )
              Text(
                text = if (isUrdu) nutrient.nameUr else nutrient.nameEn,
                style = MaterialTheme.typography.titleMedium,
                color = tokens.ink,
              )
            }
            SukoonWell(modifier = Modifier.fillMaxWidth()) {
              Text(
                text = if (isUrdu) nutrient.roleUr else nutrient.roleEn,
                style = MaterialTheme.typography.bodyMedium,
                color = tokens.ink,
              )
              Text(
                text = if (isUrdu) nutrient.sourcesUr else nutrient.sourcesEn,
                style = MaterialTheme.typography.labelSmall,
                color = tokens.accentText,
              )
            }
          }
        }
      }
    }
  }
}
