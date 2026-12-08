package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.EnglishFontOption
import com.example.data.local.FontSizeOption

val NotoSansFamily = FontFamily(Font(R.font.noto_sans, FontWeight.Normal))
val PlusJakartaSansFamily = FontFamily(Font(R.font.plus_jakarta_sans, FontWeight.Normal))
val MerriweatherFamily = FontFamily(Font(R.font.merriweather, FontWeight.Normal))

// Authentic Noto Nastaliq Urdu font for Urdu script with generous vertical lineHeight
val NotoNastaliqUrduFamily = FontFamily(Font(R.font.noto_nastaliq_urdu, FontWeight.Normal))

// Clean Noto Sans Arabic font for Quranic verses and Hadiths in Arabic script
val NotoSansArabicFamily = FontFamily(Font(R.font.noto_sans_arabic, FontWeight.Normal))

val SourceCodeProFamily = FontFamily(Font(R.font.source_code_pro, FontWeight.Medium))

fun englishFontFamilyFor(option: EnglishFontOption): FontFamily =
  when (option) {
    EnglishFontOption.NOTO_SANS -> NotoSansFamily
    EnglishFontOption.PLUS_JAKARTA_SANS -> PlusJakartaSansFamily
    EnglishFontOption.MERRIWEATHER -> MerriweatherFamily
  }

fun buildSukoonTypography(
  isUrdu: Boolean,
  fontSizeOption: FontSizeOption,
  englishFontOption: EnglishFontOption,
): Typography {
  val scale = fontSizeOption.scale
  val englishFamily = englishFontFamilyFor(englishFontOption)
  val baseFamily = if (isUrdu) NotoNastaliqUrduFamily else englishFamily
  // Slightly tighter editorial adjustment for Merriweather headings/body so proportions stay balanced
  val fontScaleAdjust =
    if (!isUrdu && englishFontOption == EnglishFontOption.MERRIWEATHER) 0.96f else 1.0f
  val effectiveScale = scale * fontScaleAdjust
  val lineMultiplier = if (isUrdu) 1.95f else 1.44f

  return Typography(
    displaySmall =
      TextStyle(
        fontFamily = SourceCodeProFamily,
        fontWeight = FontWeight.Bold,
        fontSize = (25f * scale).sp,
        lineHeight = (33f * scale).sp,
        letterSpacing = (-0.25).sp,
        fontFeatureSettings = "tnum",
      ),
    headlineMedium =
      TextStyle(
        fontFamily = baseFamily,
        fontWeight = FontWeight.Bold,
        fontSize = (19f * effectiveScale).sp,
        lineHeight = (19f * effectiveScale * lineMultiplier).sp,
      ),
    titleMedium =
      TextStyle(
        fontFamily = baseFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = (16f * effectiveScale).sp,
        lineHeight = (16f * effectiveScale * lineMultiplier).sp,
      ),
    bodyMedium =
      TextStyle(
        fontFamily = baseFamily,
        fontWeight = FontWeight.Normal,
        fontSize = (14f * effectiveScale).sp,
        lineHeight = (14f * effectiveScale * lineMultiplier).sp,
      ),
    labelLarge =
      TextStyle(
        fontFamily = baseFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = (13.5f * effectiveScale).sp,
        lineHeight = (13.5f * effectiveScale * (if (isUrdu) 1.82f else 1.38f)).sp,
      ),
    labelSmall =
      TextStyle(
        fontFamily = baseFamily,
        fontWeight = FontWeight.Medium,
        fontSize = (11.5f * effectiveScale).sp,
        lineHeight = (11.5f * effectiveScale * (if (isUrdu) 1.72f else 1.35f)).sp,
      ),
  )
}
