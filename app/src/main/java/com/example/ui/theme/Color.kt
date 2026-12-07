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
        headerBg = Color(0xEB07090C),
        cardTop = Color(0xD9161B22),
        cardBottom = Color(0xCC0D1117),
        cardBorder = Color(0x38FFFFFF),
        cardTopHighlight = Color(0x4DFFFFFF),
        wellTop = Color(0xFF06080B),
        wellBottom = Color(0xFF0C1016),
        wellBorder = Color(0x26FFFFFF),
        raisedTop = Color(0xFF1E2530),
        raisedBottom = Color(0xFF12171E),
        raisedBorder = Color(0x33FFFFFF),
        ink = Color(0xFFF8FAFC),
        inkMuted = Color(0xFF94A3B8),
        accentText = accent.highlight,
        onPrimary = Color(0xFFFFFFFF),
        success = Color(0xFF34D399),
        warning = Color(0xFFFBBF24),
      )

    SurfaceMode.TACTILE_LIGHT ->
      SukoonTokens(
        surfaceMode = surfaceMode,
        accent = accent,
        canvasBg = Color(0xFFE4E9F0),
        headerBg = Color(0xF2EDF1F6),
        cardTop = Color(0xFFF6F8FB),
        cardBottom = Color(0xFFE7ECF3),
        cardBorder = Color(0xFFCFD8E3),
        cardTopHighlight = Color(0xF2FFFFFF),
        wellTop = Color(0xFFD2DBE6),
        wellBottom = Color(0xFFDFE6EF),
        wellBorder = Color(0xFFC2CCD8),
        raisedTop = Color(0xFFFFFFFF),
        raisedBottom = Color(0xFFE5EBF2),
        raisedBorder = Color(0xFFC3CDD9),
        ink = Color(0xFF111827),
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
