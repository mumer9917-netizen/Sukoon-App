package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Cyclone
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.content.AppStrings
import com.example.data.content.IslamicContentCatalog
import com.example.data.content.IslamicContentType
import com.example.data.content.PrivacyPolicyContent
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.NotoSansArabicFamily
import com.example.ui.theme.SukoonCard
import com.example.ui.theme.SukoonDestination
import com.example.ui.theme.SukoonPrimaryButton
import com.example.ui.theme.SukoonRaisedButton
import com.example.ui.theme.SukoonWell
import com.example.ui.viewmodel.SukoonUiState

@Composable
fun MoodHistoryScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onLogMood: (String) -> Unit,
  onNavigate: (SukoonDestination) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val last7 = state.recentWellness.take(7).reversed()

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    SukoonCard {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Icon(
          imageVector = Icons.Filled.Insights,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(22.dp),
        )
        Text(
          text = strings.moodGraphTitle,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
      }

      if (last7.isEmpty()) {
        SukoonWell(modifier = Modifier.fillMaxWidth()) {
          Text(
            text = strings.moodNoLogsYet,
            style = MaterialTheme.typography.bodyMedium,
            color = tokens.inkMuted,
          )
        }
      } else {
        SukoonWell(modifier = Modifier.fillMaxWidth(), contentPadding = PaddingValues(14.dp)) {
          val lineColor = tokens.accent.base
          val dotColor = tokens.accentText
          val guideColor = tokens.wellBorder
          val scores =
            last7.map { day ->
              when (day.moodKey) {
                "CALM" -> 4f
                "DETERMINED" -> 3f
                "TIRED" -> 2f
                else -> 1f
              }
            }

          Canvas(modifier = Modifier.fillMaxWidth().height(140.dp)) {
            val h = size.height
            val w = size.width
            val padY = 16f
            val padX = 16f
            val usableH = (h - padY * 2).coerceAtLeast(1f)
            val usableW = (w - padX * 2).coerceAtLeast(1f)

            for (level in 1..4) {
              val y = padY + usableH * (1f - (level - 1f) / 3f)
              drawLine(
                color = guideColor,
                start = Offset(padX, y),
                end = Offset(w - padX, y),
                strokeWidth = 2f,
              )
            }

            val points =
              scores.mapIndexed { idx, score ->
                val x =
                  if (scores.size == 1) w / 2f
                  else padX + usableW * (idx.toFloat() / (scores.size - 1).toFloat())
                val y = padY + usableH * (1f - (score - 1f) / 3f)
                Offset(x, y)
              }

            if (points.size >= 2) {
              val path = Path().apply {
                moveTo(points.first().x, points.first().y)
                points.drop(1).forEach { pt -> lineTo(pt.x, pt.y) }
              }
              drawPath(
                path = path,
                color = lineColor,
                style = Stroke(width = 6f, cap = StrokeCap.Round),
              )
            }

            points.forEach { pt ->
              drawCircle(color = dotColor, radius = 9f, center = pt)
            }
          }

          CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              last7.forEach { day ->
                Text(
                  text = day.dateKey.takeLast(5),
                  style = MaterialTheme.typography.labelSmall,
                  color = tokens.inkMuted,
                )
              }
            }
          }
        }
      }
    }

    val counts =
      state.recentMoods.groupingBy<com.example.data.local.MoodCheckInEntity, String> { it.moodKey }.eachCount()
    SukoonCard {
      Text(
        text = strings.moodDistributionTitle,
        style = MaterialTheme.typography.titleMedium,
        color = tokens.ink,
      )
      val moodKeys =
        listOf(
          Triple("CALM", strings.moodCalm, Icons.Filled.Spa),
          Triple("DETERMINED", strings.moodDetermined, Icons.Filled.EmojiEvents),
          Triple("TIRED", strings.moodTired, Icons.Filled.Bedtime),
          Triple("OVERWHELMED", strings.moodOverwhelmed, Icons.Filled.Cyclone),
        )
      moodKeys.chunked(2).forEach { pair ->
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          pair.forEach { (key, label, icon) ->
            SukoonWell(modifier = Modifier.weight(1f)) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Icon(
                  imageVector = icon,
                  contentDescription = null,
                  tint = tokens.accentText,
                  modifier = Modifier.size(16.dp),
                )
                Text(text = label, style = MaterialTheme.typography.labelLarge, color = tokens.ink)
              }
              Text(
                text = "${counts[key] ?: 0}",
                style = MaterialTheme.typography.displaySmall,
                color = tokens.accentText,
              )
            }
          }
        }
      }

      // 2x2 responsive quick mood check-in buttons
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        moodKeys.chunked(2).forEach { rowItems ->
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            rowItems.forEach { (key, label, icon) ->
              val selected = state.todayWellness.moodKey == key
              SukoonRaisedButton(
                onClick = { onLogMood(key) },
                selected = selected,
                testTagName = "mood_history_log_${key.lowercase()}",
                modifier = Modifier.weight(1f),
              ) {
                Icon(
                  imageVector = icon,
                  contentDescription = null,
                  tint = if (selected) tokens.accentText else tokens.inkMuted,
                  modifier = Modifier.size(16.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = label,
                  style = MaterialTheme.typography.labelSmall,
                  color = if (selected) tokens.ink else tokens.inkMuted,
                )
              }
            }
          }
        }
      }

      SukoonRaisedButton(
        onClick = { onNavigate(SukoonDestination.DIARY) },
        testTagName = "mood_history_open_diary",
        modifier = Modifier.fillMaxWidth(),
      ) {
        Icon(
          imageVector = Icons.Filled.Book,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = strings.pageDiary,
          style = MaterialTheme.typography.labelLarge,
          color = tokens.ink,
        )
      }
    }
  }
}

