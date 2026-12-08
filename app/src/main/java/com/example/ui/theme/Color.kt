package com.example.ui.theme

import androidx.compose.ui.graphics.Color
import com.example.data.local.AccentOption
import com.example.data.local.SurfaceMode

data class AccentPalette(
  val option: AccentOption,
  val base: Color,
  val highlight: Color,
  val deep: Color,
  val glow: Color,
)

object SukoonAccents {
  val Teal =
    AccentPalette(
      option = AccentOption.TEAL,
      base = Color(0xFF0F766E),
      highlight = Color(0xFF2DD4BF),
      deep = Color(0xFF0D5C56),
      glow = Color(0x4414B8A6),
    )
  val Purple =
    AccentPalette(
      option = AccentOption.PURPLE,
      base = Color(0xFF6D28D9),
      highlight = Color(0xFFA78BFA),
      deep = Color(0xFF5B21B6),
      glow = Color(0x448B5CF6),
    )
  val Emerald =
    AccentPalette(
      option = AccentOption.EMERALD,
      base = Color(0xFF047857),
      highlight = Color(0xFF34D399),
      deep = Color(0xFF065F46),
      glow = Color(0x4410B981),
    )
  val Amber =
    AccentPalette(
      option = AccentOption.AMBER,
      base = Color(0xFFB45309),
      highlight = Color(0xFFFBBF24),
      deep = Color(0xFF92400E),
      glow = Color(0x44F59E0B),
    )
  val Cyan =
    AccentPalette(
      option = AccentOption.CYAN,
      base = Color(0xFF0369A1),
      highlight = Color(0xFF38BDF8),
      deep = Color(0xFF075985),
      glow = Color(0x440EA5E9),
    )

  fun forOption(option: AccentOption): AccentPalette =
    when (option) {
      AccentOption.TEAL -> Teal
      AccentOption.PURPLE -> Purple
      AccentOption.EMERALD -> Emerald
      AccentOption.AMBER -> Amber
      AccentOption.CYAN -> Cyan
    }
}

data class SukoonTokens(
  val surfaceMode: SurfaceMode,
  val accent: AccentPalette,
  val canvasBg: Color,
  val headerBg: Color,
  val drawerOpaqueBg: Color,
  val dialogOpaqueBg: Color,
  val cardTop: Color,
  val cardBottom: Color,
  val cardBorder: Color,
  val cardTopHighlight: Color,
  val wellTop: Color,
  val wellBottom: Color,
  val wellBorder: Color,
  val raisedTop: Color,
  val raisedBottom: Color,
  val raisedBorder: Color,
  val ink: Color,
  val inkMuted: Color,
  val accentText: Color,
  val onPrimary: Color,
  val success: Color,
  val warning: Color,
)

fun buildSukoonTokens(surfaceMode: SurfaceMode, accentOption: AccentOption): SukoonTokens {
  val accent = SukoonAccents.forOption(accentOption)
  return when (surfaceMode) {
    SurfaceMode.AMOLED_GLASS ->
      SukoonTokens(
        surfaceMode = surfaceMode,
        accent = accent,
        canvasBg = Color(0xFF000000),
        headerBg = Color(0xF7090C11),
        drawerOpaqueBg = Color(0xFF0B0F15),
        dialogOpaqueBg = Color(0xFF131922),
        cardTop = Color(0xEB151B23),
        cardBottom = Color(0xE00D1117),
        cardBorder = Color(0x3DFFFFFF),
        cardTopHighlight = Color(0x40FFFFFF),
        wellTop = Color(0xFF070A0E),
        wellBottom = Color(0xFF0E131A),
        wellBorder = Color(0x2BFFFFFF),
        raisedTop = Color(0xFF1F2733),
        raisedBottom = Color(0xFF141A22),
        raisedBorder = Color(0x3BFFFFFF),
        ink = Color(0xFFF8FAFC),
        inkMuted = Color(0xFFA8B5C7),
        accentText = accent.highlight,
        onPrimary = Color(0xFFFFFFFF),
        success = Color(0xFF34D399),
        warning = Color(0xFFFBBF24),
      )

    SurfaceMode.TACTILE_LIGHT ->
      SukoonTokens(
        surfaceMode = surfaceMode,
        accent = accent,
        canvasBg = Color(0xFFE7ECF3),
        headerBg = Color(0xFFF5F7FB),
        drawerOpaqueBg = Color(0xFFF8FAFC),
        dialogOpaqueBg = Color(0xFFFFFFFF),
        cardTop = Color(0xFFFFFFFF),
        cardBottom = Color(0xFFF1F5F9),
        cardBorder = Color(0xFFCBD5E1),
        cardTopHighlight = Color(0xFFFFFFFF),
        wellTop = Color(0xFFE2E8F0),
        wellBottom = Color(0xFFEDF2F7),
        wellBorder = Color(0xFFCBD5E1),
        raisedTop = Color(0xFFFFFFFF),
        raisedBottom = Color(0xFFE9EFF6),
        raisedBorder = Color(0xFFCBD5E1),
        ink = Color(0xFF0F172A),
        inkMuted = Color(0xFF475569),
        accentText = accent.base,
        onPrimary = Color(0xFFFFFFFF),
        success = Color(0xFF047857),
        warning = Color(0xFFB45309),
      )

    SurfaceMode.HIGH_CONTRAST ->
      SukoonTokens(
        surfaceMode = surfaceMode,
        accent = accent,
        canvasBg = Color(0xFF000000),
        headerBg = Color(0xFF000000),
        drawerOpaqueBg = Color(0xFF000000),
        dialogOpaqueBg = Color(0xFF0A0A0A),
        cardTop = Color(0xFF0A0A0A),
        cardBottom = Color(0xFF050505),
        cardBorder = Color(0xFFFFFFFF),
        cardTopHighlight = Color(0xFFFFFFFF),
        wellTop = Color(0xFF000000),
        wellBottom = Color(0xFF0D0D0D),
        wellBorder = Color(0xFFD1D5DB),
        raisedTop = Color(0xFF141414),
        raisedBottom = Color(0xFF0A0A0A),
        raisedBorder = Color(0xFFFFFFFF),
        ink = Color(0xFFFFFFFF),
        inkMuted = Color(0xFFE2E8F0),
        accentText = accent.highlight,
        onPrimary = Color(0xFFFFFFFF),
        success = Color(0xFF6EE7B7),
        warning = Color(0xFFFDE047),
      )
  }
}
