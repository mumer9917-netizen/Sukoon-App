package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

val NotoSansFamily = FontFamily(Font(R.font.noto_sans, FontWeight.Normal))

// Authentic Noto Nastaliq Urdu font for Urdu script with generous vertical lineHeight
val NotoNastaliqUrduFamily = FontFamily(Font(R.font.noto_nastaliq_urdu, FontWeight.Normal))

// Clean Noto Sans Arabic font for Quranic verses and Hadiths in Arabic script
val NotoSansArabicFamily = FontFamily(Font(R.font.noto_sans_arabic, FontWeight.Normal))

val SourceCodeProFamily = FontFamily(Font(R.font.source_code_pro, FontWeight.Medium))

fun buildSukoonTypography(isUrdu: Boolean, largeText: Boolean): Typography {
  val scale = if (largeText) 1.15f else 1.0f
  val baseFamily = if (isUrdu) NotoNastaliqUrduFamily else NotoSansFamily
  val lineMultiplier = if (isUrdu) 1.95f else 1.42f

  return Typography(
    displaySmall =
      TextStyle(
        fontFamily = SourceCodeProFamily,
        fontWeight = FontWeight.Bold,
        fontSize = (26f * scale).sp,
        lineHeight = (34f * scale).sp,
        letterSpacing = (-0.25).sp,
        fontFeatureSettings = "tnum",
      ),
    headlineMedium =
      TextStyle(
        fontFamily = baseFamily,
        fontWeight = FontWeight.Bold,
        fontSize = (19f * scale).sp,
        lineHeight = (19f * scale * lineMultiplier).sp,
      ),
    titleMedium =
      TextStyle(
        fontFamily = baseFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = (16f * scale).sp,
        lineHeight = (16f * scale * lineMultiplier).sp,
      ),
    bodyMedium =
      TextStyle(
        fontFamily = baseFamily,
        fontWeight = FontWeight.Normal,
        fontSize = (14f * scale).sp,
        lineHeight = (14f * scale * lineMultiplier).sp,
      ),
    labelLarge =
      TextStyle(
        fontFamily = baseFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = (13.5f * scale).sp,
        lineHeight = (13.5f * scale * (if (isUrdu) 1.8f else 1.38f)).sp,
      ),
    labelSmall =
      TextStyle(
        fontFamily = baseFamily,
        fontWeight = FontWeight.Medium,
        fontSize = (11.5f * scale).sp,
        lineHeight = (11.5f * scale * (if (isUrdu) 1.7f else 1.35f)).sp,
      ),
  )
}
