package com.example.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Mood
import androidx.compose.material.icons.filled.Policy
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.AccessibilityNew
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material.icons.outlined.Checklist
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Mood
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.content.AppStrings
import com.example.data.local.AccentOption
import com.example.data.local.SukoonPreferences
import com.example.data.local.SurfaceMode

enum class SukoonDestination {
  HOME,
  DIARY,
  EXERCISE,
  MOOD_HISTORY,
  TRACK,
  MEDS,
  SETTINGS,
  MEDITATION,
  MOTIVATION_COURSE,
  NOURISHMENT,
  ISLAMIC_SERIES,
  ABOUT_APP,
  PRIVACY_SECURITY,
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
  val shadowElev = if (tokens.surfaceMode == SurfaceMode.TACTILE_LIGHT) 4.dp else 0.dp

  Column(
    modifier =
      modifier
        .fillMaxWidth()
        .shadow(elevation = shadowElev, shape = shape, clip = false)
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
  val shape = RoundedCornerShape(16.dp)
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
        .padding(horizontal = 14.dp, vertical = 12.dp),
    horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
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
  val shape = RoundedCornerShape(16.dp)
  val bgColors =
    if (selected) listOf(tokens.wellTop, tokens.wellBottom)
    else listOf(tokens.raisedTop, tokens.raisedBottom)
  val borderColor =
    if (selected) tokens.accentText.copy(alpha = 0.8f) else tokens.raisedBorder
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
    horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
    verticalAlignment = Alignment.CenterVertically,
    content = content,
  )
}

