package com.example.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.AccessibilityNew
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Medication
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.AppStrings
import com.example.data.local.AccentOption
import com.example.data.local.SukoonPreferences
import com.example.data.local.SurfaceMode

enum class SukoonTab {
  HOME,
  DIARY,
  EXERCISE,
  MEDS,
  SETTINGS,
}

@Composable
fun SukoonCard(
  modifier: Modifier = Modifier,
  cornerRadius: Dp = 22.dp,
  contentPadding: PaddingValues = PaddingValues(16.dp),
  content: @Composable ColumnScope.() -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val shape = RoundedCornerShape(cornerRadius)
  val borderWidth = if (tokens.surfaceMode == SurfaceMode.HIGH_CONTRAST) 1.5.dp else 1.dp

  Column(
    modifier =
      modifier
        .fillMaxWidth()
        .clip(shape)
        .background(
          brush = Brush.verticalGradient(listOf(tokens.cardTop, tokens.cardBottom)),
          shape = shape,
        )
        .border(width = borderWidth, color = tokens.cardBorder, shape = shape)
        .drawBehind {
          drawLine(
            color = tokens.cardTopHighlight,
            start = Offset(24f, 1.5f),
            end = Offset(size.width - 24f, 1.5f),
            strokeWidth = 2f,
          )
        }
        .padding(contentPadding),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    content = content,
  )
}

@Composable
fun SukoonWell(
  modifier: Modifier = Modifier,
  cornerRadius: Dp = 16.dp,
  contentPadding: PaddingValues = PaddingValues(12.dp),
  content: @Composable ColumnScope.() -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val shape = RoundedCornerShape(cornerRadius)
  Column(
    modifier =
      modifier
        .clip(shape)
        .background(
          brush = Brush.verticalGradient(listOf(tokens.wellTop, tokens.wellBottom)),
          shape = shape,
        )
        .border(width = 1.dp, color = tokens.wellBorder, shape = shape)
        .padding(contentPadding),
    verticalArrangement = Arrangement.spacedBy(6.dp),
    content = content,
  )
}

@Composable
fun SukoonPrimaryButton(
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  testTagName: String = "",
  enabled: Boolean = true,
  content: @Composable RowScope.() -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val shape = CircleShape
  val bgColors =
    if (enabled) {
      listOf(tokens.accent.highlight.copy(alpha = 0.85f), tokens.accent.base, tokens.accent.deep)
    } else {
      listOf(tokens.wellTop, tokens.wellBottom)
    }
  val tagMod = if (testTagName.isNotEmpty()) modifier.testTag(testTagName) else modifier
  Row(
    modifier =
      tagMod
        .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
        .clip(shape)
        .background(brush = Brush.verticalGradient(bgColors), shape = shape)
        .border(
          width = 1.dp,
          color =
            if (!enabled) tokens.wellBorder
            else if (tokens.surfaceMode == SurfaceMode.HIGH_CONTRAST) tokens.ink
            else tokens.accent.deep,
          shape = shape,
        )
        .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
        .padding(horizontal = 16.dp, vertical = 12.dp),
    horizontalArrangement = Arrangement.Center,
    verticalAlignment = Alignment.CenterVertically,
    content = content,
  )
}

@Composable
fun SukoonRaisedButton(
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  selected: Boolean = false,
  testTagName: String = "",
  content: @Composable RowScope.() -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val shape = CircleShape
  val bgColors =
    if (selected) listOf(tokens.wellTop, tokens.wellBottom)
    else listOf(tokens.raisedTop, tokens.raisedBottom)
  val borderColor =
    if (selected) tokens.accentText.copy(alpha = 0.7f) else tokens.raisedBorder
  val tagMod = if (testTagName.isNotEmpty()) modifier.testTag(testTagName) else modifier

  Row(
    modifier =
      tagMod
        .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
        .clip(shape)
        .background(brush = Brush.verticalGradient(bgColors), shape = shape)
        .border(width = if (selected) 1.5.dp else 1.dp, color = borderColor, shape = shape)
        .clickable(role = Role.Button, onClick = onClick)
        .padding(horizontal = 12.dp, vertical = 10.dp),
    horizontalArrangement = Arrangement.Center,
    verticalAlignment = Alignment.CenterVertically,
    content = content,
  )
}

@Composable
fun SukoonHeader(
  title: String,
  subtitle: String? = null,
  strings: AppStrings,
  prefs: SukoonPreferences,
  onToggleLanguage: () -> Unit,
  onToggleThemeMode: () -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val isLightMode = prefs.surfaceMode == SurfaceMode.TACTILE_LIGHT
  Surface(
    color = tokens.headerBg,
    shadowElevation = 4.dp,
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column {
      Row(
        modifier =
          Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(
          modifier = Modifier.weight(1f).padding(end = 10.dp),
          verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
          Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = tokens.ink,
            softWrap = true,
            maxLines = 3,
          )
          if (!subtitle.isNullOrBlank()) {
            Text(
              text = subtitle,
              style = MaterialTheme.typography.labelSmall,
              color = tokens.inkMuted,
              softWrap = true,
              maxLines = 2,
            )
          }
        }

        Row(
          horizontalArrangement = Arrangement.spacedBy(6.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          SukoonRaisedButton(
            onClick = onToggleThemeMode,
            testTagName = "theme_mode_toggle_button",
            modifier =
              Modifier.semantics {
                contentDescription = if (isLightMode) strings.darkMode else strings.lightMode
              },
          ) {
            Icon(
              imageVector = if (isLightMode) Icons.Outlined.DarkMode else Icons.Outlined.LightMode,
              contentDescription = if (isLightMode) strings.darkMode else strings.lightMode,
              tint = tokens.accentText,
              modifier = Modifier.size(20.dp),
            )
          }
          SukoonRaisedButton(
            onClick = onToggleLanguage,
            testTagName = "language_toggle_button",
          ) {
            Text(
              text = if (prefs.isUrdu) "EN" else "اردو",
              style = MaterialTheme.typography.labelLarge,
              color = tokens.ink,
            )
          }
        }
      }
      Box(
        modifier =
          Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(tokens.cardBorder)
      )
    }
  }
}

