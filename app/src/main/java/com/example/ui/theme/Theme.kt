package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.example.data.local.AccentOption
import com.example.data.local.EnglishFontOption
import com.example.data.local.FontSizeOption
import com.example.data.local.SurfaceMode

val LocalSukoonTokens =
  staticCompositionLocalOf {
    buildSukoonTokens(SurfaceMode.AMOLED_GLASS, AccentOption.TEAL)
  }

@Composable
fun SukoonTheme(
  surfaceMode: SurfaceMode,
  accentOption: AccentOption,
  isUrdu: Boolean,
  fontSizeOption: FontSizeOption,
  englishFontOption: EnglishFontOption,
  content: @Composable () -> Unit,
) {
  val tokens = buildSukoonTokens(surfaceMode, accentOption)
  val typography =
    buildSukoonTypography(
      isUrdu = isUrdu,
      fontSizeOption = fontSizeOption,
      englishFontOption = englishFontOption,
    )
  val layoutDirection = if (isUrdu) LayoutDirection.Rtl else LayoutDirection.Ltr

  val colorScheme =
    if (surfaceMode == SurfaceMode.TACTILE_LIGHT) {
      lightColorScheme(
        primary = tokens.accent.base,
        onPrimary = tokens.onPrimary,
        background = tokens.canvasBg,
        onBackground = tokens.ink,
        surface = tokens.dialogOpaqueBg,
        onSurface = tokens.ink,
        surfaceVariant = tokens.wellTop,
        onSurfaceVariant = tokens.inkMuted,
        surfaceContainerHigh = tokens.dialogOpaqueBg,
        surfaceContainer = tokens.drawerOpaqueBg,
        outline = tokens.cardBorder,
      )
    } else {
      darkColorScheme(
        primary = tokens.accent.base,
        onPrimary = tokens.onPrimary,
        background = tokens.canvasBg,
        onBackground = tokens.ink,
        surface = tokens.dialogOpaqueBg,
        onSurface = tokens.ink,
        surfaceVariant = tokens.wellTop,
        onSurfaceVariant = tokens.inkMuted,
        surfaceContainerHigh = tokens.dialogOpaqueBg,
        surfaceContainer = tokens.drawerOpaqueBg,
        outline = tokens.cardBorder,
      )
    }

  CompositionLocalProvider(
    LocalSukoonTokens provides tokens,
    LocalLayoutDirection provides layoutDirection,
  ) {
    MaterialTheme(colorScheme = colorScheme, typography = typography, content = content)
  }
}