@Composable
fun SukoonHeader(
  title: String,
  subtitle: String? = null,
  strings: AppStrings,
  showBackButton: Boolean,
  isSearchOpen: Boolean,
  searchQuery: String,
  onOpenDrawer: () -> Unit,
  onNavigateBack: () -> Unit,
  onToggleSearch: () -> Unit,
  onSearchQueryChange: (String) -> Unit,
  onSelectSearchDestination: (SukoonDestination) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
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
            .padding(horizontal = 10.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        IconButton(
          onClick = if (showBackButton) onNavigateBack else onOpenDrawer,
          modifier =
            Modifier
              .defaultMinSize(48.dp, 48.dp)
              .testTag(if (showBackButton) "header_back_button" else "header_drawer_button"),
        ) {
          Icon(
            imageVector =
              if (showBackButton) Icons.AutoMirrored.Filled.ArrowBack else Icons.Filled.Menu,
            contentDescription = if (showBackButton) strings.backLabel else strings.menuLabel,
            tint = tokens.accentText,
          )
        }

        Column(
          modifier = Modifier.weight(1f).padding(horizontal = 6.dp),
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

        IconButton(
          onClick = onToggleSearch,
          modifier = Modifier.defaultMinSize(48.dp, 48.dp).testTag("header_search_button"),
        ) {
          Icon(
            imageVector = if (isSearchOpen) Icons.Filled.Close else Icons.Filled.Search,
            contentDescription = strings.searchLabel,
            tint = tokens.accentText,
          )
        }
      }

      if (isSearchOpen) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            placeholder = { Text(strings.searchHint) },
            singleLine = true,
            leadingIcon = {
              Icon(imageVector = Icons.Filled.Search, contentDescription = null)
            },
            modifier = Modifier.fillMaxWidth().testTag("global_search_input"),
          )

          val targets =
            listOf(
              Triple(SukoonDestination.HOME, strings.pageHome, "home"),
              Triple(SukoonDestination.DIARY, strings.pageDiary, "diary journal calendar notes"),
              Triple(SukoonDestination.EXERCISE, strings.pageExercise, "exercise stretch wheelchair"),
              Triple(SukoonDestination.MOOD_HISTORY, strings.pageMoodHistory, "mood graph weekly history"),
              Triple(SukoonDestination.TRACK, strings.pageTrack, "track routine water sleep meals"),
              Triple(SukoonDestination.ISLAMIC_SERIES, strings.browseIslamicSeries, "quran hadith islamic history"),
              Triple(SukoonDestination.NOURISHMENT, strings.pageNourishment, "nutrition bmi food water protein vitamins"),
              Triple(SukoonDestination.MEDITATION, strings.pageMeditation, "meditation calm breathing grounding"),
              Triple(SukoonDestination.MOTIVATION_COURSE, strings.pageMotivationCourse, "motivation course lessons"),
              Triple(SukoonDestination.MEDS, strings.pageMeds, "medications medicine reminders"),
              Triple(SukoonDestination.SETTINGS, strings.pageSettings, "settings theme font language notifications"),
              Triple(SukoonDestination.ABOUT_APP, strings.pageAboutApp, "about features version creator"),
              Triple(SukoonDestination.PRIVACY_SECURITY, strings.pagePrivacySecurity, "privacy offline security backup"),
            ).filter { (_, label, keywords) ->
              searchQuery.isBlank() ||
                label.contains(searchQuery, ignoreCase = true) ||
                keywords.contains(searchQuery, ignoreCase = true)
            }

          if (targets.isEmpty()) {
            Text(
              text = strings.noSearchResults,
              style = MaterialTheme.typography.bodyMedium,
              color = tokens.inkMuted,
            )
          } else {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
              targets.take(5).forEach { (dest, label, _) ->
                SukoonRaisedButton(
                  onClick = { onSelectSearchDestination(dest) },
                  modifier = Modifier.fillMaxWidth(),
                ) {
                  Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge,
                    color = tokens.ink,
                    textAlign = TextAlign.Center,
                  )
                }
              }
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
fun SukoonDrawerSheet(
  currentDestination: SukoonDestination,
  strings: AppStrings,
  prefs: SukoonPreferences,
  onSelectDestination: (SukoonDestination) -> Unit,
) {
  val tokens = LocalSukoonTokens.current

  val primarySection =
    listOf(
      Triple(SukoonDestination.HOME, strings.pageHome, Icons.Filled.Home),
      Triple(SukoonDestination.DIARY, strings.pageDiary, Icons.Filled.Book),
      Triple(SukoonDestination.EXERCISE, strings.pageExercise, Icons.Filled.AccessibilityNew),
      Triple(SukoonDestination.MOOD_HISTORY, strings.pageMoodHistory, Icons.Filled.Mood),
      Triple(SukoonDestination.TRACK, strings.pageTrack, Icons.Filled.Checklist),
    )

  val wellnessSection =
    listOf(
      Triple(SukoonDestination.ISLAMIC_SERIES, strings.browseIslamicSeries, Icons.AutoMirrored.Filled.MenuBook),
      Triple(SukoonDestination.NOURISHMENT, strings.pageNourishment, Icons.Filled.Restaurant),
      Triple(SukoonDestination.MEDITATION, strings.pageMeditation, Icons.Filled.SelfImprovement),
      Triple(SukoonDestination.MOTIVATION_COURSE, strings.pageMotivationCourse, Icons.Filled.School),
    )

  val toolsSection =
    listOf(
      Triple(SukoonDestination.MEDS, strings.pageMeds, Icons.Filled.Medication),
      Triple(SukoonDestination.SETTINGS, strings.pageSettings, Icons.Filled.Settings),
      Triple(SukoonDestination.ABOUT_APP, strings.pageAboutApp, Icons.Filled.Info),
      Triple(SukoonDestination.PRIVACY_SECURITY, strings.pagePrivacySecurity, Icons.Filled.Policy),
    )

  ModalDrawerSheet(
    drawerContainerColor = tokens.drawerOpaqueBg,
    drawerContentColor = tokens.ink,
    drawerTonalElevation = 0.dp,
  ) {
    Column(
      modifier =
        Modifier
          .fillMaxWidth()
          .background(tokens.drawerOpaqueBg)
          .verticalScroll(rememberScrollState())
          .statusBarsPadding()
          .navigationBarsPadding()
          .padding(horizontal = 16.dp, vertical = 14.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.padding(bottom = 6.dp),
      ) {
        Image(
          painter = painterResource(id = R.drawable.img_sukoon_logo_1796648302744),
          contentDescription = strings.appTitle,
          contentScale = ContentScale.Crop,
          modifier =
            Modifier
              .size(48.dp)
              .clip(RoundedCornerShape(12.dp))
              .border(1.dp, tokens.cardBorder, RoundedCornerShape(12.dp)),
        )
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = strings.appTitle,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
          )
          Text(
            text = prefs.userName.ifBlank { strings.companionTagline },
            style = MaterialTheme.typography.labelSmall,
            color = tokens.accentText,
          )
        }
      }

      HorizontalDivider(color = tokens.cardBorder)

      toolsSection.take(2).forEach { (dest, label, icon) ->
        DrawerNavRow(
          label = label,
          icon = icon,
          selected = dest == currentDestination,
          testTag = "drawer_item_${dest.name.lowercase()}",
          onClick = { onSelectDestination(dest) },
        )
      }

      HorizontalDivider(color = tokens.cardBorder, modifier = Modifier.padding(vertical = 2.dp))

      wellnessSection.forEach { (dest, label, icon) ->
        DrawerNavRow(
          label = label,
          icon = icon,
          selected = dest == currentDestination,
          testTag = "drawer_item_${dest.name.lowercase()}",
          onClick = { onSelectDestination(dest) },
        )
      }

      HorizontalDivider(color = tokens.cardBorder, modifier = Modifier.padding(vertical = 2.dp))

      primarySection.forEach { (dest, label, icon) ->
        DrawerNavRow(
          label = label,
          icon = icon,
          selected = dest == currentDestination,
          testTag = "drawer_item_${dest.name.lowercase()}",
          onClick = { onSelectDestination(dest) },
        )
      }

      HorizontalDivider(color = tokens.cardBorder, modifier = Modifier.padding(vertical = 2.dp))

      toolsSection.drop(2).forEach { (dest, label, icon) ->
        DrawerNavRow(
          label = label,
          icon = icon,
          selected = dest == currentDestination,
          testTag = "drawer_item_${dest.name.lowercase()}",
          onClick = { onSelectDestination(dest) },
        )
      }

      HorizontalDivider(color = tokens.cardBorder, modifier = Modifier.padding(top = 6.dp))
      Text(
        text = "${strings.creatorName} • ${strings.creatorContactNumber}",
        style = MaterialTheme.typography.labelSmall,
        color = tokens.inkMuted,
        modifier = Modifier.padding(top = 4.dp),
      )
    }
  }
}