/**
 * 5th primary bottom-nav tab: Dedicated Daily Wellness Tracking page driven solely by real local records.
 */
@Composable
fun TrackScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onAddWater: (Int) -> Unit,
  onToggleMeal: (String) -> Unit,
  onAdjustSleep: (Int) -> Unit,
  onNavigate: (SukoonDestination) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val today = state.todayWellness
  val sleepHours = today.sleepMinutes / 60
  val sleepMins = today.sleepMinutes % 60

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // Today's Wellness Summary Card
    SukoonCard {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Icon(
          imageVector = Icons.Filled.Checklist,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(22.dp),
        )
        Text(
          text = strings.trackTodayTitle,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
      }

      // Water Hydration Control
      SukoonWell(modifier = Modifier.fillMaxWidth()) {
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
              imageVector = Icons.Filled.WaterDrop,
              contentDescription = null,
              tint = tokens.accentText,
              modifier = Modifier.size(18.dp),
            )
            Text(
              text = strings.waterIntakeTitle,
              style = MaterialTheme.typography.labelLarge,
              color = tokens.ink,
            )
          }
          Text(
            text = "${today.waterGlasses} / ${today.targetWaterGlasses}",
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
            testTagName = "track_water_minus",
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
            testTagName = "track_water_plus",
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

      // Meals + Rest Control
      SukoonWell(modifier = Modifier.fillMaxWidth()) {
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
              imageVector = Icons.Filled.Restaurant,
              contentDescription = null,
              tint = tokens.accentText,
              modifier = Modifier.size(18.dp),
            )
            Text(
              text = strings.homeMealsRest,
              style = MaterialTheme.typography.labelLarge,
              color = tokens.ink,
            )
          }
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
              Triple("NASHTA", strings.nashta, today.nashtaDone),
              Triple("LUNCH", strings.lunch, today.lunchDone),
              Triple("DINNER", strings.dinner, today.dinnerDone),
            )
          meals.forEach { (key, label, done) ->
            SukoonRaisedButton(
              onClick = { onToggleMeal(key) },
              selected = done,
              testTagName = "track_meal_${key.lowercase()}",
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
            testTagName = "track_sleep_minus",
            modifier = Modifier.weight(1f),
          ) {
            Text("${strings.restLabel} -30m", style = MaterialTheme.typography.labelSmall, color = tokens.ink)
          }
          SukoonRaisedButton(
            onClick = { onAdjustSleep(30) },
            testTagName = "track_sleep_plus",
            modifier = Modifier.weight(1f),
          ) {
            Text("${strings.restLabel} +30m", style = MaterialTheme.typography.labelSmall, color = tokens.ink)
          }
        }
      }

      // Movement & Calm Sessions Metrics
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonWell(modifier = Modifier.weight(1f)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.AccessibilityNew,
              contentDescription = null,
              tint = tokens.accentText,
              modifier = Modifier.size(16.dp),
            )
            Text(
              text = strings.trackActiveMinutesLabel,
              style = MaterialTheme.typography.labelSmall,
              color = tokens.inkMuted,
            )
          }
          Text(
            text = "${today.stretchMinutes}m",
            style = MaterialTheme.typography.headlineMedium,
            color = tokens.ink,
          )
        }

        SukoonWell(modifier = Modifier.weight(1f)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.SelfImprovement,
              contentDescription = null,
              tint = tokens.accentText,
              modifier = Modifier.size(16.dp),
            )
            Text(
              text = strings.trackCalmSessionsLabel,
              style = MaterialTheme.typography.labelSmall,
              color = tokens.inkMuted,
            )
          }
          Text(
            text = "${today.calmSessionsCompleted}",
            style = MaterialTheme.typography.headlineMedium,
            color = tokens.ink,
          )
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonRaisedButton(
          onClick = { onNavigate(SukoonDestination.EXERCISE) },
          testTagName = "track_open_exercise",
          modifier = Modifier.weight(1f),
        ) {
          Text(strings.pageExercise, style = MaterialTheme.typography.labelSmall, color = tokens.ink)
        }
        SukoonRaisedButton(
          onClick = { onNavigate(SukoonDestination.MEDITATION) },
          testTagName = "track_open_meditation",
          modifier = Modifier.weight(1f),
        ) {
          Text(strings.pageMeditation, style = MaterialTheme.typography.labelSmall, color = tokens.ink)
        }
      }
    }

    // Real Recorded Daily Wellness History (Zero Fake Data)
    SukoonCard {
      Text(
        text = strings.trackConsistencyTitle,
        style = MaterialTheme.typography.titleMedium,
        color = tokens.ink,
      )
      if (state.recentWellness.isEmpty()) {
        SukoonWell(modifier = Modifier.fillMaxWidth()) {
          Text(
            text = strings.trackNoHistoryYet,
            style = MaterialTheme.typography.bodyMedium,
            color = tokens.inkMuted,
          )
        }
      } else {
        state.recentWellness.take(7).forEach { day ->
          val mealCount = listOf(day.nashtaDone, day.lunchDone, day.dinnerDone).count { it }
          val hrs = day.sleepMinutes / 60
          val mins = day.sleepMinutes % 60
          SukoonWell(modifier = Modifier.fillMaxWidth()) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = day.dateKey,
                style = MaterialTheme.typography.labelLarge,
                color = tokens.accentText,
              )
              Text(
                text = moodLabel(day.moodKey, strings),
                style = MaterialTheme.typography.labelSmall,
                color = tokens.ink,
              )
            }
            Text(
              text =
                "${strings.water}: ${day.waterGlasses}/${day.targetWaterGlasses} • ${strings.dailyMealPriorityTitle}: $mealCount/3 • ${strings.restLabel}: ${hrs}h ${mins}m • ${strings.trackActiveMinutesLabel}: ${day.stretchMinutes}m",
              style = MaterialTheme.typography.labelSmall,
              color = tokens.inkMuted,
            )
          }
        }
      }
    }
  }
}

