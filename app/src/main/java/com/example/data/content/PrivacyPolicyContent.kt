package com.example.data.content

data class PolicySection(
  val titleEn: String,
  val titleUr: String,
  val bodyEn: String,
  val bodyUr: String,
)

object PrivacyPolicyContent {

  val sections: List<PolicySection> =
    listOf(
      PolicySection(
        titleEn = "1. Friendly Wellness Companion (ایک دوست ایپ)",
        titleUr = "1. ایک دوست اور روزمرہ ساتھی ایپ",
        bodyEn =
          "Sukoon (سکون) is designed strictly as a friendly, supportive daily wellness and self-care companion. It helps you organize daily routines, gentle breathing, personal diary reflections, and self-entered reminders.",
        bodyUr =
          "سکون (Sukoon) ایک دوستانہ اور معاون روزمرہ ویلبیئنگ اور ذاتی نگہداشت کی ساتھی ایپ ہے۔ یہ آپ کو روزانہ کے معمولات، پرسکون سانس، ذاتی ڈائری اور ذاتی یاد دہانیوں کو منظم رکھنے میں مدد دیتی ہے۔",
      ),
      PolicySection(
        titleEn = "2. Medical Disclaimer",
        titleUr = "2. طبی دستبرداری (Medical Disclaimer)",
        bodyEn =
          "Sukoon is NOT a medical device, clinical service, or healthcare provider. It does not diagnose, treat, cure, or prevent any disease, and does not replace professional medical advice from a qualified doctor. In case of any medical emergency, please contact your local emergency services or visit a hospital immediately.",
        bodyUr =
          "سکون کوئی طبی آلہ یا کلینیکل علاج نہیں ہے۔ یہ کسی بیماری کی تشخیص، علاج یا روک تھام نہیں کرتی اور نہ ہی کسی مستند ڈاکٹر کے مشورے کا متبادل ہے۔ کسی بھی ہنگامی صورتحال میں فوراً مقامی ایمرجنسی سروسز یا قریبی ہسپتال سے رابطہ کریں۔",
      ),
      PolicySection(
        titleEn = "3. Custom Personal Medication Notes Only",
        titleUr = "3. ذاتی ادویات کی یاد دہانی (صرف آپ کے اپنے نوٹس)",
        bodyEn =
          "The My Medications section is strictly a personal note-taking reminder tool where you manually type, edit, or delete your own entries. Sukoon never recommends, prescribes, or adjusts any medicine or dosage.",
        bodyUr =
          "ذاتی ادویات (My Medications) کا سیکشن صرف ایک ذاتی نوٹ بک اور یاد دہانی کی سہولت ہے جہاں آپ خود اپنی دوائیں اور اوقات لکھتے، بدلتے یا حذف کرتے ہیں۔ ایپ کبھی کوئی دوا یا خوراک تجویز نہیں کرتی۔",
      ),
      PolicySection(
        titleEn = "4. 100% Local & Offline Privacy",
        titleUr = "4. مکمل آف لائن رازداری (Local Privacy)",
        bodyEn =
          "All personal information you enter — including your name, date of birth, optional wellness notes, accessibility category, personal diary, and medication reminders — stays 100% offline on your own device. Nothing is uploaded, tracked, shared, or sold to any external server. You can export, edit, or permanently clear all data anytime from Settings.",
        bodyUr =
          "آپ کی تمام ذاتی معلومات — بشمول نام، تاریخِ پیدائش، اختیاری صحت کے نوٹس، سہولت کی قسم، ذاتی ڈائری اور ادویات کی یاد دہانیاں — 100% آپ کے اپنے فون پر آف لائن محفوظ رہتی ہیں۔ کوئی ڈیٹا کسی بیرونی سرور پر نہیں بھیجا جاتا۔ آپ سیٹنگز میں جا کر کبھی بھی اپنا ڈیٹا تبدیل، محفوظ یا مکمل ختم کر سکتے ہیں۔",
      ),
    )

  const val CONSENT_CHECKBOX_EN =
    "I have read and agree to the Privacy Policy, and I understand that Sukoon is a wellness companion app, not a medical treatment."
  const val CONSENT_CHECKBOX_UR =
    "میں پرائیویسی پالیسی اور اس بات سے متفق ہوں کہ یہ ایپ صرف ذاتی نگہداشت اور دوستی کے لیے ہے، کسی بیماری کا طبی علاج نہیں۔"
}
