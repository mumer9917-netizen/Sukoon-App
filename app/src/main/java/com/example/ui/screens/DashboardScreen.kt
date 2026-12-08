package com.example.ui.screens

import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Cyclone
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.AppStrings
import com.example.data.content.IslamicContentType
import com.example.data.content.NutritionAndBmiCatalog
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.NotoSansArabicFamily
import com.example.ui.theme.SukoonCard
import com.example.ui.theme.SukoonDestination
import com.example.ui.theme.SukoonPrimaryButton
import com.example.ui.theme.SukoonRaisedButton
import com.example.ui.theme.SukoonWell
import com.example.ui.viewmodel.SukoonUiState

@Composable
fun DashboardScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onNavigate: (SukoonDestination) -> Unit,
  onNextQuote: () -> Unit,
  onNextIslamicDay: () -> Unit,
  onToggleFavorite: () -> Unit,
  onToggleSpeakQuote: () -> Unit,
  onSpeakText: (String) -> Unit,
  onInstantBoost: () -> Unit,
  onDismissBoost: () -> Unit,
  onAddWater: (Int) -> Unit,
  onToggleMeal: (String) -> Unit,
  onAdjustSleep: (Int) -> Unit,
  onLogMood: (String) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val context = LocalContext.current
  val isUrdu = state.prefs.isUrdu
  val simplified = state.prefs.simplifiedLayout
  val quote = state.activeQuote
  val islamic = state.activeIslamicEntry
  val isSaved = quote.id in state.favoriteQuoteIds

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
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

    // 1. TOP PRIORITY: Daily Inspiration & Motivation (Auto Day/Night)
    SukoonCard {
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
            imageVector = if (state.isDaytime) Icons.Filled.WbSunny else Icons.Filled.NightsStay,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(20.dp),
          )
          Text(
            text = strings.dailyIslamicTitle,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
          )
        }
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = if (state.isDaytime) strings.autoDayGreeting else strings.autoNightGreeting,
          style = MaterialTheme.typography.labelSmall,
          color = tokens.accentText,
        )
      }

      val islamicTypeLabel =
        when (islamic.type) {
          IslamicContentType.QURAN -> strings.typeQuran
          IslamicContentType.HADITH -> strings.typeHadith
          IslamicContentType.STORY -> strings.typeStory
        }

      // Daily Islamic Reading Preview Card
      SukoonWell(modifier = Modifier.fillMaxWidth(), contentPadding = PaddingValues(14.dp)) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            text = "${strings.dayCyclePrefix} ${islamic.dayNumber}/31 • $islamicTypeLabel",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.accentText,
          )
          Text(
            text = "${strings.islamicReferenceLabel}: ${if (isUrdu) islamic.sourceUr else islamic.sourceEn}",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )
        }

        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
          Text(
            text = islamic.arabicText,
            style =
              MaterialTheme.typography.titleMedium.copy(
                fontFamily = NotoSansArabicFamily,
                fontSize = 18.sp,
                lineHeight = 32.sp,
              ),
            color = tokens.ink,
            textAlign = TextAlign.Start,
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
          )
        }

        Text(
          text = if (isUrdu) islamic.titleUr else islamic.titleEn,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.accentText,
        )
        Text(
          text = if (isUrdu) islamic.bodyUr else islamic.bodyEn,
          style = MaterialTheme.typography.bodyMedium,
          color = tokens.ink,
        )
        Text(
          text = if (isUrdu) islamic.reflectionUr else islamic.reflectionEn,
          style = MaterialTheme.typography.labelSmall,
          color = tokens.inkMuted,
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonRaisedButton(
          onClick = {
            val spoken =
              if (isUrdu) "${islamic.titleUr}۔ ${islamic.bodyUr}۔ ${islamic.reflectionUr}"
              else "${islamic.titleEn}. ${islamic.bodyEn}. ${islamic.reflectionEn}"
            onSpeakText(spoken)
          },
          testTagName = "home_islamic_listen_button",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = if (state.isSpeaking) Icons.Filled.Stop else Icons.AutoMirrored.Filled.VolumeUp,
            contentDescription = strings.listen,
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
        SukoonRaisedButton(
          onClick = onNextIslamicDay,
          testTagName = "home_next_islamic_day_button",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.Refresh,
            contentDescription = strings.nextEntry,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = strings.nextEntry,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.ink,
          )
        }
      }

      SukoonRaisedButton(
        onClick = { onNavigate(SukoonDestination.ISLAMIC_SERIES) },
        testTagName = "home_browse_islamic_series_button",
        modifier = Modifier.fillMaxWidth(),
      ) {
        Icon(
          imageVector = Icons.AutoMirrored.Filled.MenuBook,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = strings.browseIslamicSeries,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.ink,
        )
      }

      // Daily Motivation Quote Well
      SukoonWell(modifier = Modifier.fillMaxWidth(), contentPadding = PaddingValues(14.dp)) {
        Text(
          text = if (isUrdu) quote.categoryUr else quote.categoryEn,
          style = MaterialTheme.typography.labelSmall,
          color = tokens.accentText,
        )
        Text(
          text = "\"${if (isUrdu) quote.textUr else quote.textEn}\"",
          style = MaterialTheme.typography.titleMedium,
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
          )
        }

        SukoonRaisedButton(
          onClick = onToggleSpeakQuote,
          selected = state.isSpeaking,
          testTagName = "dashboard_listen_button",
        ) {
          Icon(
            imageVector = if (state.isSpeaking) Icons.Filled.Stop else Icons.AutoMirrored.Filled.VolumeUp,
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
                  putExtra(Intent.EXTRA_TEXT, "$shareBody — ${strings.appTitle}")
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

    // 2A. SEPARATE CORE FEATURE 1: NUTRITION (Strictly food, balance, hydration & BMI — zero religious mixing)
    val dailyTip =
      NutritionAndBmiCatalog.healthyEatingTips[
        state.islamicDayOffset.mod(NutritionAndBmiCatalog.healthyEatingTips.size)
      ]
    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = strings.nutritionPriorityTitle,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
        Icon(
          imageVector = Icons.Filled.Restaurant,
          contentDescription = strings.nutritionPriorityTitle,
          tint = tokens.accentText,
          modifier = Modifier.size(20.dp),
        )
      }
      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = if (isUrdu) dailyTip.titleUr else dailyTip.titleEn,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.accentText,
        )
        Text(
          text = if (isUrdu) dailyTip.bodyUr else dailyTip.bodyEn,
          style = MaterialTheme.typography.bodyMedium,
          color = tokens.ink,
        )
      }
      SukoonRaisedButton(
        onClick = { onNavigate(SukoonDestination.NOURISHMENT) },
        testTagName = "home_open_nutrition_button",
        modifier = Modifier.fillMaxWidth(),
      ) {
        Text(
          text = strings.openNutritionGuide,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.ink,
        )
      }
    }

    // 2B. CORE FEATURE 2: EXERCISE
    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = strings.exercisePriorityTitle,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
          )
          Text(
            text = "${strings.tailoredForPrefix} ${strings.categoryTitle(state.prefs.accessibilityCategory)}",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.accentText,
          )
        }
        Spacer(modifier = Modifier.width(8.dp))
        SukoonWell(cornerRadius = 12.dp, contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)) {
          Text(
            text = "${state.todayWellness.stretchMinutes}m",
            style = MaterialTheme.typography.labelLarge,
            color = tokens.ink,
          )
        }
      }
      SukoonPrimaryButton(
        onClick = { onNavigate(SukoonDestination.EXERCISE) },
        testTagName = "home_open_exercise_button",
        modifier = Modifier.fillMaxWidth(),
      ) {
        Icon(
          imageVector = Icons.Filled.AccessibilityNew,
          contentDescription = null,
          tint = tokens.onPrimary,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = strings.openExercisePage,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.onPrimary,
        )
      }
    }

    // 2C. CORE FEATURE 3: DAILY MEAL & REST
    val sleepHours = state.todayWellness.sleepMinutes / 60
    val sleepMins = state.todayWellness.sleepMinutes % 60
    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = strings.dailyMealPriorityTitle,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
        Text(
          text = "${strings.restLabel}: ${sleepHours}h ${sleepMins}m",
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
            testTagName = "home_meal_${key.lowercase()}",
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
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonRaisedButton(
          onClick = { onAdjustSleep(-30) },
          testTagName = "home_sleep_minus",
          modifier = Modifier.weight(1f),
        ) {
          Text("${strings.restLabel} -30m", style = MaterialTheme.typography.labelSmall, color = tokens.ink)
        }
        SukoonRaisedButton(
          onClick = { onAdjustSleep(30) },
          testTagName = "home_sleep_plus",
          modifier = Modifier.weight(1f),
        ) {
          Text("${strings.restLabel} +30m", style = MaterialTheme.typography.labelSmall, color = tokens.ink)
        }
      }
    }

    // 2D. CORE FEATURE 4: WATER INTAKE (Responsive container layout — zero IntrinsicSize clipping)
    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = strings.waterIntakeTitle,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
        Icon(
          imageVector = Icons.Filled.WaterDrop,
          contentDescription = strings.waterIntakeTitle,
          tint = tokens.accentText,
          modifier = Modifier.size(20.dp),
        )
      }
      BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val compactWidth = maxWidth < 330.dp
        if (compactWidth) {
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            WaterCounterWell(
              waterGlasses = state.todayWellness.waterGlasses,
              targetWaterGlasses = state.todayWellness.targetWaterGlasses,
              modifier = Modifier.fillMaxWidth(),
            )
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              SukoonRaisedButton(
                onClick = { onAddWater(-1) },
                testTagName = "dashboard_remove_water_button",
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
                testTagName = "dashboard_add_water_button",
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
        } else {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            WaterCounterWell(
              waterGlasses = state.todayWellness.waterGlasses,
              targetWaterGlasses = state.todayWellness.targetWaterGlasses,
              modifier = Modifier.weight(1f),
            )
            SukoonRaisedButton(
              onClick = { onAddWater(-1) },
              testTagName = "dashboard_remove_water_button",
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
              testTagName = "dashboard_add_water_button",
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
      }
    }

    // 3. COMPACT WEEKLY MOOD TRACKER + MOOD TAB SHORTCUT
    val activeMood = state.todayWellness.moodKey
    val moodDisplayName = moodLabel(activeMood, strings)
    SukoonCard {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(modifier = Modifier.weight(1f)) {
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
        Spacer(modifier = Modifier.width(8.dp))
        SukoonRaisedButton(
          onClick = { onNavigate(SukoonDestination.MOOD_HISTORY) },
          testTagName = "home_mood_graph_button",
        ) {
          Icon(
            imageVector = Icons.Filled.Insights,
            contentDescription = strings.viewMoodGraph,
            tint = tokens.accentText,
            modifier = Modifier.size(16.dp),
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = strings.viewMoodGraph,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.ink,
          )
        }
      }

      val last7 = state.recentWellness.take(7).reversed()
      if (last7.isNotEmpty()) {
        SukoonWell(modifier = Modifier.fillMaxWidth()) {
          Row(
            modifier = Modifier.fillMaxWidth().height(36.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.Bottom,
          ) {
            last7.forEach { day ->
              val fraction =
                when (day.moodKey) {
                  "CALM" -> 1.0f
                  "DETERMINED" -> 0.78f
                  "TIRED" -> 0.52f
                  else -> 0.32f
                }
              Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom,
              ) {
                Box(
                  modifier =
                    Modifier
                      .fillMaxWidth()
                      .fillMaxHeight(fraction)
                      .clip(RoundedCornerShape(6.dp))
                      .background(Brush.verticalGradient(listOf(tokens.accent.highlight, tokens.accent.base))),
                )
              }
            }
          }
        }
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
                )
              }
            }
          }
        }
      }
    }

    // 4. QUICK SHORTCUTS BELOW
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonRaisedButton(
          onClick = { onNavigate(SukoonDestination.MEDITATION) },
          testTagName = "home_shortcut_meditation",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.SelfImprovement,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(strings.pageMeditation, style = MaterialTheme.typography.labelSmall, color = tokens.ink)
        }
        SukoonRaisedButton(
          onClick = { onNavigate(SukoonDestination.MOTIVATION_COURSE) },
          testTagName = "home_shortcut_course",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.School,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(strings.pageMotivationCourse, style = MaterialTheme.typography.labelSmall, color = tokens.ink)
        }
      }
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonRaisedButton(
          onClick = { onNavigate(SukoonDestination.DIARY) },
          testTagName = "home_shortcut_diary",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.Book,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(strings.pageDiary, style = MaterialTheme.typography.labelSmall, color = tokens.ink)
        }
        SukoonRaisedButton(
          onClick = { onNavigate(SukoonDestination.MEDS) },
          testTagName = "home_shortcut_meds",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.Medication,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(strings.pageMeds, style = MaterialTheme.typography.labelSmall, color = tokens.ink)
        }
      }
      SukoonRaisedButton(
        onClick = { onNavigate(SukoonDestination.TRACK) },
        testTagName = "home_shortcut_track",
        modifier = Modifier.fillMaxWidth(),
      ) {
        Icon(
          imageVector = Icons.Filled.Checklist,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(strings.openTrackPage, style = MaterialTheme.typography.labelSmall, color = tokens.ink)
      }
    }
  }
}

@Composable
private fun WaterCounterWell(
  waterGlasses: Int,
  targetWaterGlasses: Int,
  modifier: Modifier = Modifier,
) {
  val tokens = LocalSukoonTokens.current
  SukoonWell(modifier = modifier) {
    Row(verticalAlignment = Alignment.Bottom) {
      Text(
        text = "$waterGlasses",
        style = MaterialTheme.typography.displaySmall,
        color = tokens.ink,
      )
      Text(
        text = " / $targetWaterGlasses",
        style = MaterialTheme.typography.bodyMedium,
        color = tokens.inkMuted,
        modifier = Modifier.padding(bottom = 4.dp),
      )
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