/**
 * Independent Islamic Content section with Quranic Verses, Hadith, and Historical Events,
 * complete with Reference, Narrator/Context, Authenticity/Verification Notes, and Prev/Next browsing.
 */
@Composable
fun IslamicSeriesScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onPrevDay: () -> Unit,
  onNextDay: () -> Unit,
  onSpeakText: (String) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val isUrdu = state.prefs.isUrdu
  var filterType by remember { mutableStateOf<IslamicContentType?>(null) }

  val filtered =
    IslamicContentCatalog.entries.filter { filterType == null || it.type == filterType }
  val featured = state.activeIslamicEntry

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    // Featured / Quick Day Selector + Category Filter Tabs (2x2 clean grid so zero clipping)
    SukoonCard(contentPadding = PaddingValues(12.dp)) {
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
            imageVector = Icons.AutoMirrored.Filled.MenuBook,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(20.dp),
          )
          Text(
            text = strings.browseIslamicSeries,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
          )
        }
        Text(
          text = "${strings.dayCyclePrefix} ${featured.dayNumber}/31",
          style = MaterialTheme.typography.labelSmall,
          color = tokens.accentText,
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        SukoonRaisedButton(
          onClick = onPrevDay,
          testTagName = "islamic_prev_entry_button",
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Filled.ChevronLeft,
            contentDescription = strings.prevEntry,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(strings.prevEntry, style = MaterialTheme.typography.labelSmall, color = tokens.ink)
        }
        SukoonRaisedButton(
          onClick = onNextDay,
          testTagName = "islamic_next_entry_button",
          modifier = Modifier.weight(1f),
        ) {
          Text(strings.nextEntry, style = MaterialTheme.typography.labelSmall, color = tokens.ink)
          Spacer(modifier = Modifier.width(4.dp))
          Icon(
            imageVector = Icons.Filled.ChevronRight,
            contentDescription = strings.nextEntry,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
        }
      }

      val filters =
        listOf(
          null to strings.allEntries,
          IslamicContentType.QURAN to strings.typeQuran,
          IslamicContentType.HADITH to strings.typeHadith,
          IslamicContentType.STORY to strings.typeStory,
        )
      Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        filters.chunked(2).forEach { pair ->
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            pair.forEach { (type, label) ->
              SukoonRaisedButton(
                onClick = { filterType = type },
                selected = filterType == type,
                testTagName = "islamic_filter_${type?.name?.lowercase() ?: "all"}",
                modifier = Modifier.weight(1f),
              ) {
                Text(
                  text = label,
                  style = MaterialTheme.typography.labelSmall,
                  color = if (filterType == type) tokens.ink else tokens.inkMuted,
                )
              }
            }
          }
        }
      }
    }

    filtered.forEach { entry ->
      val typeLabel =
        when (entry.type) {
          IslamicContentType.QURAN -> strings.typeQuran
          IslamicContentType.HADITH -> strings.typeHadith
          IslamicContentType.STORY -> strings.typeStory
        }
      SukoonCard(modifier = Modifier.testTag("islamic_day_card_${entry.dayNumber}")) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "${strings.dayCyclePrefix} ${entry.dayNumber}/31 • $typeLabel",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.accentText,
          )
        }

        SukoonWell(modifier = Modifier.fillMaxWidth()) {
          CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            Text(
              text = entry.arabicText,
              style =
                MaterialTheme.typography.titleMedium.copy(
                  fontFamily = NotoSansArabicFamily,
                  fontSize = 18.sp,
                  lineHeight = 32.sp,
                ),
              color = tokens.ink,
              textAlign = TextAlign.Start,
              modifier = Modifier.fillMaxWidth(),
            )
          }
          Text(
            text = if (isUrdu) entry.titleUr else entry.titleEn,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.accentText,
          )
          Text(
            text = if (isUrdu) entry.bodyUr else entry.bodyEn,
            style = MaterialTheme.typography.bodyMedium,
            color = tokens.ink,
          )
          Text(
            text = if (isUrdu) entry.reflectionUr else entry.reflectionEn,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )
        }

        // Structured Reference, Narrator/Context & Authenticity/Verification Box
        SukoonWell(modifier = Modifier.fillMaxWidth(), contentPadding = PaddingValues(10.dp)) {
          Text(
            text = "${strings.islamicReferenceLabel}: ${if (isUrdu) entry.sourceUr else entry.sourceEn}",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.ink,
          )
          Text(
            text = "${strings.islamicNarratorContextLabel}: ${if (isUrdu) entry.narratorOrDateUr else entry.narratorOrDateEn}",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )
          Text(
            text = "${strings.islamicAuthenticityLabel}: ${if (isUrdu) entry.authenticityOrNoteUr else entry.authenticityOrNoteEn}",
            style = MaterialTheme.typography.labelSmall,
            color = tokens.accentText,
          )
        }

        SukoonRaisedButton(
          onClick = {
            val txt =
              if (isUrdu) "${entry.titleUr}۔ ${entry.bodyUr}۔ ${entry.reflectionUr}"
              else "${entry.titleEn}. ${entry.bodyEn}. ${entry.reflectionEn}"
            onSpeakText(txt)
          },
          modifier = Modifier.fillMaxWidth(),
        ) {
          Icon(
            imageVector = if (state.isSpeaking) Icons.Filled.Stop else Icons.AutoMirrored.Filled.VolumeUp,
            contentDescription = strings.listen,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = if (state.isSpeaking) strings.stopAudio else strings.listen,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.ink,
          )
        }
      }
    }
  }
}

