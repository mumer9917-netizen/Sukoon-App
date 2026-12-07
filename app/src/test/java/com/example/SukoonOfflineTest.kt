package com.example

import com.example.data.content.BilingualStrings
import com.example.data.content.OfflineMotivationCatalog
import com.example.data.content.QuotePeriod
import com.example.util.PinSecurityHelper
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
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
  fun bilingualStrings_provideNonEmptyEnglishAndUrduCopy() {
    assertEquals("Dashboard", BilingualStrings.English.tabDashboard)
    assertTrue(BilingualStrings.Urdu.tabDashboard.isNotBlank())
    assertTrue(BilingualStrings.Urdu.instantBoost.isNotBlank())
    assertTrue(BilingualStrings.Urdu.caregiverHandover.isNotBlank())
  }
}
