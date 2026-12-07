package com.example.data.content

enum class QuotePeriod {
  MORNING,
  EVENING,
}

data class MotivationQuote(
  val id: String,
  val period: QuotePeriod,
  val textEn: String,
  val textUr: String,
  val categoryEn: String,
  val categoryUr: String,
)

data class GroundingPrompt(
  val id: String,
  val titleEn: String,
  val titleUr: String,
  val bodyEn: String,
  val bodyUr: String,
)

object OfflineMotivationCatalog {

  val quotes: List<MotivationQuote> =
    listOf(
      MotivationQuote(
        id = "m_sabr_1",
        period = QuotePeriod.MORNING,
        textEn =
          "Small steady steps with patience (Sabr) carry more strength than rushing. You are doing enough today.",
        textUr =
          "صبر کے ساتھ اٹھائے گئے چھوٹے اور مستقل قدم جلد بازی سے زیادہ طاقت رکھتے ہیں۔ آج آپ اپنی پوری کوشش کر رہے ہیں۔",
        categoryEn = "Morning Resilience",
        categoryUr = "صبح کا حوصلہ",
      ),
      MotivationQuote(
        id = "m_strength_2",
        period = QuotePeriod.MORNING,
        textEn =
          "Every sunrise brings quiet strength. Go at your own pace—patience and consistency are your superpower.",
        textUr =
          "ہر نئی صبح ایک نیا حوصلہ لاتی ہے۔ اپنی رفتار سے چلیں، صبر اور مستقل مزاجی آپ کی اصل طاقت ہے۔",
        categoryEn = "Morning Resilience",
        categoryUr = "صبح کا حوصلہ",
      ),
      MotivationQuote(
        id = "m_faith_3",
        period = QuotePeriod.MORNING,
        textEn =
          "Your worth is not measured by speed. Even resting to heal is meaningful progress.",
        textUr =
          "آپ کی قدر تیز رفتاری سے نہیں ناپی جاتی۔ صحت یابی کے لیے آرام کرنا بھی ایک اہم کامیابی ہے۔",
        categoryEn = "Self-Belief",
        categoryUr = "خود اعتمادی",
      ),
      MotivationQuote(
        id = "m_hope_4",
        period = QuotePeriod.MORNING,
        textEn =
          "Allah does not burden a soul beyond what it can bear. Take one gentle breath and begin again.",
        textUr =
          "اللہ کسی جان پر اس کی طاقت سے زیادہ بوجھ نہیں ڈالتا۔ ایک گہرا سانس لیں اور سکون سے آغاز کریں۔",
        categoryEn = "Patience & Peace",
        categoryUr = "صبر اور سکون",
      ),
      MotivationQuote(
        id = "m_courage_5",
        period = QuotePeriod.MORNING,
        textEn =
          "What feels small to others may be a mountain you climbed today. Honour your effort with kindness.",
        textUr =
          "جو کام دوسروں کو چھوٹا لگے، وہ آج آپ کی بڑی کامیابی ہو سکتی ہے۔ اپنی محنت کو عزت دیں۔",
        categoryEn = "Quiet Courage",
        categoryUr = "خاموش ہمت",
      ),
      MotivationQuote(
        id = "m_gratitude_6",
        period = QuotePeriod.MORNING,
        textEn =
          "A calm heart, a glass of clean water, and one kind thought can brighten the whole afternoon.",
        textUr =
          "پرسکون دل، صاف پانی کا ایک گلاس، اور ایک مثبت خیال پورے دن کو روشن کر سکتا ہے۔",
        categoryEn = "Daily Gratitude",
        categoryUr = "شکر گزاری",
      ),
      MotivationQuote(
        id = "e_rest_1",
        period = QuotePeriod.EVENING,
        textEn =
          "Let the day's worries rest like tea leaves settling in a cup. Tonight belongs to calm recovery.",
        textUr =
          "دن بھر کی فکریں اب آرام سے چھوڑ دیں۔ یہ رات آپ کے سکون اور آرام کے لیے ہے۔",
        categoryEn = "Evening Calm",
        categoryUr = "شام کا سکون",
      ),
      MotivationQuote(
        id = "e_forgive_2",
        period = QuotePeriod.EVENING,
        textEn =
          "Whatever stayed unfinished today can wait safely for tomorrow. You showed up with resilience.",
        textUr =
          "آج جو کام ادھورا رہ گیا وہ کل آرام سے ہو جائے گا۔ آج آپ نے ہمت سے دن گزارا، یہی کافی ہے۔",
        categoryEn = "Gentle Closure",
        categoryUr = "نرم دل اختتام",
      ),
      MotivationQuote(
        id = "e_peace_3",
        period = QuotePeriod.EVENING,
        textEn =
          "Release tension from your shoulders and jaw. Breathe out slowly and trust tomorrow's mercy.",
        textUr =
          "اپنے کندھوں کا بوجھ ہلکا کریں۔ آہستہ سے سانس باہر چھوڑیں اور آنے والے کل پر بھروسہ رکھیں۔",
        categoryEn = "Night Release",
        categoryUr = "رات کا اطمینان",
      ),
      MotivationQuote(
        id = "e_wins_4",
        period = QuotePeriod.EVENING,
        textEn =
          "Count one small blessing tonight—a warm meal, a caring family voice, or a quiet moment of peace.",
        textUr =
          "آج رات کسی ایک نعمت کو یاد کریں—گھر کا کھانا، کسی اپنے کی آواز، یا سکون کا ایک لمحہ۔",
        categoryEn = "Evening Shukr",
        categoryUr = "شام کا شکر",
      ),
    )

