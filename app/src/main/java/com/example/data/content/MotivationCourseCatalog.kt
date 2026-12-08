package com.example.data.content

data class MotivationLesson(
  val id: String,
  val sessionNumber: Int,
  val durationMin: Int,
  val titleEn: String,
  val titleUr: String,
  val summaryEn: String,
  val summaryUr: String,
  val reflectionEn: String,
  val reflectionUr: String,
  val actionStepEn: String,
  val actionStepUr: String,
)

object MotivationCourseCatalog {
  val lessons: List<MotivationLesson> =
    listOf(
      MotivationLesson(
        id = "course_1",
        sessionNumber = 1,
        durationMin = 3,
        titleEn = "Your Worth Is Complete",
        titleUr = "آپ کی قدر و منزلت مکمل ہے",
        summaryEn =
          "True dignity does not depend on speed, eyesight, hearing, or how fast you walk. You matter completely right now.",
        summaryUr =
          "اصل عزت اور وقار تیز چلنے، دیکھنے یا سننے پر منحصر نہیں۔ آپ جیسے ہیں، پورے احترام اور قدر کے مستحق ہیں۔",
        reflectionEn = "Name one personal quality you appreciate about yourself today.",
        reflectionUr = "آج اپنی کسی ایک اچھی خوبی کو دل میں یاد کریں یا ڈائری میں لکھیں۔",
        actionStepEn = "Place one hand over your heart and take 3 unhurried breaths.",
        actionStepUr = "اپنے دل پر ہاتھ رکھیں اور 3 گہرے، پرسکون سانس لیں۔",
      ),
      MotivationLesson(
        id = "course_2",
        sessionNumber = 2,
        durationMin = 4,
        titleEn = "Active Sabr: Strength Without Rush",
        titleUr = "صبر کا ہنر: جلدی کے بغیر مضبوطی",
        summaryEn =
          "Patience (Sabr) is not passive waiting. It is steady, gentle persistence — resting when your body asks, and rising again softly.",
        summaryUr =
          "صبر بے بسی کا نام نہیں، بلکہ مستقل مزاجی اور نرمی سے آگے بڑھنے کی طاقت ہے — جب تھکن ہو تو آرام کرنا اور پھر تازہ دم ہونا۔",
        reflectionEn = "What is one slow step you can take today without stressing yourself?",
        reflectionUr = "آج بغیر دباؤ کے آپ کون سا ایک چھوٹا قدم اٹھا سکتے ہیں؟",
        actionStepEn = "Drink one full glass of water slowly and mindfully.",
        actionStepUr = "آرام سے پانی کا ایک گلاس چھوٹے چھوٹے گھونٹ لے کر پئیں۔",
      ),
      MotivationLesson(
        id = "course_3",
        sessionNumber = 3,
        durationMin = 4,
        titleEn = "Small Steps Beat Perfection",
        titleUr = "کمال سے بہتر ہے چھوٹا مستقل قدم",
        summaryEn =
          "Doing 5 minutes of gentle movement or writing two honest lines in your diary matters far more than waiting for a 'perfect' day.",
        summaryUr =
          "کسی کامل دن کے انتظار سے بہتر ہے کہ آج صرف 5 منٹ ہلکی ورزش یا ڈائری کی دو سطریں لکھ لی جائیں۔",
        reflectionEn = "Which small daily routine gives you the most calm?",
        reflectionUr = "کون سا چھوٹا روزمرہ عمل آپ کو سب سے زیادہ سکون دیتا ہے؟",
        actionStepEn = "Complete one gentle exercise from the Exercise page at your own pace.",
        actionStepUr = "ایکسرسائز صفحے سے اپنی سہولت کے مطابق ایک ہلکی مشق مکمل کریں۔",
      ),
      MotivationLesson(
        id = "course_4",
        sessionNumber = 4,
        durationMin = 3,
        titleEn = "Calming Heavy Emotions",
        titleUr = "بھاری جذبات اور غصے کو نرم کرنا",
        summaryEn =
          "Stress, sadness, or frustration are signals asking for care, not flaws in your character. Grounding brings the nervous system back to safety.",
        summaryUr =
          "اداسی، چڑچڑاہٹ یا گھبراہٹ کمزوری نہیں بلکہ اس بات کا اشارہ ہے کہ آپ کو توجہ اور آرام کی ضرورت ہے۔",
        reflectionEn = "How does your body feel right now from shoulders down to hands?",
        reflectionUr = "اس وقت آپ کے کندھوں سے لے کر ہاتھوں تک جسم کیسا محسوس کر رہا ہے؟",
        actionStepEn = "Drop your shoulders gently and try a 2-minute 4-4-6 breathing session.",
        actionStepUr = "کندھے ڈھیلے چھوڑیں اور 2 منٹ کی 4-4-6 سانس کی مشق کریں۔",
      ),
      MotivationLesson(
        id = "course_5",
        sessionNumber = 5,
        durationMin = 4,
        titleEn = "Honouring Rest Without Guilt",
        titleUr = "بغیر احساسِ جرم کے آرام کا احترام",
        summaryEn =
          "Your body and mind rebuild energy during sleep and quiet rest. Taking breaks helps you stay consistent throughout the week.",
        summaryUr =
          "نیند اور خاموش آرام کے دوران جسم اور ذہن نئی توانائی حاصل کرتے ہیں۔ وقفہ لینا آپ کو پورے ہفتے کے لیے مضبوط رکھتا ہے۔",
        reflectionEn = "Did you give yourself permission to rest today?",
        reflectionUr = "کیا آج آپ نے خود کو تھوڑا پرسکون آرام دیا؟",
        actionStepEn = "Log your rest hours honestly and dim bright screens before sleep.",
        actionStepUr = "آج کے آرام کا وقت درج کریں اور سونے سے پہلے اسکرین کی روشنی کم رکھیں۔",
      ),
      MotivationLesson(
        id = "course_6",
        sessionNumber = 6,
        durationMin = 4,
        titleEn = "Gratitude & Barakah Mindset",
        titleUr = "شکر گزاری اور برکت کا زاویہ",
        summaryEn =
          "Gratitude does not ignore difficulty — it gently balances your attention by noticing warm food, kind people, and quiet moments of mercy.",
        summaryUr =
          "شکر گزاری مشکلات کو جھٹلاتی نہیں، بلکہ گھر کے کھانے، اپنوں کی محبت اور سکون کے لمحات پر نظر ڈال کر دل کو ہلکا کرتی ہے۔",
        reflectionEn = "Write down one blessing from today inside your Personal Diary.",
        reflectionUr = "آج کی کسی ایک نعمت کو اپنی ذاتی ڈائری میں محفوظ کریں۔",
        actionStepEn = "Say Alhamdulillah or offer a heartfelt silent thank-you.",
        actionStepUr = "دل سے شکر ادا کریں اور کسی ایک چھوٹی نعمت کو یاد کریں۔",
      ),
    )
}