@Composable
fun AboutAppScreen(
  strings: AppStrings,
) {
  val tokens = LocalSukoonTokens.current
  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    SukoonCard {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Image(
          painter = painterResource(id = R.drawable.img_sukoon_logo_1796648302744),
          contentDescription = strings.appTitle,
          contentScale = ContentScale.Crop,
          modifier =
            Modifier
              .size(60.dp)
              .clip(RoundedCornerShape(16.dp))
              .border(1.dp, tokens.cardBorder, RoundedCornerShape(16.dp)),
        )
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = strings.appTitle,
            style = MaterialTheme.typography.headlineMedium,
            color = tokens.ink,
          )
          Text(
            text = strings.appVersionLabel,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.accentText,
          )
        }
      }

      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = strings.aboutAppOverview,
          style = MaterialTheme.typography.bodyMedium,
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
          imageVector = Icons.Filled.Info,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(20.dp),
        )
        Text(
          text = strings.pageAboutApp,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
      }
      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        strings.aboutFeaturesList.forEach { bullet ->
          Text(
            text = bullet,
            style = MaterialTheme.typography.bodyMedium,
            color = tokens.ink,
          )
        }
      }
    }

    SukoonCard {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Icon(
          imageVector = Icons.Filled.Person,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(20.dp),
        )
        Text(
          text = strings.creatorAttributionTitle,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
      }
      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = strings.creatorName,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Icon(
            imageVector = Icons.Filled.Call,
            contentDescription = strings.creatorContactLabel,
            tint = tokens.accentText,
            modifier = Modifier.size(16.dp),
          )
          Text(
            text = "${strings.creatorContactLabel}: ${strings.creatorContactNumber}",
            style = MaterialTheme.typography.bodyMedium,
            color = tokens.accentText,
          )
        }
      }
    }
  }
}

@Composable
fun PrivacySecurityScreen(
  state: SukoonUiState,
  strings: AppStrings,
) {
  val tokens = LocalSukoonTokens.current
  val isUrdu = state.prefs.isUrdu

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    SukoonCard {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Icon(
          imageVector = Icons.Filled.OfflinePin,
          contentDescription = null,
          tint = tokens.accentText,
          modifier = Modifier.size(22.dp),
        )
        Text(
          text = strings.pagePrivacySecurity,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
      }
      SukoonWell(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = strings.offlinePrivacyInfo,
          style = MaterialTheme.typography.bodyMedium,
          color = tokens.ink,
        )
      }
    }

    PrivacyPolicyContent.sections.forEach { section ->
      SukoonCard {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Icon(
            imageVector = Icons.Filled.Security,
            contentDescription = null,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
          Text(
            text = if (isUrdu) section.titleUr else section.titleEn,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.accentText,
          )
        }
        Text(
          text = if (isUrdu) section.bodyUr else section.bodyEn,
          style = MaterialTheme.typography.bodyMedium,
          color = tokens.ink,
        )
      }
    }
  }
}