  val groundingPrompts: List<GroundingPrompt> =
    listOf(
      GroundingPrompt(
        id = "g_54321",
        titleEn = "5-4-3-2-1 Gentle Grounding",
        titleUr = "5-4-3-2-1 توجہ بحال کرنے کی مشق",
        bodyEn =
          "Notice 3 calm things you can see around you, 2 gentle sounds you can hear, and 1 comfortable surface supporting your hands or feet.",
        bodyUr =
          "اپنے اردگرد 3 پرسکون چیزیں دیکھیں، 2 ہلکی آوازیں سنیں، اور 1 آرام دہ چیز محسوس کریں جو آپ کے ہاتھ یا پاؤں کو سہارا دے رہی ہے۔",
      ),
      GroundingPrompt(
        id = "g_shoulders",
        titleEn = "Drop Shoulders & Soften Breath",
        titleUr = "کندھے ڈھیلے چھوڑیں اور سانس نرم کریں",
        bodyEn =
          "Lower your shoulders away from your ears, unclench your hands, and breathe out twice as slowly as you breathed in.",
        bodyUr =
          "اپنے کندھوں کو نیچے ڈھیلا چھوڑیں، ہاتھ کھولیں، اور جتنی دیر سانس اندر لیں اس سے دگنی دیر میں باہر چھوڑیں۔",
      ),
      GroundingPrompt(
        id = "g_sabr",
        titleEn = "This Moment Will Pass Gently",
        titleUr = "یہ مشکل لمحہ بھی گزر جائے گا",
        bodyEn =
          "Heavy feelings are like passing monsoon clouds—they feel loud right now, yet the clear sky remains behind them.",
        bodyUr =
          "بھاری احساسات گزرتے بادلوں کی طرح ہیں—ابھی گہرے لگتے ہیں مگر ان کے پیچھے صاف آسمان ہمیشہ موجود ہے۔",
      ),
      GroundingPrompt(
        id = "g_water",
        titleEn = "Cool Water Reset",
        titleUr = "ٹھنڈے پانی سے تازگی",
        bodyEn =
          "Take three small sips of water slowly. Feel the cool temperature bring your mind back to the present room.",
        bodyUr =
          "آرام سے پانی کے تین چھوٹے گھونٹ لیں۔ اس کی ٹھنڈک سے اپنے ذہن کو موجودہ لمحے میں واپس لائیں۔",
      ),
    )
}
