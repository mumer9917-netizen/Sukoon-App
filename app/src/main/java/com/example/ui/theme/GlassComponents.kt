package com.example.ui.theme

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material.icons.outlined.Contrast
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.FormatSize
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Vibration
import androidx.compose.material.icons.outlined.ViewAgenda
import androidx.compose.material.icons.outlined.VolumeUp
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.content.AppStrings
import com.example.data.local.AccentOption
import com.example.data.local.SukoonPreferences
import com.example.data.local.SurfaceMode

enum class SukoonTab {
  DASHBOARD,
  MOTIVATION,
  HEALTH,
  JOURNAL,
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
          // Subtle top liquid-glass rim highlight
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
          color = if (tokens.surfaceMode == SurfaceMode.HIGH_CONTRAST) tokens.ink else tokens.accent.deep,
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
        .padding(horizontal = 14.dp, vertical = 10.dp),
    horizontalArrangement = Arrangement.Center,
    verticalAlignment = Alignment.CenterVertically,
    content = content,
  )
}

@Composable
fun SukoonHeader(
  title: String,
  strings: AppStrings,
  prefs: SukoonPreferences,
  isSettingsScreen: Boolean,
  onNavigateBack: () -> Unit,
  onToggleLanguage: () -> Unit,
  onToggleThemeMode: () -> Unit,
  onOpenSettings: () -> Unit,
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
        Row(
          modifier = Modifier.weight(1f).padding(end = 8.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          if (isSettingsScreen) {
            SukoonRaisedButton(
              onClick = onNavigateBack,
              testTagName = "settings_back_button",
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = strings.backLabel,
                tint = tokens.accentText,
                modifier = Modifier.size(20.dp),
              )
            }
          }

          Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.OfflinePin,
                contentDescription = null,
                tint = tokens.accentText,
                modifier = Modifier.size(16.dp),
              )
              Text(
                text = strings.offlineBadge,
                style = MaterialTheme.typography.labelSmall,
                color = tokens.inkMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
            Text(
              text = title,
              style = MaterialTheme.typography.headlineMedium,
              color = tokens.ink,
              maxLines = 2,
              overflow = TextOverflow.Ellipsis,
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
          if (!isSettingsScreen) {
            SukoonRaisedButton(
              onClick = onOpenSettings,
              testTagName = "open_settings_button",
              modifier =
                Modifier.semantics {
                  contentDescription = strings.pageSettings
                },
            ) {
              Icon(
                imageVector = Icons.Outlined.Settings,
                contentDescription = strings.pageSettings,
                tint = tokens.accentText,
                modifier = Modifier.size(20.dp),
              )
            }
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
fun AccessibilityDrawer(
  visible: Boolean,
  strings: AppStrings,
  prefs: SukoonPreferences,
  onToggleLargeText: () -> Unit,
  onSelectSurfaceMode: (SurfaceMode) -> Unit,
  onToggleAudio: () -> Unit,
  onToggleHaptics: () -> Unit,
  onToggleSimplified: () -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  AnimatedVisibility(
    visible = visible,
    enter = expandVertically() + fadeIn(),
    exit = shrinkVertically() + fadeOut(),
  ) {
    SukoonCard(
      modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
      contentPadding = PaddingValues(16.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = strings.a11yTitle,
          style = MaterialTheme.typography.titleMedium,
          color = tokens.ink,
        )
        Text(
          text = strings.a11ySubtitle,
          style = MaterialTheme.typography.labelSmall,
          color = tokens.inkMuted,
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        A11yToggleTile(
          label = strings.largeText,
          icon = Icons.Outlined.FormatSize,
          active = prefs.largeText,
          onClick = onToggleLargeText,
          testTag = "a11y_large_text",
          modifier = Modifier.weight(1f),
        )
        A11yToggleTile(
          label = strings.highContrast,
          icon = Icons.Outlined.Contrast,
          active = prefs.surfaceMode == SurfaceMode.HIGH_CONTRAST,
          onClick = {
            onSelectSurfaceMode(
              if (prefs.surfaceMode == SurfaceMode.HIGH_CONTRAST) SurfaceMode.AMOLED_GLASS
              else SurfaceMode.HIGH_CONTRAST
            )
          },
          testTag = "a11y_high_contrast",
          modifier = Modifier.weight(1f),
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        A11yToggleTile(
          label = strings.audioCues,
          icon = Icons.Outlined.VolumeUp,
          active = prefs.audioFeedback,
          onClick = onToggleAudio,
          testTag = "a11y_audio_cues",
          modifier = Modifier.weight(1f),
        )
        A11yToggleTile(
          label = strings.hapticCues,
          icon = Icons.Outlined.Vibration,
          active = prefs.hapticFeedback,
          onClick = onToggleHaptics,
          testTag = "a11y_haptic_cues",
          modifier = Modifier.weight(1f),
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        A11yToggleTile(
          label =
            if (prefs.surfaceMode == SurfaceMode.TACTILE_LIGHT) strings.amoledGlass
            else strings.tactileLight,
          icon = Icons.Outlined.Contrast,
          active = prefs.surfaceMode == SurfaceMode.TACTILE_LIGHT,
          onClick = {
            onSelectSurfaceMode(
              if (prefs.surfaceMode == SurfaceMode.TACTILE_LIGHT) SurfaceMode.AMOLED_GLASS
              else SurfaceMode.TACTILE_LIGHT
            )
          },
          testTag = "a11y_surface_mode",
          modifier = Modifier.weight(1f),
        )
        A11yToggleTile(
          label = strings.simplifiedView,
          icon = Icons.Outlined.ViewAgenda,
          active = prefs.simplifiedLayout,
          onClick = onToggleSimplified,
          testTag = "a11y_simplified_layout",
          modifier = Modifier.weight(1f),
        )
      }
    }
  }
}

@Composable
private fun A11yToggleTile(
  label: String,
  icon: ImageVector,
  active: Boolean,
  onClick: () -> Unit,
  testTag: String,
  modifier: Modifier = Modifier,
) {
  val tokens = LocalSukoonTokens.current
  val shape = RoundedCornerShape(14.dp)
  val bg =
    if (active) listOf(tokens.wellTop, tokens.wellBottom)
    else listOf(tokens.raisedTop, tokens.raisedBottom)
  val border = if (active) tokens.accentText else tokens.raisedBorder

  Row(
    modifier =
      modifier
        .testTag(testTag)
        .defaultMinSize(minHeight = 48.dp)
        .clip(shape)
        .background(Brush.verticalGradient(bg), shape)
        .border(if (active) 1.5.dp else 1.dp, border, shape)
        .clickable(role = Role.Switch, onClick = onClick)
        .padding(horizontal = 12.dp, vertical = 10.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      color = if (active) tokens.ink else tokens.inkMuted,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier.weight(1f).padding(end = 6.dp),
    )
    Icon(
      imageVector = if (active) Icons.Filled.Check else icon,
      contentDescription = null,
      tint = if (active) tokens.accentText else tokens.inkMuted,
      modifier = Modifier.size(18.dp),
    )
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
        .padding(horizontal = 16.dp, vertical = 10.dp)
  ) {
    SukoonCard(
      cornerRadius = 22.dp,
      contentPadding = PaddingValues(6.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
      ) {
        val items =
          listOf(
            Triple(SukoonTab.DASHBOARD, strings.tabDashboard, Pair(Icons.Filled.Home, Icons.Outlined.Home)),
            Triple(SukoonTab.MOTIVATION, strings.tabMotivation, Pair(Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome)),
            Triple(SukoonTab.HEALTH, strings.tabHealth, Pair(Icons.Filled.Favorite, Icons.Outlined.FavoriteBorder)),
            Triple(SukoonTab.JOURNAL, strings.tabJournal, Pair(Icons.Filled.Book, Icons.Outlined.Book)),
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
                      .background(Brush.verticalGradient(listOf(tokens.wellTop, tokens.wellBottom)), shape)
                      .border(1.dp, tokens.wellBorder, shape)
                  } else {
                    Modifier
                  }
                )
                .clickable(role = Role.Tab) { onSelectTab(tab) }
                .padding(vertical = 8.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
          ) {
            Icon(
              imageVector = if (selected) icons.first else icons.second,
              contentDescription = label,
              tint = if (selected) tokens.accentText else tokens.inkMuted,
              modifier = Modifier.size(22.dp),
            )
            Spacer(modifier = Modifier.height(2.dp))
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
    }
  }
}
