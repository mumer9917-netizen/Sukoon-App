package com.example

import com.example.data.content.BilingualStrings
import com.example.data.content.IslamicContentCatalog
import com.example.data.content.MotivationCourseCatalog
import com.example.data.content.NutritionAndBmiCatalog
import com.example.data.content.OfflineMotivationCatalog
import com.example.data.content.PrivacyPolicyContent
import com.example.data.content.QuotePeriod
import com.example.data.content.TailoredExerciseCatalog
import com.example.data.local.AccessibilityCategory
import com.example.data.local.EnglishFontOption
import com.example.data.local.FontSizeOption
import com.example.util.PinSecurityHelper
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SukoonOfflineTest {

  @Test
  fun pinSecurity_hashesAndVerifiesCorrectly() {
    val hash = PinSecurityHelper.hashPin("2468")
    assertTrue(PinSecurityHelper.verifyPin("2468", hash))
    assertFalse(PinSecurityHelper.verifyPin("0000", hash))
  }

  @Test
  fun offlineCatalog_containsBothMorningAndEveningBilingualQuotes() {
    val morning = OfflineMotivationCatalog.quotes.filter { it.period == QuotePeriod.MORNING }
    val evening = OfflineMotivationCatalog.quotes.filter { it.period == QuotePeriod.EVENING }
    assertTrue(morning.isNotEmpty())
    assertTrue(evening.isNotEmpty())
    OfflineMotivationCatalog.quotes.forEach { q ->
      assertTrue(q.textEn.isNotBlank())
      assertTrue(q.textUr.isNotBlank())
    }
    assertTrue(OfflineMotivationCatalog.groundingPrompts.size >= 3)
  }

  @Test
  fun islamicContentCatalog_provides31DaysWithVerifiedReferencesAndAuthenticityNotes() {
    assertTrue(IslamicContentCatalog.entries.size >= 31)
    IslamicContentCatalog.entries.forEach { entry ->
      assertTrue(entry.arabicText.isNotBlank())
      assertTrue(entry.titleEn.isNotBlank())
      assertTrue(entry.titleUr.isNotBlank())
      assertTrue(entry.bodyEn.isNotBlank())
      assertTrue(entry.bodyUr.isNotBlank())
      assertTrue(entry.reflectionEn.isNotBlank())
      assertTrue(entry.reflectionUr.isNotBlank())
      assertTrue(entry.sourceEn.isNotBlank())
      assertTrue(entry.sourceUr.isNotBlank())
      assertTrue(entry.narratorOrDateEn.isNotBlank())
      assertTrue(entry.narratorOrDateUr.isNotBlank())
      assertTrue(entry.authenticityOrNoteEn.isNotBlank())
      assertTrue(entry.authenticityOrNoteUr.isNotBlank())
    }
  }

  @Test
  fun motivationCourse_providesSixBilingualLessons() {
    assertTrue(MotivationCourseCatalog.lessons.size >= 6)
    MotivationCourseCatalog.lessons.forEach { lesson ->
      assertTrue(lesson.titleEn.isNotBlank())
      assertTrue(lesson.titleUr.isNotBlank())
      assertTrue(lesson.summaryEn.isNotBlank())
      assertTrue(lesson.summaryUr.isNotBlank())
      assertTrue(lesson.actionStepEn.isNotBlank())
      assertTrue(lesson.actionStepUr.isNotBlank())
    }
  }

  @Test
  fun nutritionAndBmiCatalog_isSeparatedAndCoversTipsNutrientsAndBmi() {
    val bmi = NutritionAndBmiCatalog.calculateBmi(70f, 175f)
    assertNotNull(bmi)
    assertEquals(22.86f, bmi!!, 0.1f)
    assertTrue(NutritionAndBmiCatalog.healthyEatingTips.size >= 4)
    assertTrue(NutritionAndBmiCatalog.nutrientGroups.size >= 5)
    assertTrue(NutritionAndBmiCatalog.internationalBmiChart.size >= 6)
  }

  @Test
  fun fontSizeAndEnglishFontOptions_provideThreeDistinctChoicesEach() {
    assertEquals(3, FontSizeOption.entries.size)
    assertTrue(FontSizeOption.SMALL.scale < FontSizeOption.MEDIUM.scale)
    assertTrue(FontSizeOption.MEDIUM.scale < FontSizeOption.LARGE.scale)
    assertEquals(3, EnglishFontOption.entries.size)
  }

  @Test
  fun tailoredExerciseCatalog_coversAllFourAccessibilityCategories() {
    AccessibilityCategory.entries.forEach { category ->
      val exercises = TailoredExerciseCatalog.exercisesFor(category)
      assertTrue("Missing exercises for $category", exercises.size >= 3)
      exercises.forEach { ex ->
        assertTrue(ex.titleEn.isNotBlank())
        assertTrue(ex.titleUr.isNotBlank())
        assertTrue(ex.stepsEn.isNotEmpty())
        assertTrue(ex.stepsUr.isNotEmpty())
      }
    }
  }

  @Test
  fun privacyPolicyContent_containsRequiredSectionsAndConsentText() {
    assertEquals(4, PrivacyPolicyContent.sections.size)
    PrivacyPolicyContent.sections.forEach { sec ->
      assertTrue(sec.titleEn.isNotBlank())
      assertTrue(sec.titleUr.isNotBlank())
      assertTrue(sec.bodyEn.isNotBlank())
      assertTrue(sec.bodyUr.isNotBlank())
    }
    assertTrue(PrivacyPolicyContent.CONSENT_CHECKBOX_EN.isNotBlank())
    assertTrue(PrivacyPolicyContent.CONSENT_CHECKBOX_UR.isNotBlank())
  }

  @Test
  fun bilingualStrings_provideFiveBottomTabsSingleLanguageAndAttribution() {
    assertEquals("Home", BilingualStrings.English.tabHome)
    assertEquals("Diary", BilingualStrings.English.tabDiary)
    assertEquals("Exercise", BilingualStrings.English.tabExercise)
    assertEquals("Mood", BilingualStrings.English.tabMood)
    assertEquals("Track", BilingualStrings.English.tabTrack)
    assertEquals("Personal Diary", BilingualStrings.English.personalDiary)
    assertEquals("Muhammad Aliyaan Umar", BilingualStrings.English.creatorName)
    assertEquals("03402713000", BilingualStrings.English.creatorContactNumber)

    assertTrue(BilingualStrings.Urdu.tabHome.isNotBlank())
    assertTrue(BilingualStrings.Urdu.tabDiary.isNotBlank())
    assertTrue(BilingualStrings.Urdu.tabExercise.isNotBlank())
    assertTrue(BilingualStrings.Urdu.tabMood.isNotBlank())
    assertTrue(BilingualStrings.Urdu.tabTrack.isNotBlank())
    assertTrue(BilingualStrings.Urdu.personalDiary.isNotBlank())
    assertTrue(BilingualStrings.Urdu.medsBanner.isNotBlank())
    assertTrue(BilingualStrings.Urdu.creatorContactNumber.contains("03402713000"))
    assertFalse(BilingualStrings.Urdu.appTitle.contains("Sukoon"))
    assertFalse(BilingualStrings.English.appTitle.contains("سکون"))
  }
}