@Composable
fun AccentJewelPicker(
  strings: AppStrings,
  selected: AccentOption,
  onSelect: (AccentOption) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  SukoonCard(
    cornerRadius = 20.dp,
    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Text(
        text = strings.calmAccent,
        style = MaterialTheme.typography.labelLarge,
        color = tokens.inkMuted,
      )
      Row(
        modifier =
          Modifier
            .clip(CircleShape)
            .background(Brush.verticalGradient(listOf(tokens.wellTop, tokens.wellBottom)))
            .border(1.dp, tokens.wellBorder, CircleShape)
            .padding(horizontal = 8.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        AccentOption.entries.forEach { option ->
          val palette = SukoonAccents.forOption(option)
          val isSelected = option == selected
          val name = strings.accentNames[option.key] ?: option.key
          Box(
            modifier =
              Modifier
                .testTag("accent_swatch_${option.key.lowercase()}")
                .size(34.dp)
                .clip(CircleShape)
                .background(Brush.linearGradient(listOf(palette.highlight, palette.base)))
                .then(
                  if (isSelected) {
                    Modifier.border(BorderStroke(2.5.dp, tokens.ink), CircleShape)
                  } else {
                    Modifier.border(BorderStroke(1.dp, Color.White.copy(alpha = 0.25f)), CircleShape)
                  }
                )
                .clickable(role = Role.RadioButton) { onSelect(option) }
                .semantics { contentDescription = name },
            contentAlignment = Alignment.Center,
          ) {
            if (isSelected) {
              Icon(
                imageVector = Icons.Filled.Check,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(16.dp),
              )
            }
          }
        }
      }
    }
  }
}

@Composable
fun SukoonBottomNav(
  currentTab: SukoonTab,
  strings: AppStrings,
  isUrdu: Boolean,
  onSelectTab: (SukoonTab) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  Box(
    modifier =
      Modifier
        .fillMaxWidth()
        .background(
          Brush.verticalGradient(
            listOf(Color.Transparent, tokens.canvasBg.copy(alpha = 0.96f), tokens.canvasBg)
          )
        )
        .navigationBarsPadding()
        .padding(horizontal = 10.dp, vertical = 8.dp)
  ) {
    SukoonCard(
      cornerRadius = 22.dp,
      contentPadding = PaddingValues(4.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
      ) {
        val items =
          listOf(
            Triple(SukoonTab.HOME, strings.tabHome, Pair(Icons.Filled.Home, Icons.Outlined.Home)),
            Triple(SukoonTab.DIARY, strings.tabDiary, Pair(Icons.Filled.Book, Icons.Outlined.Book)),
            Triple(
              SukoonTab.EXERCISE,
              strings.tabExercise,
              Pair(Icons.Filled.AccessibilityNew, Icons.Outlined.AccessibilityNew),
            ),
            Triple(
              SukoonTab.MEDS,
              strings.tabMeds,
              Pair(Icons.Filled.Medication, Icons.Outlined.Medication),
            ),
            Triple(
              SukoonTab.SETTINGS,
              strings.tabSettings,
              Pair(Icons.Filled.Settings, Icons.Outlined.Settings),
            ),
          )
        items.forEach { (tab, label, icons) ->
          val selected = tab == currentTab
          val shape = RoundedCornerShape(16.dp)
          Column(
            modifier =
              Modifier
                .weight(1f)
                .testTag("nav_tab_${tab.name.lowercase()}")
                .defaultMinSize(minHeight = 56.dp)
                .clip(shape)
                .then(
                  if (selected) {
                    Modifier
                      .background(
                        Brush.verticalGradient(listOf(tokens.wellTop, tokens.wellBottom)),
                        shape,
                      )
                      .border(1.dp, tokens.wellBorder, shape)
                  } else {
                    Modifier
                  }
                )
                .clickable(role = Role.Tab) { onSelectTab(tab) }
                .padding(vertical = 7.dp, horizontal = 2.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
          ) {
            Icon(
              imageVector = if (selected) icons.first else icons.second,
              contentDescription = label,
              tint = if (selected) tokens.accentText else tokens.inkMuted,
              modifier = Modifier.size(21.dp),
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
              text = label,
              style =
                MaterialTheme.typography.labelSmall.copy(
                  fontSize = if (isUrdu) 11.sp else 10.5.sp,
                  lineHeight = if (isUrdu) 18.sp else 13.sp,
                ),
              color = if (selected) tokens.ink else tokens.inkMuted,
              textAlign = TextAlign.Center,
              softWrap = false,
              maxLines = 1,
              overflow = TextOverflow.Clip,
            )
          }
        }
      }
    }
  }
}
