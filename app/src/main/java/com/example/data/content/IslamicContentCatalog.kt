package com.example.data.content

enum class IslamicContentType {
  QURAN,
  HADITH,
  STORY,
}

data class IslamicDailyEntry(
  val dayNumber: Int,
  val type: IslamicContentType,
  val arabicText: String,
  val sourceEn: String,
  val sourceUr: String,
  val narratorOrDateEn: String,
  val narratorOrDateUr: String,
  val authenticityOrNoteEn: String,
  val authenticityOrNoteUr: String,
  val titleEn: String,
  val titleUr: String,
  val bodyEn: String,
  val bodyUr: String,
  val reflectionEn: String,
  val reflectionUr: String,
)

object IslamicContentCatalog {

  val entries: List<IslamicDailyEntry> =
    listOf(
      IslamicDailyEntry(
        dayNumber = 1,
        type = IslamicContentType.QURAN,
        arabicText = "فَإِنَّ مَعَ الْعُسْرِ يُسْرًا ۝ إِنَّ مَعَ الْعُسْرِ يُسْرًا",
        sourceEn = "Surah Ash-Sharh (94), Verses 5–6",
        sourceUr = "سورۃ الانشراح (94)، آیات 5–6",
        narratorOrDateEn = "Makkan Surah • Standard Uthmani Mushaf",
        narratorOrDateUr = "مکی سورت • مصحفِ عثمانی",
        authenticityOrNoteEn = "Authentic Quranic Text (Mutawatir)",
        authenticityOrNoteUr = "قرآنِ مجید (متواتر اور قطعی نص)",
        titleEn = "Ease Walks Beside Hardship",
        titleUr = "ہر مشکل کے ساتھ آسانی ہے",
        bodyEn = "For indeed, with hardship there is ease. Indeed, with hardship there is ease.",
        bodyUr = "پس بے شک ہر مشکل کے ساتھ آسانی ہے۔ یقیناً ہر مشکل کے ساتھ آسانی ہے۔",
        reflectionEn =
          "Tafsir: In Arabic grammar, 'al-usr' (the hardship) is definite and singular, while 'yusran' (ease) is indefinite and repeated — classical scholars note that one hardship does not overcome two forms of ease.",
        reflectionUr =
          "تفسیر: عربی قواعد میں 'العُسر' (مشکل) معرفہ اور ایک ہے، جبکہ 'یُسراً' (آسانی) نکرہ اور دو بار آیا ہے؛ مفسرین بیان کرتے ہیں کہ ایک تنگی دو آسانیوں پر غالب نہیں آ سکتی۔",
      ),
      IslamicDailyEntry(
        dayNumber = 2,
        type = IslamicContentType.STORY,
        arabicText = "عَبْسَ وَتَوَلَّىٰ ۝ أَن جَاءَهُ الْأَعْمَىٰ",
        sourceEn = "Sirah & Tafsir Literature • Surah Abasa (80:1–2)",
        sourceUr = "سیرت و تفسیر • سورۃ عبس (80:1–2)",
        narratorOrDateEn = "Makkan & Madinan Period (~610–632 CE)",
        narratorOrDateUr = "عہدِ نبوی (مکہ و مدینہ)",
        authenticityOrNoteEn =
          "Established Fact: Abdullah ibn Umm Maktum (RA) was appointed Muezzin and frequently entrusted with leading Madinah; exact number of appointments varies across classical reports.",
        authenticityOrNoteUr =
          "مستند تاریخی حقیقت: حضرت عبداللہ بن ام مکتومؓ مؤذنِ رسول تھے اور کئی مرتبہ مدینہ میں نائب مقرر ہوئے؛ تعداد کے حوالے سے مختلف روایات پائی جاتی ہیں۔",
        titleEn = "Blindness Never Stopped Leadership",
        titleUr = "بصارت کی محرومی قیادت کی رکاوٹ نہیں بنی",
        bodyEn =
          "Sayyiduna Abdullah ibn Umm Maktum (RA) was blind, yet the Prophet ﷺ appointed him Muezzin of Madinah and repeatedly entrusted him with leadership responsibilities in Madinah during journeys.",
        bodyUr =
          "حضرت عبداللہ بن ام مکتومؓ نابینا تھے، مگر نبی کریم ﷺ نے انہیں مدینہ کا مؤذن مقرر فرمایا اور متعدد اسفار کے دوران مدینہ کی ذمہ داری انہیں سونپی۔",
        reflectionEn =
          "Lesson: Physical sight is never the measure of capability. Your heart, sincerity, and steady effort carry immense honour in Islam.",
        reflectionUr =
          "سبق: انسان کی قدر جسمانی آنکھوں سے نہیں بلکہ دل کی روشنی، اخلاص اور محنت سے ہوتی ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 3,
        type = IslamicContentType.HADITH,
        arabicText = "إِنَّ اللَّهَ لَا يَنْظُرُ إِلَى صُوَرِكُمْ وَأَمْوَالِكُمْ، وَلَكِنْ يَنْظُرُ إِلَى قُلُوبِكُمْ وَأَعْمَالِكُمْ",
        sourceEn = "Sahih Muslim • Hadith 2564",
        sourceUr = "صحیح مسلم • حدیث 2564",
        narratorOrDateEn = "Narrated by Abu Hurairah (RA)",
        narratorOrDateUr = "راوی: حضرت ابوہریرہؓ",
        authenticityOrNoteEn = "Authenticity: Sahih (Authentic — Sahih Muslim)",
        authenticityOrNoteUr = "درجہ: صحیح (صحیح مسلم)",
        titleEn = "Allah Looks at Hearts, Not Bodies",
        titleUr = "اللہ جسموں کو نہیں، دلوں کو دیکھتا ہے",
        bodyEn =
          "The Messenger of Allah ﷺ said: Verily Allah does not look at your appearance or wealth, but rather He looks at your hearts and your deeds.",
        bodyUr =
          "رسول اللہ ﷺ نے فرمایا: بے شک اللہ تمہاری صورتوں اور مال کو نہیں دیکھتا، بلکہ وہ تمہارے دلوں اور اعمال کو دیکھتا ہے۔",
        reflectionEn =
          "Meaning: Society may judge outward limitations, yet Allah values sincerity, kindness, and every small patient step you take.",
        reflectionUr =
          "مفہوم: دنیا ظاہری حالات دیکھتی ہے، مگر ربِ کائنات آپ کے دل کی نیت، صبر اور ہر نیکی کی قدر فرماتا ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 4,
        type = IslamicContentType.QURAN,
        arabicText = "وَلَسَوْفَ يُعْطِيكَ رَبُّكَ فَتَرْضَىٰ",
        sourceEn = "Surah Ad-Duha (93), Verse 5",
        sourceUr = "سورۃ الضحیٰ (93)، آیت 5",
        narratorOrDateEn = "Makkan Surah • Standard Uthmani Mushaf",
        narratorOrDateUr = "مکی سورت • مصحفِ عثمانی",
        authenticityOrNoteEn = "Authentic Quranic Text (Mutawatir)",
        authenticityOrNoteUr = "قرآنِ مجید (متواتر اور قطعی نص)",
        titleEn = "Your Lord Will Soon Give Until You Are Pleased",
        titleUr = "عنقریب آپ کا رب اتنا عطا کرے گا کہ آپ راضی ہو جائیں گے",
        bodyEn = "And your Lord is going to give you, and you will be satisfied.",
        bodyUr = "اور عنقریب آپ کا رب آپ کو اتنا عطا فرمائے گا کہ آپ خوش اور راضی ہو جائیں گے۔",
        reflectionEn =
          "Tafsir: Revealed during a quiet pause in revelation, Surah Ad-Duha reassures the believing heart that Allah never abandons or forgets His servant.",
        reflectionUr =
          "تفسیر: وحی کے عارضی وقفے کے بعد نازل ہونے والی اس آیت میں یقین دلایا گیا ہے کہ اللہ اپنے بندے کو کبھی تنہا یا فراموش نہیں چھوڑتا۔",
      ),
      IslamicDailyEntry(
        dayNumber = 5,
        type = IslamicContentType.STORY,
        arabicText = "لَيْسَ عَلَى الْأَعْرَجِ حَرَجٌ",
        sourceEn = "Surah An-Nur (24:61) & Battle of Uhud Sirah",
        sourceUr = "سورۃ النور (24:61) اور غزوۂ احد کی سیرت",
        narratorOrDateEn = "Madinan Period • Uhud ~3 AH (625 CE)",
        narratorOrDateUr = "مدنی دور • غزوۂ احد تقریباً 3 ہجری",
        authenticityOrNoteEn =
          "Established Fact: Quranic verse explicitly excuses those with mobility impairment; Amr ibn al-Jamuh's devotion at Uhud is recorded in early Sirah works (Ibn Ishaq/Ibn Hisham).",
        authenticityOrNoteUr =
          "مستند حوالہ: قرآن میں معذوری پر رخصت صراحت سے مذکور ہے؛ حضرت عمرو بن الجموحؓ کا واقعہ کتبِ سیرت (ابن ہشام) میں منقول ہے۔",
        titleEn = "Honouring Courage Beyond Physical Limits",
        titleUr = "جسمانی معذوری کے باوجود غیر معمولی عزم",
        bodyEn =
          "Sayyiduna Amr ibn al-Jamuh (RA) walked with a severe limp. Though excused by the Quran from physical hardship, his sincerity and courage remained a lasting example in early Madinah.",
        bodyUr =
          "حضرت عمرو بن الجموحؓ لنگڑے پن کا شکار تھے۔ قرآن نے انہیں مشقت سے معذور قرار دیا تھا، مگر ان کے عزم اور اخلاص نے تاریخ میں روشن مثال قائم کی۔",
        reflectionEn =
          "Lesson: Islam honours both your valid limits and your high spirit — rest when needed, and pursue goodness without guilt.",
        reflectionUr =
          "سبق: اسلام آپ کی جسمانی حدود کا احترام بھی کرتا ہے اور آپ کے بلند حوصلے کی قدر بھی فرماتا ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 6,
        type = IslamicContentType.HADITH,
        arabicText = "مَا يُصِيبُ الْمُسْلِمَ مِنْ نَصَبٍ وَلَا وَصَبٍ وَلَا هَمٍّ وَلَا حُزْنٍ وَلَا أَذًى وَلَا غَمٍّ حَتَّى الشَّوْكَةِ يُشَاكُهَا، إِلَّا كَفَّرَ اللَّهُ بِهَا مِنْ خَطَايَاهُ",
        sourceEn = "Sahih al-Bukhari • Hadith 5641",
        sourceUr = "صحیح بخاری • حدیث 5641",
        narratorOrDateEn = "Narrated by Abu Sa'id al-Khudri & Abu Hurairah (RA)",
        narratorOrDateUr = "راوی: حضرت ابو سعید خدریؓ و حضرت ابوہریرہؓ",
        authenticityOrNoteEn = "Authenticity: Sahih (Agreed Upon — Sahih al-Bukhari)",
        authenticityOrNoteUr = "درجہ: صحیح (متفق علیہ — صحیح بخاری)",
        titleEn = "Every Quiet Ache Has Spiritual Value",
        titleUr = "ہر تھکاوٹ اور تکلیف پر اجر و درجات",
        bodyEn =
          "No fatigue, illness, worry, sorrow, harm, or distress befalls a believer — even the prick of a thorn — except that Allah expiates sins through it.",
        bodyUr =
          "مومن کو جو بھی تھکاوٹ، بیماری، فکر، غم یا تکلیف پہنچتی ہے — یہاں تک کہ کانٹا بھی چبھے — تو اللہ اس کے بدلے گناہ مٹا دیتا ہے۔",
        reflectionEn =
          "Meaning: Not a single difficult hour you endure quietly goes unnoticed by Allah.",
        reflectionUr =
          "مفہوم: آپ کی خاموش برداشت کا ایک لمحہ بھی اللہ کے ہاں ضائع نہیں جاتا۔",
      ),
      IslamicDailyEntry(
        dayNumber = 7,
        type = IslamicContentType.QURAN,
        arabicText = "أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ",
        sourceEn = "Surah Ar-Ra'd (13), Verse 28",
        sourceUr = "سورۃ الرعد (13)، آیت 28",
        narratorOrDateEn = "Quranic Revelation • Standard Uthmani Mushaf",
        narratorOrDateUr = "قرآنی نص • مصحفِ عثمانی",
        authenticityOrNoteEn = "Authentic Quranic Text (Mutawatir)",
        authenticityOrNoteUr = "قرآنِ مجید (متواتر اور قطعی نص)",
        titleEn = "Hearts Find Tranquility in Remembrance",
        titleUr = "دلوں کا اطمینان اللہ کی یاد میں ہے",
        bodyEn = "Unquestionably, by the remembrance of Allah hearts are assured.",
        bodyUr = "خبردار! بے شک اللہ کے ذکر ہی سے دلوں کو اصل اطمینان نصیب ہوتا ہے۔",
        reflectionEn =
          "Tafsir: Even when external circumstances take time to change, calm remembrance (Dhikr) anchors the heart in serenity.",
        reflectionUr =
          "تفسیر: جب حالات بدلنے میں وقت لگے تب بھی اللہ کا ذکر دل کو قرار بخش دیتا ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 8,
        type = IslamicContentType.HADITH,
        arabicText = "إِنْ كَانَتِ الأَمَةُ مِنْ إِمَاءِ أَهْلِ الْمَدِينَةِ لَتَأْخُذُ بِيَدِ رَسُولِ اللَّهِ صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ فَتَنْطَلِقُ بِهِ حَيْثُ شَاءَتْ",
        sourceEn = "Sahih al-Bukhari • Hadith 6072",
        sourceUr = "صحیح بخاری • حدیث 6072",
        narratorOrDateEn = "Narrated by Anas ibn Malik (RA)",
        narratorOrDateUr = "راوی: حضرت انس بن مالکؓ",
        authenticityOrNoteEn = "Authenticity: Sahih (Authentic — Sahih al-Bukhari)",
        authenticityOrNoteUr = "درجہ: صحیح (صحیح بخاری)",
        titleEn = "Patience & Humility With Every Person",
        titleUr = "ہر شخص کے ساتھ تواضع اور نرمی",
        bodyEn =
          "Anas (RA) reported that even a servant girl in Madinah would take the hand of the Messenger of Allah ﷺ and lead him wherever she needed help, and he would patiently listen and assist.",
        bodyUr =
          "حضرت انسؓ بیان کرتے ہیں کہ مدینہ کی کوئی کنیز بھی رسول اللہ ﷺ کا ہاتھ پکڑ کر اپنی ضرورت کے لیے لے جاتی تو آپ ﷺ نہایت تواضع سے اس کی بات سنتے اور مدد فرماتے۔",
        reflectionEn =
          "Lesson: You deserve patience, dignity, and unhurried respect in your daily life.",
        reflectionUr =
          "سبق: آپ مکمل عزت، محبت اور سکون سے سنے جانے کے حقدار ہیں۔",
      ),
      IslamicDailyEntry(
        dayNumber = 9,
        type = IslamicContentType.HADITH,
        arabicText = "عَجَبًا لِأَمْرِ الْمُؤْمِنِ، إِنَّ أَمْرَهُ كُلَّهُ خَيْرٌ",
        sourceEn = "Sahih Muslim • Hadith 2999",
        sourceUr = "صحیح مسلم • حدیث 2999",
        narratorOrDateEn = "Narrated by Suhaib ar-Rumi (RA)",
        narratorOrDateUr = "راوی: حضرت صہیب رومیؓ",
        authenticityOrNoteEn = "Authenticity: Sahih (Authentic — Sahih Muslim)",
        authenticityOrNoteUr = "درجہ: صحیح (صحیح مسلم)",
        titleEn = "Gratitude in Ease, Patience in Trial",
        titleUr = "خوشی میں شکر اور آزمائش میں صبر",
        bodyEn =
          "Wondrous is the affair of the believer! All of their affair is good: if ease reaches them, they are grateful; if hardship touches them, they are patient — and both are good for them.",
        bodyUr =
          "مومن کا معاملہ عجیب ہے، اس کا ہر حال خیر ہے: اگر راحت ملے تو شکر کرتا ہے اور تکلیف آئے تو صبر کرتا ہے، اور دونوں اس کے لیے بہتر ہیں۔",
        reflectionEn =
          "Meaning: Whether today feels bright or heavy, gratitude and gentle patience turn the day into reward.",
        reflectionUr =
          "مفہوم: آج کا دن ہلکا ہو یا بھاری، شکر اور صبر ہر لمحے کو قیمتی بنا دیتے ہیں۔",
      ),
      IslamicDailyEntry(
        dayNumber = 10,
        type = IslamicContentType.QURAN,
        arabicText = "يَا أَيُّهَا الَّذِينَ آمَنُوا اسْتَعِينُوا بِالصَّبْرِ وَالصَّلَاةِ ۚ إِنَّ اللَّهَ مَعَ الصَّابِرِينَ",
        sourceEn = "Surah Al-Baqarah (2), Verse 153",
        sourceUr = "سورۃ البقرۃ (2)، آیت 153",
        narratorOrDateEn = "Madinan Surah • Standard Uthmani Mushaf",
        narratorOrDateUr = "مدنی سورت • مصحفِ عثمانی",
        authenticityOrNoteEn = "Authentic Quranic Text (Mutawatir)",
        authenticityOrNoteUr = "قرآنِ مجید (متواتر اور قطعی نص)",
        titleEn = "Allah Is With the Patient",
        titleUr = "بے شک اللہ صبر کرنے والوں کے ساتھ ہے",
        bodyEn =
          "O you who believe, seek help through patience and prayer. Indeed, Allah is with the patient.",
        bodyUr =
          "اے ایمان والو! صبر اور نماز کے ذریعے مدد طلب کرو۔ بے شک اللہ صبر کرنے والوں کے ساتھ ہے۔",
        reflectionEn =
          "Tafsir: Allah does not merely promise reward to the patient — He promises His special help and nearness.",
        reflectionUr =
          "تفسیر: اللہ صبر کرنے والوں کو صرف اجر ہی نہیں بلکہ اپنی خاص مدد اور قرب عطا فرماتا ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 11,
        type = IslamicContentType.HADITH,
        arabicText = "هَذَا مِنِّي وَأَنَا مِنْهُ",
        sourceEn = "Sahih Muslim • Hadith 2472",
        sourceUr = "صحیح مسلم • حدیث 2472",
        narratorOrDateEn = "Narrated by Abu Barzah al-Aslami (RA)",
        narratorOrDateUr = "راوی: حضرت ابو برزہ اسلمیؓ",
        authenticityOrNoteEn = "Authenticity: Sahih (Authentic — Sahih Muslim)",
        authenticityOrNoteUr = "درجہ: صحیح (صحیح مسلم)",
        titleEn = "Dignity When Others Overlook You",
        titleUr = "جب دنیا نظر انداز کرے تو رب عزت دیتا ہے",
        bodyEn =
          "Sayyiduna Julaybib (RA) was overlooked by many people in society, yet the Prophet ﷺ personally cared for him and declared with honour: 'He is from me and I am from him.'",
        bodyUr =
          "حضرت جلیبیبؓ کو لوگ ظاہری حیثیت کی وجہ سے نظر انداز کرتے تھے، مگر نبی کریم ﷺ نے ان کی عزت افزائی فرما کر کہا: 'یہ مجھ سے ہے اور میں اس سے ہوں۔'",
        reflectionEn =
          "Lesson: Never measure your value by worldly standards. True dignity comes from character and faith.",
        reflectionUr =
          "سبق: اپنی قدر دنیا کے پیمانوں سے نہ ماپیں؛ اصل عزت کردار اور ایمان سے ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 12,
        type = IslamicContentType.HADITH,
        arabicText = "يَسِّرُوا وَلَا تُعَسِّرُوا، وَبَشِّرُوا وَلَا تُنَفِّرُوا",
        sourceEn = "Sahih al-Bukhari • Hadith 69",
        sourceUr = "صحیح بخاری • حدیث 69",
        narratorOrDateEn = "Narrated by Anas ibn Malik (RA)",
        narratorOrDateUr = "راوی: حضرت انس بن مالکؓ",
        authenticityOrNoteEn = "Authenticity: Sahih (Agreed Upon — Sahih al-Bukhari)",
        authenticityOrNoteUr = "درجہ: صحیح (متفق علیہ — صحیح بخاری)",
        titleEn = "Make Things Easy & Give Glad Tidings",
        titleUr = "آسانی پیدا کرو اور خوشخبری سناؤ",
        bodyEn =
          "Make things easy and do not make them difficult; give glad tidings and do not drive people away.",
        bodyUr =
          "آسانیاں پیدا کرو اور مشکل میں نہ ڈالو، خوشخبری دو اور نفرت نہ پھیلاؤ۔",
        reflectionEn =
          "Meaning: Be gentle with yourself too — small, manageable daily steps honour the Prophetic spirit of ease.",
        reflectionUr =
          "مفہوم: اپنے ساتھ بھی نرمی برتیں؛ چھوٹے اور آسان قدم اٹھانا سنت کے مطابق ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 13,
        type = IslamicContentType.QURAN,
        arabicText = "رَبِّ اشْرَحْ لِي صَدْرِي ۝ وَيَسِّرْ لِي أَمْرِي",
        sourceEn = "Surah Taha (20), Verses 25–26",
        sourceUr = "سورۃ طٰہٰ (20)، آیات 25–26",
        narratorOrDateEn = "Makkan Surah • Standard Uthmani Mushaf",
        narratorOrDateUr = "مکی سورت • مصحفِ عثمانی",
        authenticityOrNoteEn = "Authentic Quranic Text (Mutawatir)",
        authenticityOrNoteUr = "قرآنِ مجید (متواتر اور قطعی نص)",
        titleEn = "Prophet Musa's Dua for Ease & Clarity",
        titleUr = "حضرت موسیٰؑ کی شرحِ صدر اور آسانی کی دعا",
        bodyEn = "My Lord, expand for me my chest and ease for me my task.",
        bodyUr = "اے میرے رب! میرا سینہ کھول دے اور میرا کام میرے لیے آسان فرما دے۔",
        reflectionEn =
          "Tafsir: When Prophet Musa (AS) faced a speech difficulty and a major task, he began with this heartfelt dua asking for inner calm and clarity.",
        reflectionUr =
          "تفسیر: حضرت موسیٰؑ نے بولنے کی دشواری کے وقت یہ دعا مانگی تھی — دل کا اطمینان اور آسانی طلب کرنا بہترین شروعات ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 14,
        type = IslamicContentType.STORY,
        arabicText = "وَتَعَاوَنُوا عَلَى الْبِرِّ وَالتَّقْوَىٰ",
        sourceEn = "Classical Historical Compilations (Hilyat al-Awliya / Tabari)",
        sourceUr = "تاریخی روایات (حلیۃ الاولیاء / تاریخِ طبری)",
        narratorOrDateEn = "Early Rashidun Caliphate Era (~11–23 AH / 632–644 CE)",
        narratorOrDateUr = "عہدِ خلافتِ راشدہ (تقریباً 11–23 ہجری)",
        authenticityOrNoteEn =
          "Historical Report (Attribution Varies): Classical sources often report Abu Bakr (RA) serving a blind elderly woman quietly while Umar (RA) discovered his example; check individual chains before formal citation.",
        authenticityOrNoteUr =
          "تاریخی روایت (تحقیق طلب): متعدد کتب میں یہ واقعہ حضرت ابوبکر صدیقؓ اور حضرت عمرؓ دونوں سے مختلف طرق سے منقول ہے؛ سند کی مزید تحقیق کی جا سکتی ہے۔",
        titleEn = "Quiet Service for a Blind Elderly Woman",
        titleUr = "نابینا بزرگ خاتون کی خاموش خدمت",
        bodyEn =
          "Early historical accounts preserve a moving tradition from Madinah in which the Caliph quietly visited a blind elderly woman at dawn to sweep, bring water, and care for her home without seeking praise.",
        bodyUr =
          "ابتدائی اسلامی تاریخ میں مدینہ کی ایک نابینا بزرگ خاتون کی خاموش خدمت کا واقعہ بیان کیا جاتا ہے کہ خلیفۂ وقت فجر کے قریب جا کر ان کے گھر کی صفائی اور پانی کا انتظام کرتے تھے۔",
        reflectionEn =
          "Lesson: Quietly supporting older persons and persons with disabilities is deeply honoured in Islamic ethics.",
        reflectionUr =
          "سبق: خاص افراد اور بزرگوں کی عزت کے ساتھ خاموش خدمت اسلامی اخلاقیات کا روشن اصول ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 15,
        type = IslamicContentType.HADITH,
        arabicText = "أَحَبُّ الْأَعْمَالِ إِلَى اللَّهِ أَدْوَمُهَا وَإِنْ قَلَّ",
        sourceEn = "Sahih al-Bukhari • Hadith 6464",
        sourceUr = "صحیح بخاری • حدیث 6464",
        narratorOrDateEn = "Narrated by Aishah (RA)",
        narratorOrDateUr = "راوی: حضرت عائشہ صدیقہؓ",
        authenticityOrNoteEn = "Authenticity: Sahih (Agreed Upon — Sahih al-Bukhari)",
        authenticityOrNoteUr = "درجہ: صحیح (متفق علیہ — صحیح بخاری)",
        titleEn = "Small Consistent Steps Are Most Beloved",
        titleUr = "تھوڑا مگر مستقل عمل اللہ کو سب سے زیادہ پسند ہے",
        bodyEn =
          "The most beloved of deeds to Allah are those that are most consistent, even if they are small.",
        bodyUr =
          "اللہ کے نزدیک سب سے پسندیدہ عمل وہ ہے جو ہمیشہ کیا جائے، چاہے وہ مقدار میں تھوڑا ہی کیوں نہ ہو۔",
        reflectionEn =
          "Meaning: Drinking water steadily, gentle stretching, or writing one calm diary note daily builds lasting strength.",
        reflectionUr =
          "مفہوم: روزانہ پانی، ہلکی ورزش یا ڈائری کی ایک سطر مستقل عادت بن کر بڑی طاقت بنتی ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 16,
        type = IslamicContentType.QURAN,
        arabicText = "وَرَحْمَتِي وَسِعَتْ كُلَّ شَيْءٍ",
        sourceEn = "Surah Al-A'raf (7), Verse 156",
        sourceUr = "سورۃ الاعراف (7)، آیت 156",
        narratorOrDateEn = "Makkan Surah • Standard Uthmani Mushaf",
        narratorOrDateUr = "مکی سورت • مصحفِ عثمانی",
        authenticityOrNoteEn = "Authentic Quranic Text (Mutawatir)",
        authenticityOrNoteUr = "قرآنِ مجید (متواتر اور قطعی نص)",
        titleEn = "His Mercy Encompasses Everything",
        titleUr = "میری رحمت ہر چیز پر حاوی ہے",
        bodyEn = "And My mercy encompasses all things.",
        bodyUr = "اور میری رحمت ہر چیز کو گھیرے ہوئے ہے۔",
        reflectionEn =
          "Tafsir: Whenever you feel discouraged, remember that you are surrounded by the limitless mercy of Ar-Rahman.",
        reflectionUr =
          "تفسیر: جب بھی دل بوجھل ہو، یاد رکھیں کہ آپ رحمٰن کی لامحدود رحمت کے سائے میں ہیں۔",
      ),
      IslamicDailyEntry(
        dayNumber = 17,
        type = IslamicContentType.QURAN,
        arabicText = "إِنَّا وَجَدْنَاهُ صَابِرًا ۚ نِّعْمَ الْعَبْدُ ۖ إِنَّهُ أَوَّابٌ",
        sourceEn = "Surah Sad (38), Verse 44",
        sourceUr = "سورۃ ص (38)، آیت 44",
        narratorOrDateEn = "Makkan Surah • Quranic Account of Prophet Ayyub (AS)",
        narratorOrDateUr = "مکی سورت • قصۂ حضرت ایوبؑ",
        authenticityOrNoteEn = "Authentic Quranic Text (Mutawatir)",
        authenticityOrNoteUr = "قرآنِ مجید (متواتر اور قطعی نص)",
        titleEn = "Prophet Ayyub's Gentle Endurance",
        titleUr = "حضرت ایوبؑ کا صبر اور شفا کی امید",
        bodyEn =
          "Indeed, We found him patient, an excellent servant. Indeed, he was one repeatedly turning back to Allah.",
        bodyUr =
          "بے شک ہم نے انہیں صبر کرنے والا پایا، وہ بہترین بندے تھے اور اللہ کی طرف بہت رجوع کرنے والے تھے۔",
        reflectionEn =
          "Tafsir: Asking Allah gently for comfort during long illness (Surah Al-Anbiya 21:83) is honoured alongside steadfast patience.",
        reflectionUr =
          "تفسیر: طویل تکلیف کے وقت رب سے نرمی سے راحت مانگنا اور صبر کرنا قرآن میں بے حد سراہا گیا ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 18,
        type = IslamicContentType.HADITH,
        arabicText = "تَبَسُّمُكَ فِي وَجْهِ أَخِيكَ لَكَ صَدَقَةٌ",
        sourceEn = "Jami at-Tirmidhi • Hadith 1956",
        sourceUr = "جامع ترمذی • حدیث 1956",
        narratorOrDateEn = "Narrated by Abu Dharr al-Ghifari (RA)",
        narratorOrDateUr = "راوی: حضرت ابوذر غفاریؓ",
        authenticityOrNoteEn = "Classification: Hasan / Sahih (Imam at-Tirmidhi graded Hasan Gharib)",
        authenticityOrNoteUr = "درجہ: حسن / صحیح (امام ترمذی نے حسن غریب قرار دیا)",
        titleEn = "A Gentle Smile Is Charity",
        titleUr = "مسکراہٹ بھی صدقہ ہے",
        bodyEn = "Your smiling in the face of your brother is charity for you.",
        bodyUr = "اپنے بھائی کے سامنے مسکرا دینا بھی تمہارے لیے صدقہ ہے۔",
        reflectionEn =
          "Meaning: Kindness does not require wealth or physical vigour — even a warm smile carries reward.",
        reflectionUr =
          "مفہوم: نیکی کے لیے دولت یا بڑی جسمانی طاقت ضروری نہیں — ایک نرم مسکراہٹ بھی اجر کا ذریعہ ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 19,
        type = IslamicContentType.QURAN,
        arabicText = "قُلْ يَا عِبَادِيَ الَّذِينَ أَسْرَفُوا عَلَىٰ أَنفُسِهِمْ لَا تَقْنَطُوا مِن رَّحْمَةِ اللَّهِ",
        sourceEn = "Surah Az-Zumar (39), Verse 53",
        sourceUr = "سورۃ الزمر (39)، آیت 53",
        narratorOrDateEn = "Makkan Surah • Standard Uthmani Mushaf",
        narratorOrDateUr = "مکی سورت • مصحفِ عثمانی",
        authenticityOrNoteEn = "Authentic Quranic Text (Mutawatir)",
        authenticityOrNoteUr = "قرآنِ مجید (متواتر اور قطعی نص)",
        titleEn = "Never Despair of Allah's Mercy",
        titleUr = "اللہ کی رحمت سے ہرگز مایوس نہ ہوں",
        bodyEn =
          "Say: O My servants who have transgressed against themselves, do not despair of the mercy of Allah.",
        bodyUr =
          "فرما دیجیے: اے میرے بندو جنہوں نے اپنی جانوں پر زیادتی کی، اللہ کی رحمت سے ہرگز مایوس نہ ہو جاؤ۔",
        reflectionEn =
          "Tafsir: Tomorrow is open to Allah's kindness. Keep a steady flame of hope alive today.",
        reflectionUr =
          "تفسیر: آنے والا کل اللہ کی رحمت سے روشن ہو سکتا ہے۔ آج امید کی کرن تھامے رکھیں۔",
      ),
      IslamicDailyEntry(
        dayNumber = 20,
        type = IslamicContentType.STORY,
        arabicText = "يُؤْتِي الْحِكْمَةَ مَن يَشَاءُ",
        sourceEn = "Sahih al-Bukhari 1395 • Biographical Works (Al-Isabah)",
        sourceUr = "صحیح بخاری 1395 • کتبِ سیرت و تراجم (الاصابہ)",
        narratorOrDateEn = "Madinan Era & Mission to Yemen (~9–10 AH / 630–631 CE)",
        narratorOrDateUr = "عہدِ نبوی • سفرِ یمن (تقریباً 9–10 ہجری)",
        authenticityOrNoteEn =
          "Established Fact: Sending Mu'adh ibn Jabal (RA) as teacher and judge to Yemen is Sahih (Bukhari/Muslim). Biographical works note he walked with a limp; details vary in secondary sources.",
        authenticityOrNoteUr =
          "مستند حقیقت: حضرت معاذ بن جبلؓ کو یمن کا معلم و قاضی بنا کر بھیجنا صحیح حدیث سے ثابت ہے؛ ان کی چال سے متعلق تفصیل کتبِ تراجم میں منقول ہے۔",
        titleEn = "Knowledge & Wisdom Above Physical Limits",
        titleUr = "علم و حکمت کا بلند مقام",
        bodyEn =
          "Sayyiduna Mu'adh ibn Jabal (RA) became one of the foremost teachers and jurists of Madinah, sent by the Prophet ﷺ to teach and guide Yemen.",
        bodyUr =
          "حضرت معاذ بن جبلؓ مدینہ کے جلیل القدر عالم اور فقیہ تھے، جنہیں نبی کریم ﷺ نے یمن کی تعلیم و رہنمائی کے لیے روانہ فرمایا۔",
        reflectionEn =
          "Lesson: Mobility challenges never diminish mental brilliance, wisdom, or life purpose.",
        reflectionUr =
          "سبق: چلنے پھرنے کی دشواری کبھی عقل، علم اور مقصدِ حیات کو کم نہیں کرتی۔",
      ),
      IslamicDailyEntry(
        dayNumber = 21,
        type = IslamicContentType.HADITH,
        arabicText = "ابْغُونِي الضُّعَفَاءَ، فَإِنَّمَا تُرْزَقُونَ وَتُنْصَرُونَ بِضُعَفَائِكُمْ",
        sourceEn = "Sunan Abi Dawud • Hadith 2594",
        sourceUr = "سنن ابی داؤد • حدیث 2594",
        narratorOrDateEn = "Narrated by Abu al-Darda (RA)",
        narratorOrDateUr = "راوی: حضرت ابو الدرداءؓ",
        authenticityOrNoteEn =
          "Classification: Authenticated by several scholars (Sahih/Hasan); check specific grading in Sunan collections.",
        authenticityOrNoteUr =
          "درجہ: متعدد محدثین نے صحیح/حسن قرار دیا ہے (سنن ابی داؤد)؛ مزید تخریج دیکھیں۔",
        titleEn = "Mercy & Provision Through Vulnerable Souls",
        titleUr = "کمزور اور خاص افراد کے طفیل رزق و مدد ملتی ہے",
        bodyEn =
          "Seek me among the vulnerable and weak, for you are only provided for and helped because of the vulnerable among you.",
        bodyUr =
          "مجھے کمزور اور حاجت مند لوگوں میں تلاش کرو، کیونکہ تمہیں رزق اور مدد انہی کے سبب عطا کی جاتی ہے۔",
        reflectionEn =
          "Meaning: Caring for elderly, unwell, and differently-abled members brings mercy and blessing to the home.",
        reflectionUr =
          "مفہوم: خاص افراد اور کمزوروں کا خیال رکھنا پورے گھر اور معاشرے کے لیے رحمت کا باعث ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 22,
        type = IslamicContentType.QURAN,
        arabicText = "لَئِن شَكَرْتُمْ لَأَزِيدَنَّكُمْ",
        sourceEn = "Surah Ibrahim (14), Verse 7",
        sourceUr = "سورۃ ابراہیم (14)، آیت 7",
        narratorOrDateEn = "Makkan Surah • Standard Uthmani Mushaf",
        narratorOrDateUr = "مکی سورت • مصحفِ عثمانی",
        authenticityOrNoteEn = "Authentic Quranic Text (Mutawatir)",
        authenticityOrNoteUr = "قرآنِ مجید (متواتر اور قطعی نص)",
        titleEn = "Gratitude Multiplies Peace",
        titleUr = "شکر گزاری نعمتوں کو بڑھا دیتی ہے",
        bodyEn = "If you are grateful, I will surely increase you.",
        bodyUr = "اگر تم شکر ادا کرو گے تو میں تمہیں اور زیادہ عطا کروں گا۔",
        reflectionEn =
          "Tafsir: Noticing everyday blessings — clean water, breath, supportive loved ones — expands gratitude in the heart.",
        reflectionUr =
          "تفسیر: آج کی چھوٹی نعمتوں — پانی، سانس اور اپنوں کی محبت — پر شکر دل کو وسیع کر دیتا ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 23,
        type = IslamicContentType.STORY,
        arabicText = "سَلَامٌ قَوْلًا مِّن رَّبٍّ رَّحِيمٍ",
        sourceEn = "Classical Islamic Jurisprudence (Al-Mabsut by al-Sarakhsi)",
        sourceUr = "اسلامی فقہ و تاریخ (المبسوط از امام سرخسیؒ)",
        narratorOrDateEn = "Classical Fiqh Tradition • 5th Century AH (11th Century CE)",
        narratorOrDateUr = "کلاسیکی اسلامی فقہ • پانچویں صدی ہجری",
        authenticityOrNoteEn =
          "Established Legal Heritage: Classical jurists formally recognized clear sign gestures of non-speaking and deaf persons in contracts, oaths, and worship.",
        authenticityOrNoteUr =
          "مستند فقہی روایت: فقہائے اسلام نے نہ بول سکنے اور کم سننے والے افراد کے واضح اشاروں کو عبادات و معاملات میں معتبر قرار دیا۔",
        titleEn = "Communication Beyond Spoken Words",
        titleUr = "الفاظ سے ماورا سمجھ اور احترام",
        bodyEn =
          "Across classical Islamic jurisprudence, clear visual signs and gestures of deaf and non-speaking believers were formally recognised as valid expression in contracts, worship, and daily rights.",
        bodyUr =
          "اسلامی فقہ کی کتابوں میں نہ بول سکنے اور کم سننے والے افراد کے واضح اشاروں کو عبادت، معاہدوں اور حقوق میں مکمل قانونی و اخلاقی حیثیت دی گئی۔",
        reflectionEn =
          "Lesson: Every person's communication — spoken, signed, written, or visual — deserves full respect.",
        reflectionUr =
          "سبق: ہر انسان کی بات — چاہے آواز سے ہو، اشارے سے ہو یا تحریر سے — مکمل احترام کی مستحق ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 24,
        type = IslamicContentType.HADITH,
        arabicText = "لَا تَغْضَبْ",
        sourceEn = "Sahih al-Bukhari • Hadith 6116",
        sourceUr = "صحیح بخاری • حدیث 6116",
        narratorOrDateEn = "Narrated by Abu Hurairah (RA)",
        narratorOrDateUr = "راوی: حضرت ابوہریرہؓ",
        authenticityOrNoteEn = "Authenticity: Sahih (Authentic — Sahih al-Bukhari)",
        authenticityOrNoteUr = "درجہ: صحیح (صحیح بخاری)",
        titleEn = "Strength in Calm Self-Control",
        titleUr = "غصے پر قابو اصل طاقت ہے",
        bodyEn =
          "A man asked the Prophet ﷺ for advice. He replied: 'Do not get angry.' When asked repeatedly, he repeated: 'Do not get angry.'",
        bodyUr =
          "ایک شخص نے نبی کریم ﷺ سے نصیحت چاہی تو آپ ﷺ نے فرمایا: 'غصہ نہ کرو۔' بار بار پوچھنے پر بھی یہی نصیحت فرمائی۔",
        reflectionEn =
          "Meaning: Pausing to breathe slowly, drink water, or sit down when tense protects your peace of mind.",
        reflectionUr =
          "مفہوم: تناؤ کے وقت رک کر گہرا سانس لینا، بیٹھ جانا یا پانی پینا آپ کے دل کو سکون دیتا ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 25,
        type = IslamicContentType.QURAN,
        arabicText = "فَاذْكُرُونِي أَذْكُرْكُمْ وَاشْكُرُوا لِي وَلَا تَكْفُرُونِ",
        sourceEn = "Surah Al-Baqarah (2), Verse 152",
        sourceUr = "سورۃ البقرۃ (2)، آیت 152",
        narratorOrDateEn = "Madinan Surah • Standard Uthmani Mushaf",
        narratorOrDateUr = "مدنی سورت • مصحفِ عثمانی",
        authenticityOrNoteEn = "Authentic Quranic Text (Mutawatir)",
        authenticityOrNoteUr = "قرآنِ مجید (متواتر اور قطعی نص)",
        titleEn = "Remember Me, I Will Remember You",
        titleUr = "مجھے یاد رکھو، میں تمہیں یاد رکھوں گا",
        bodyEn = "So remember Me; I will remember you. And be grateful to Me and do not deny Me.",
        bodyUr = "پس تم مجھے یاد کرو، میں تمہیں یاد رکھوں گا، اور میرا شکر ادا کرو۔",
        reflectionEn =
          "Tafsir: Even in quiet moments alone, turning to Allah in remembrance is honoured by the Creator.",
        reflectionUr =
          "تفسیر: تنہائی میں بھی جب آپ اللہ کو یاد کرتے ہیں تو کائنات کا خالق آپ کو یاد فرماتا ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 26,
        type = IslamicContentType.STORY,
        arabicText = "سَيَجْعَلُ اللَّهُ بَعْدَ عُسْرٍ يُسْرًا",
        sourceEn = "Sirah Ibn Hisham & Sahih al-Bukhari (Conquest of Makkah)",
        sourceUr = "سیرت ابن ہشام اور صحیح بخاری (فتحِ مکہ)",
        narratorOrDateEn = "Early Makkah (~614 CE) to Conquest of Makkah (8 AH / 630 CE)",
        narratorOrDateUr = "مکی دور سے فتحِ مکہ (8 ہجری) تک",
        authenticityOrNoteEn =
          "Established Historical Fact: Bilal ibn Rabah (RA) endured severe persecution in Makkah and later gave the Adhan atop the Ka'bah at the Conquest of Makkah.",
        authenticityOrNoteUr =
          "مستند تاریخی حقیقت: حضرت بلالؓ نے مکہ میں سخت صعوبتیں برداشت کیں اور فتحِ مکہ کے موقع پر کعبہ کی چھت سے اذان دی۔",
        titleEn = "Resilience That Outlasted Every Trial",
        titleUr = "مشکلات پر غالب آنے والا صبر",
        bodyEn =
          "After enduring years of intense persecution in Makkah with steadfast faith, Sayyiduna Bilal ibn Rabah (RA) became the beloved first Muezzin and called the Adhan atop the Ka'bah.",
        bodyUr =
          "مکہ میں برسوں کی سخت تکلیفوں میں ثابت قدم رہنے کے بعد حضرت بلالؓ اسلام کے پہلے مؤذن بنے اور فتحِ مکہ پر کعبہ کی چھت سے اذان دی۔",
        reflectionEn =
          "Lesson: Hard seasons do not last forever — steady faith carries you into brighter mornings.",
        reflectionUr =
          "سبق: مشکل وقت ہمیشہ نہیں رہتا — ثابت قدمی آپ کو روشن صبح تک لے جاتی ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 27,
        type = IslamicContentType.HADITH,
        arabicText = "إِنَّ الرِّفْقَ لَا يَكُونُ فِي شَيْءٍ إِلَّا زَانَهُ، وَلَا يُنْزَعُ مِنْ شَيْءٍ إِلَّا شَانَهُ",
        sourceEn = "Sahih Muslim • Hadith 2594",
        sourceUr = "صحیح مسلم • حدیث 2594",
        narratorOrDateEn = "Narrated by Aishah (RA)",
        narratorOrDateUr = "راوی: حضرت عائشہ صدیقہؓ",
        authenticityOrNoteEn = "Authenticity: Sahih (Authentic — Sahih Muslim)",
        authenticityOrNoteUr = "درجہ: صحیح (صحیح مسلم)",
        titleEn = "Gentleness Beautifies Everything",
        titleUr = "نرمی ہر چیز کو خوبصورت بنا دیتی ہے",
        bodyEn =
          "Kindness and gentleness are never found in anything except that they beautify it, and never removed except that they tarnish it.",
        bodyUr =
          "نرمی جس چیز میں بھی آ جائے اسے خوبصورت اور بابرکت بنا دیتی ہے۔",
        reflectionEn =
          "Meaning: Speak gently to yourself on tired days. Self-compassion heals faster than harshness.",
        reflectionUr =
          "مفہوم: تھکن کے دنوں میں اپنے ساتھ بھی نرمی برتیں؛ خود سے نرمی سکون لاتی ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 28,
        type = IslamicContentType.QURAN,
        arabicText = "وَهُوَ مَعَكُمْ أَيْنَ مَا كُنتُمْ",
        sourceEn = "Surah Al-Hadid (57), Verse 4",
        sourceUr = "سورۃ الحدید (57)، آیت 4",
        narratorOrDateEn = "Madinan Surah • Standard Uthmani Mushaf",
        narratorOrDateUr = "مدنی سورت • مصحفِ عثمانی",
        authenticityOrNoteEn = "Authentic Quranic Text (Mutawatir)",
        authenticityOrNoteUr = "قرآنِ مجید (متواتر اور قطعی نص)",
        titleEn = "You Are Never Alone",
        titleUr = "تم جہاں کہیں بھی ہو، وہ تمہارے ساتھ ہے",
        bodyEn = "And He is with you wherever you are.",
        bodyUr = "اور تم جہاں کہیں بھی ہو، اللہ تمہارے ساتھ ہے۔",
        reflectionEn =
          "Tafsir: Allah's knowledge, care, and protective watch surround you everywhere you go.",
        reflectionUr =
          "تفسیر: ہر جگہ اور ہر حال میں اللہ کا علم اور نگہبانی آپ کے ساتھ ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 29,
        type = IslamicContentType.STORY,
        arabicText = "وَاللَّهُ فِي عَوْنِ الْعَبْدِ مَا كَانَ الْعَبْدُ فِي عَوْنِ أَخِيهِ",
        sourceEn = "Medical History • Nuri (Damascus 1154 CE) & Mansuri (Cairo 1284 CE)",
        sourceUr = "تاریخی شفا خانے • نوری (دمشق 1154ء) اور منصوری (قاہرہ 1284ء)",
        narratorOrDateEn = "6th–7th Century AH / 12th–13th Century CE",
        narratorOrDateUr = "چھٹی تا ساتویں صدی ہجری / بارہویں تا تیرہویں صدی عیسوی",
        authenticityOrNoteEn =
          "Established Historical Fact: Well-documented endowment records (waqfiyyah) show tranquil courtyards, running water fountains, and dignified care regardless of background.",
        authenticityOrNoteUr =
          "مستند تاریخی حقیقت: تاریخی وقف ناموں میں پُرسکون صحن، فواروں اور ہر مریض کے لیے احترام بھری نگہداشت کا ثبوت موجود ہے۔",
        titleEn = "Care With Tranquil Courtyards & Respect",
        titleUr = "شفا خانوں میں احترام بھری نگہداشت",
        bodyEn =
          "Historic Muslim care centres (Bimaristans) in Damascus and Cairo featured peaceful courtyards, flowing water fountains, wholesome meals, and equal dignity for every guest.",
        bodyUr =
          "دمشق اور قاہرہ کے تاریخی شفا خانوں میں پُرسکون باغات، بہتے پانی کے فوارے، عمدہ غذا اور ہر شخص کے لیے مکمل عزت کا اہتمام ہوتا تھا۔",
        reflectionEn =
          "Lesson: Caring for your body, environment, and emotional calm is deeply rooted in our heritage.",
        reflectionUr =
          "سبق: جسم، ماحول اور ذہنی سکون کا خیال رکھنا ہماری شاندار روایت کا حصہ ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 30,
        type = IslamicContentType.HADITH,
        arabicText = "مَنْ أَصْبَحَ مِنْكُمْ آمِنًا فِي سِرْبِهِ، مُعَافًى فِي جَسَدِهِ، عِنْدَهُ قُوتُ يَوْمِهِ، فَكَأَنَّمَا حِيزَتْ لَهُ الدُّنْيَا",
        sourceEn = "Jami at-Tirmidhi • Hadith 2346",
        sourceUr = "جامع ترمذی • حدیث 2346",
        narratorOrDateEn = "Narrated by Ubaidullah ibn Mihsan (RA)",
        narratorOrDateUr = "راوی: حضرت عبیداللہ بن محصنؓ",
        authenticityOrNoteEn = "Classification: Graded Hasan Gharib by Imam at-Tirmidhi",
        authenticityOrNoteUr = "درجہ: امام ترمذی نے حسن غریب قرار دیا ہے",
        titleEn = "Today's Peace & Provision Are Treasure",
        titleUr = "آج کا امن اور رزق پوری دنیا کی نعمت ہے",
        bodyEn =
          "Whoever wakes up safe in their home, with well-being in their body, and has their food for today — it is as if the whole world has been gathered for them.",
        bodyUr =
          "جو شخص اس حال میں صبح کرے کہ گھر میں امن ہو، جسم میں عافیت ہو اور آج کا کھانا موجود ہو تو گویا اسے ساری دنیا کی نعمت مل گئی۔",
        reflectionEn =
          "Meaning: Notice today's peace and blessings gently rather than carrying next month's worries.",
        reflectionUr =
          "مفہوم: کل کی فکروں کے بجائے آج کی نعمتوں اور سکون کو محسوس کریں۔",
      ),
      IslamicDailyEntry(
        dayNumber = 31,
        type = IslamicContentType.QURAN,
        arabicText = "حَسْبُنَا اللَّهُ وَنِعْمَ الْوَكِيلُ",
        sourceEn = "Surah Aal-e-Imran (3), Verse 173",
        sourceUr = "سورۃ آل عمران (3)، آیت 173",
        narratorOrDateEn = "Madinan Surah • Standard Uthmani Mushaf",
        narratorOrDateUr = "مدنی سورت • مصحفِ عثمانی",
        authenticityOrNoteEn = "Authentic Quranic Text (Mutawatir)",
        authenticityOrNoteUr = "قرآنِ مجید (متواتر اور قطعی نص)",
        titleEn = "Allah Is Sufficient for Us",
        titleUr = "ہمارے لیے اللہ کافی ہے اور وہ بہترین کارساز ہے",
        bodyEn = "Sufficient for us is Allah, and He is the best Disposer of affairs.",
        bodyUr = "ہمارے لیے اللہ کافی ہے اور وہ بہترین کارساز ہے۔",
        reflectionEn =
          "Tafsir: Place every worry gently in Allah's hands, breathe deeply, and trust His wisdom.",
        reflectionUr =
          "تفسیر: اپنی تمام فکریں اللہ کے سپرد کریں، گہرا سانس لیں اور اس کی حکمت پر بھروسہ رکھیں۔",
      ),
    )

  fun entryForDay(dayOffset: Int): IslamicDailyEntry {
    val index = dayOffset.mod(entries.size)
    return entries[index]
  }
}
