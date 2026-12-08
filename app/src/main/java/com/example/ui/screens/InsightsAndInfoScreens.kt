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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Cyclone
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Stop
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
import com.example.ui.theme.SukoonRaisedButton
import com.example.ui.theme.SukoonWell
import com.example.ui.viewmodel.SukoonUiState

@Composable
fun MoodHistoryScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onLogMood: (String) -> Unit,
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

            // 4 horizontal guide lines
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

    // Mood Distribution Summary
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
                Icon(imageVector = icon, contentDescription = null, tint = tokens.accentText, modifier = Modifier.size(16.dp))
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

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        moodKeys.forEach { (key, label, _) ->
          SukoonRaisedButton(
            onClick = { onLogMood(key) },
            selected = state.todayWellness.moodKey == key,
            modifier = Modifier.weight(1f),
          ) {
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = tokens.ink)
          }
        }
      }
    }
  }
}

@Composable
fun IslamicSeriesScreen(
  state: SukoonUiState,
  strings: AppStrings,
  onSpeakText: (String) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val isUrdu = state.prefs.isUrdu
  var filterType by remember { mutableStateOf<IslamicContentType?>(null) }

  val filtered =
    IslamicContentCatalog.entries.filter { filterType == null || it.type == filterType }

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    SukoonCard(contentPadding = PaddingValues(10.dp)) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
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
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        listOf(
          null to strings.allEntries,
          IslamicContentType.QURAN to strings.typeQuran,
          IslamicContentType.HADITH to strings.typeHadith,
          IslamicContentType.STORY to strings.typeStory,
        ).forEach { (type, label) ->
          SukoonRaisedButton(
            onClick = { filterType = type },
            selected = filterType == type,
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
          Text(
            text = if (isUrdu) entry.sourceUr else entry.sourceEn,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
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