@Composable
private fun DrawerNavRow(
  label: String,
  icon: ImageVector,
  selected: Boolean,
  testTag: String,
  onClick: () -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val shape = RoundedCornerShape(14.dp)
  Row(
    modifier =
      Modifier
        .fillMaxWidth()
        .testTag(testTag)
        .defaultMinSize(minHeight = 48.dp)
        .clip(shape)
        .then(
          if (selected) {
            Modifier
              .background(Brush.verticalGradient(listOf(tokens.wellTop, tokens.wellBottom)), shape)
              .border(1.dp, tokens.accentText.copy(alpha = 0.7f), shape)
          } else {
            Modifier
          }
        )
        .clickable(role = Role.Button, onClick = onClick)
        .padding(horizontal = 12.dp, vertical = 10.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    Icon(
      imageVector = icon,
      contentDescription = null,
      tint = if (selected) tokens.accentText else tokens.inkMuted,
      modifier = Modifier.size(20.dp),
    )
    Text(
      text = label,
      style = MaterialTheme.typography.labelLarge,
      color = if (selected) tokens.ink else tokens.inkMuted,
      modifier = Modifier.weight(1f),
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
        modifier = Modifier.weight(1f, fill = false),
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
  currentDestination: SukoonDestination,
  strings: AppStrings,
  isUrdu: Boolean,
  onSelectDestination: (SukoonDestination) -> Unit,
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
        // Strictly 5 primary destinations: Home, Diary, Exercise, Mood, Track
        val items =
          listOf(
            Triple(SukoonDestination.HOME, strings.tabHome, Pair(Icons.Filled.Home, Icons.Outlined.Home)),
            Triple(SukoonDestination.DIARY, strings.tabDiary, Pair(Icons.Filled.Book, Icons.Outlined.Book)),
            Triple(
              SukoonDestination.EXERCISE,
              strings.tabExercise,
              Pair(Icons.Filled.AccessibilityNew, Icons.Outlined.AccessibilityNew),
            ),
            Triple(
              SukoonDestination.MOOD_HISTORY,
              strings.tabMood,
              Pair(Icons.Filled.Mood, Icons.Outlined.Mood),
            ),
            Triple(
              SukoonDestination.TRACK,
              strings.tabTrack,
              Pair(Icons.Filled.Checklist, Icons.Outlined.Checklist),
            ),
          )
        items.forEach { (dest, label, icons) ->
          val selected = dest == currentDestination
          val shape = RoundedCornerShape(16.dp)
          Column(
            modifier =
              Modifier
                .weight(1f)
                .testTag("nav_tab_${dest.name.lowercase()}")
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
                .clickable(role = Role.Tab) { onSelectDestination(dest) }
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
              overflow = TextOverflow.Visible,
            )
          }
        }
      }
    }
  }
}
