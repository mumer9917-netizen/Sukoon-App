package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

val NotoSansFamily = FontFamily(Font(R.font.noto_sans, FontWeight.Normal))

// Standard clean Urdu font (Noto Sans Arabic - NOT Jameel Noori Nastaleeq)
val NotoSansArabicFamily = FontFamily(Font(R.font.noto_sans_arabic, FontWeight.Normal))

val SourceCodeProFamily = FontFamily(Font(R.font.source_code_pro, FontWeight.Medium))

fun buildSukoonTypography(isUrdu: Boolean, largeText: Boolean): Typography {
  val scale = if (largeText) 1.18f else 1.0f
  val baseFamily = if (isUrdu) NotoSansArabicFamily else NotoSansFamily

  return Typography(
    displaySmall =
      TextStyle(
        fontFamily = SourceCodeProFamily,
        fontWeight = FontWeight.Bold,
        fontSize = (28f * scale).sp,
        lineHeight = (36f * scale).sp,
        letterSpacing = (-0.25).sp,
        fontFeatureSettings = "tnum",
      ),
    headlineMedium =
      TextStyle(
        fontFamily = baseFamily,
        fontWeight = FontWeight.Bold,
        fontSize = (20f * scale).sp,
        lineHeight = (if (isUrdu) 32f else 28f * scale).sp,
      ),
    titleMedium =
      TextStyle(
        fontFamily = baseFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = (16f * scale).sp,
        lineHeight = (if (isUrdu) 26f else 24f * scale).sp,
      ),
    bodyMedium =
      TextStyle(
        fontFamily = baseFamily,
        fontWeight = FontWeight.Normal,
        fontSize = (14f * scale).sp,
        lineHeight = (if (isUrdu) 24f else 22f * scale).sp,
      ),
    labelLarge =
      TextStyle(
        fontFamily = baseFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = (14f * scale).sp,
        lineHeight = (20f * scale).sp,
      ),
    labelSmall =
      TextStyle(
        fontFamily = baseFamily,
        fontWeight = FontWeight.Medium,
        fontSize = (12f * scale).sp,
        lineHeight = (16f * scale).sp,
      ),
  )
}
