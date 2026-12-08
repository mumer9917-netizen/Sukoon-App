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
        sourceEn = "Surah Ash-Sharh 94:5-6",
        sourceUr = "سورۃ الانشراح 94:5-6",
        titleEn = "Ease Walks Beside Hardship",
        titleUr = "ہر مشکل کے ساتھ آسانی ہے",
        bodyEn = "For indeed, with hardship there is ease. Indeed, with hardship there is ease.",
        bodyUr = "پس بے شک ہر مشکل کے ساتھ آسانی ہے۔ یقیناً ہر مشکل کے ساتھ آسانی ہے۔",
        reflectionEn =
          "Tafsir: In Arabic grammar, 'al-usr' (the hardship) is definite and singular, while 'yusran' (ease) is indefinite and repeated — teaching that one hardship can never defeat two forms of ease.",
        reflectionUr =
          "تفسیر: عربی میں 'العُسر' (مشکل) ایک ہے جبکہ 'یُسراً' (آسانی) کو دو بار لایا گیا ہے، جس کا مطلب ہے کہ ایک تنگی پر اللہ کی طرف سے دو آسانیاں غالب آتی ہیں۔",
      ),
      IslamicDailyEntry(
        dayNumber = 2,
        type = IslamicContentType.STORY,
        arabicText = "لَا يُكَلِّفُ اللَّهُ نَفْسًا إِلَّا وُسْعَهَا",
        sourceEn = "Biography of Abdullah ibn Umm Maktum (RA)",
        sourceUr = "سیرتِ حضرت عبداللہ بن ام مکتومؓ",
        titleEn = "Blindness Never Stopped Leadership",
        titleUr = "بصارت کی محرومی قیادت کی رکاوٹ نہیں بنی",
        bodyEn =
          "Sayyiduna Abdullah ibn Umm Maktum (RA) was blind from birth, yet the Prophet ﷺ appointed him Muezzin of Madinah and left him in charge as Governor of Madinah over thirteen times.",
        bodyUr =
          "حضرت عبداللہ بن ام مکتومؓ پیدائشی نابینا تھے، مگر نبی کریم ﷺ نے انہیں مدینہ کا مؤذن مقرر فرمایا اور تیرہ سے زائد مرتبہ مدینہ کا امیر بنا کر ذمہ داری سونپی۔",
        reflectionEn =
          "Lesson: Physical sight is never the measure of capability. Your heart, sincerity, and steady effort carry immense honour in Islam.",
        reflectionUr =
          "سبق: انسان کی قدر جسمانی آنکھوں سے نہیں بلکہ دل کی روشنی، اخلاص اور محنت سے ہوتی ہے۔ آپ کے اندر بھی بے پناہ صلاحیت موجود ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 3,
        type = IslamicContentType.HADITH,
        arabicText = "إِنَّ اللَّهَ لَا يَنْظُرُ إِلَى صُوَرِكُمْ وَأَمْوَالِكُمْ، وَلَكِنْ يَنْظُرُ إِلَى قُلُوبِكُمْ وَأَعْمَالِكُمْ",
        sourceEn = "Sahih Muslim 2564",
        sourceUr = "صحیح مسلم 2564",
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
        sourceEn = "Surah Ad-Duha 93:5",
        sourceUr = "سورۃ الضحیٰ 93:5",
        titleEn = "Your Lord Will Soon Give Until You Are Pleased",
        titleUr = "عنقریب آپ کا رب اتنا عطا کرے گا کہ آپ راضی ہو جائیں گے",
        bodyEn =
          "And your Lord is going to give you, and you will be satisfied.",
        bodyUr =
          "اور عنقریب آپ کا رب آپ کو اتنا عطا فرمائے گا کہ آپ خوش اور راضی ہو جائیں گے۔",
        reflectionEn =
          "Tafsir: Revealed when silence felt heavy, Surah Ad-Duha reassures the believing heart that Allah never abandons or forgets His servant.",
        reflectionUr =
          "تفسیر: یہ آیت اس وقت نازل ہوئی جب دل اداس تھا — اس میں یقین دلایا گیا ہے کہ اللہ اپنے بندے کو کبھی تنہا یا فراموش نہیں چھوڑتا۔",
      ),
      IslamicDailyEntry(
        dayNumber = 5,
        type = IslamicContentType.STORY,
        arabicText = "لَيْسَ عَلَى الْأَعْرَجِ حَرَجٌ",
        sourceEn = "Story of Amr ibn al-Jamuh (RA) • Surah An-Nur 24:61",
        sourceUr = "واقعہ حضرت عمرو بن الجموحؓ • سورۃ النور 24:61",
        titleEn = "Honouring Courage Beyond Physical Limits",
        titleUr = "جسمانی معذوری کے باوجود غیر معمولی عزم",
        bodyEn =
          "Sayyiduna Amr ibn al-Jamuh (RA) had a severe limp. Though excused by the Quran from physical hardship, his passion and courage became a timeless symbol of love and determination.",
        bodyUr =
          "حضرت عمرو بن الجموحؓ شدید لنگڑے پن کا شکار تھے۔ قرآن نے انہیں مشقت سے معذور قرار دیا تھا، مگر ان کے عزم اور محبت نے تاریخ میں ایک روشن مثال قائم کی۔",
        reflectionEn =
          "Lesson: Islam honours both your valid limits and your high spirit — rest when needed, and dream boldly without shame.",
        reflectionUr =
          "سبق: اسلام آپ کی جسمانی حدود کا احترام بھی کرتا ہے اور آپ کے بلند حوصلے کی قدر بھی فرماتا ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 6,
        type = IslamicContentType.HADITH,
        arabicText = "مَا يُصِيبُ الْمُسْلِمَ مِنْ نَصَبٍ وَلَا وَصَبٍ وَلَا هَمٍّ وَلَا حُزْنٍ... إِلَّا كَفَّرَ اللَّهُ بِهَا مِنْ خَطَايَاهُ",
        sourceEn = "Sahih al-Bukhari 5641",
        sourceUr = "صحیح بخاری 5641",
        titleEn = "Every Quiet Ache Has Spiritual Value",
        titleUr = "ہر تھکاوٹ اور تکلیف پر اجر و درجات",
        bodyEn =
          "No fatigue, illness, worry, sorrow, harm, or distress befalls a believer — even the prick of a thorn — except that Allah expiates sins and elevates them through it.",
        bodyUr =
          "مومن کو جو بھی تھکاوٹ، بیماری، فکر، غم یا تکلیف پہنچتی ہے — یہاں تک کہ کانٹا بھی چبھے — تو اللہ اس کے بدلے گناہ مٹا کر درجات بلند فرماتا ہے۔",
        reflectionEn =
          "Meaning: Not a single difficult hour you endure quietly goes unnoticed by Allah.",
        reflectionUr =
          "مفہوم: آپ کی خاموش برداشت کا ایک لمحہ بھی اللہ کے ہاں ضائع نہیں جاتا۔",
      ),
      IslamicDailyEntry(
        dayNumber = 7,
        type = IslamicContentType.QURAN,
        arabicText = "أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ",
        sourceEn = "Surah Ar-Ra'd 13:28",
        sourceUr = "سورۃ الرعد 13:28",
        titleEn = "Hearts Find Tranquility in Remembrance",
        titleUr = "دلوں کا اطمینان اللہ کی یاد میں ہے",
        bodyEn = "Unquestionably, by the remembrance of Allah hearts are assured.",
        bodyUr = "خبردار! بے شک اللہ کے ذکر ہی سے دلوں کو اصل اطمینان نصیب ہوتا ہے۔",
        reflectionEn =
          "Tafsir: Even when external circumstances take time to heal, a calm breath paired with Dhikr anchors the heart in peace.",
        reflectionUr =
          "تفسیر: جب حالات بدلنے میں وقت لگے تب بھی پرسکون سانس اور اللہ کا ذکر دل کو فوراً قرار بخش دیتا ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 8,
        type = IslamicContentType.STORY,
        arabicText = "كَانَ فِي خِدْمَةِ أَهْلِهِ",
        sourceEn = "Prophetic Example • Sahih al-Bukhari 676",
        sourceUr = "اسوۂ حسنہ ﷺ • صحیح بخاری 676",
        titleEn = "Service & Gentleness Toward Every Person",
        titleUr = "کمزور اور ضرورت مند افراد کی خود خدمت",
        bodyEn =
          "The Prophet Muhammad ﷺ would personally walk slowly beside older, frail, or differently-abled residents of Madinah, listening patiently until every concern was heard.",
        bodyUr =
          "نبی کریم ﷺ مدینہ کے ضعیف، بیمار اور معذور افراد کے ساتھ خود آہستہ چلتے، ان کی پوری بات توجہ سے سنتے اور ان کی حاجت پوری فرماتے۔",
        reflectionEn =
          "Lesson: You deserve patience, respect, and unhurried care in your daily life.",
        reflectionUr =
          "سبق: آپ مکمل عزت، محبت اور سکون سے سنے جانے کے حقدار ہیں۔",
      ),
      IslamicDailyEntry(
        dayNumber = 9,
        type = IslamicContentType.HADITH,
        arabicText = "عَجَبًا لِأَمْرِ الْمُؤْمِنِ، إِنَّ أَمْرَهُ كُلَّهُ خَيْرٌ",
        sourceEn = "Sahih Muslim 2999",
        sourceUr = "صحیح مسلم 2999",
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
        arabicText = "إِنَّ اللَّهَ مَعَ الصَّابِرِينَ",
        sourceEn = "Surah Al-Baqarah 2:153",
        sourceUr = "سورۃ البقرۃ 2:153",
        titleEn = "Allah Is With the Patient",
        titleUr = "بے شک اللہ صبر کرنے والوں کے ساتھ ہے",
        bodyEn =
          "O you who believe, seek help through patience and prayer. Indeed, Allah is with the patient.",
        bodyUr =
          "اے ایمان والو! صبر اور نماز کے ذریعے مدد طلب کرو۔ بے شک اللہ صبر کرنے والوں کے ساتھ ہے۔",
        reflectionEn =
          "Tafsir: Allah does not merely promise reward to the patient — He promises His special nearness and company.",
        reflectionUr =
          "تفسیر: اللہ صبر کرنے والوں کو صرف اجر ہی نہیں بلکہ اپنی خاص معیت اور قرب عطا فرماتا ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 11,
        type = IslamicContentType.STORY,
        arabicText = "إِنَّ أَكْرَمَكُمْ عِندَ اللَّهِ أَتْقَاكُمْ",
        sourceEn = "Story of Julaybib (RA) • Sahih Muslim 2472",
        sourceUr = "واقعہ حضرت جلیبیبؓ • صحیح مسلم 2472",
        titleEn = "Dignity When Others Overlook You",
        titleUr = "جب دنیا نظر انداز کرے تو رب عزت دیتا ہے",
        bodyEn =
          "Sayyiduna Julaybib (RA) had a physical appearance others overlooked, yet the Prophet ﷺ held him close, praised him personally, and declared: 'He is from me and I am from him.'",
        bodyUr =
          "حضرت جلیبیبؓ کو لوگ ظاہری حیثیت کی وجہ سے نظر انداز کرتے تھے، مگر نبی کریم ﷺ نے انہیں گلے لگا کر فرمایا: 'یہ مجھ سے ہے اور میں اس سے ہوں۔'",
        reflectionEn =
          "Lesson: Never measure your value by worldly standards. True dignity comes from character and faith.",
        reflectionUr =
          "سبق: اپنی قدر دنیا کے پیمانوں سے نہ ماپیں؛ اصل عزت کردار، دل اور ایمان سے ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 12,
        type = IslamicContentType.HADITH,
        arabicText = "يَسِّرُوا وَلَا تُعَسِّرُوا، وَبَشِّرُوا وَلَا تُنَفِّرُوا",
        sourceEn = "Sahih al-Bukhari 69",
        sourceUr = "صحیح بخاری 69",
        titleEn = "Make Things Easy & Give Glad Tidings",
        titleUr = "آسانی پیدا کرو اور خوشخبری سناؤ",
        bodyEn =
          "Make things easy and do not make them difficult; give glad tidings and do not drive people away.",
        bodyUr =
          "آسانیاں پیدا کرو اور مشکل میں نہ ڈالو، خوشخبری دو اور نفرت نہ پھیلاؤ۔",
        reflectionEn =
          "Meaning: Be gentle with yourself too! Small, manageable daily steps honour the Prophetic spirit of ease.",
        reflectionUr =
          "مفہوم: اپنے ساتھ بھی نرمی برتیں؛ چھوٹے اور آسان قدم اٹھانا سنت کے مطابق ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 13,
        type = IslamicContentType.QURAN,
        arabicText = "رَبِّ اشْرَحْ لِي صَدْرِي ۝ وَيَسِّرْ لِي أَمْرِي",
        sourceEn = "Surah Taha 20:25-26",
        sourceUr = "سورۃ طٰہٰ 20:25-26",
        titleEn = "Prophet Musa's Dua for Ease & Clarity",
        titleUr = "حضرت موسیٰؑ کی شرحِ صدر اور آسانی کی دعا",
        bodyEn = "My Lord, expand for me my chest and ease for me my task.",
        bodyUr = "اے میرے رب! میرا سینہ کھول دے اور میرا کام میرے لیے آسان فرما دے۔",
        reflectionEn =
          "Tafsir: When Prophet Musa (AS) faced a speech difficulty and a huge mission, he began with this heartfelt dua — asking for calm confidence and ease.",
        reflectionUr =
          "تفسیر: حضرت موسیٰؑ نے بولنے میں دشواری کے وقت یہ دعا مانگی تھی — دل کا اطمینان اور کام کی آسانی طلب کرنا کامیابی کی کنجی ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 14,
        type = IslamicContentType.STORY,
        arabicText = "خَيْرُ النَّاسِ أَنْفَعُهُمْ لِلنَّاسِ",
        sourceEn = "History of Umar ibn al-Khattab (RA)",
        sourceUr = "سیرتِ حضرت عمر فاروقؓ",
        titleEn = "Compassion for a Blind Elderly Woman",
        titleUr = "نابینا بزرگ خاتون کی خاموش خدمت",
        bodyEn =
          "Every dawn in Madinah, Khalifa Umar (RA) quietly visited a blind elderly woman's home to sweep, bring water, and prepare food so she felt cared for with full dignity.",
        bodyUr =
          "حضرت عمرؓ روزانہ صبح ایک نابینا بزرگ خاتون کے گھر جا کر خاموشی سے صفائی کرتے، پانی لاتے اور کھانا تیار کر کے رکھ دیتے تھے۔",
        reflectionEn =
          "Lesson: Accessible support and community care are sacred traditions in Islamic history.",
        reflectionUr =
          "سبق: خاص افراد کا خیال رکھنا اور ان کی عزتِ نفس بحال رکھنا اسلامی تاریخ کا سنہرا اصول ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 15,
        type = IslamicContentType.HADITH,
        arabicText = "أَحَبُّ الْأَعْمَالِ إِلَى اللَّهِ أَدْوَمُهَا وَإِنْ قَلَّ",
        sourceEn = "Sahih al-Bukhari 6464",
        sourceUr = "صحیح بخاری 6464",
        titleEn = "Small Consistent Steps Are Most Beloved",
        titleUr = "تھوڑا مگر مستقل عمل اللہ کو سب سے زیادہ پسند ہے",
        bodyEn =
          "The most beloved of deeds to Allah are those that are most consistent, even if they are small.",
        bodyUr =
          "اللہ کے نزدیک سب سے پسندیدہ عمل وہ ہے جو ہمیشہ کیا جائے، چاہے وہ مقدار میں تھوڑا ہی کیوں نہ ہو۔",
        reflectionEn =
          "Meaning: Drinking one glass of water, stretching for 3 minutes, or writing one calm line daily builds lasting strength.",
        reflectionUr =
          "مفہوم: روزانہ پانی کا ایک گلاس، چند منٹ کی ہلکی ورزش یا ڈائری کی ایک سطر مستقل عادت بن کر بڑی طاقت بنتی ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 16,
        type = IslamicContentType.QURAN,
        arabicText = "وَرَحْمَتِي وَسِعَتْ كُلَّ شَيْءٍ",
        sourceEn = "Surah Al-A'raf 7:156",
        sourceUr = "سورۃ الاعراف 7:156",
        titleEn = "His Mercy Encompasses Everything",
        titleUr = "میری رحمت ہر چیز پر حاوی ہے",
        bodyEn = "My mercy encompasses all things.",
        bodyUr = "اور میری رحمت ہر چیز کو گھیرے ہوئے ہے۔",
        reflectionEn =
          "Tafsir: Whenever you feel discouraged, remember that you are surrounded by the limitless mercy of Ar-Rahman.",
        reflectionUr =
          "تفسیر: جب بھی دل بوجھل ہو، یاد رکھیں کہ آپ رحمٰن کی لامحدود رحمت کے سائے میں ہیں۔",
      ),
      IslamicDailyEntry(
        dayNumber = 17,
        type = IslamicContentType.STORY,
        arabicText = "إِنَّا وَجَدْنَاهُ صَابِرًا ۚ نِّعْمَ الْعَبْدُ",
        sourceEn = "Story of Prophet Ayyub (AS) • Surah Sad 38:44",
        sourceUr = "قصۂ حضرت ایوبؑ • سورۃ ص 38:44",
        titleEn = "Prophet Ayyub's Gentle Endurance",
        titleUr = "حضرت ایوبؑ کا صبر اور شفا کی امید",
        bodyEn =
          "Through years of physical illness, Prophet Ayyub (AS) never lost his gentleness or hope, turning to Allah with humility until complete renewal and cool water restored him.",
        bodyUr =
          "برسوں کی طویل بیماری کے باوجود حضرت ایوبؑ نے صبر، نرمی اور اللہ سے امید نہیں چھوڑی، یہاں تک کہ ٹھنڈے پانی اور شفا سے ان کا حال بدل گیا۔",
        reflectionEn =
          "Lesson: Asking Allah gently for comfort while resting is itself an act of faith.",
        reflectionUr =
          "سبق: تکلیف کے وقت رب سے نرمی سے راحت مانگنا اور صبر کرنا اعلیٰ ایمان کی علامت ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 18,
        type = IslamicContentType.HADITH,
        arabicText = "تَبَسُّمُكَ فِي وَجْهِ أَخِيكَ لَكَ صَدَقَةٌ",
        sourceEn = "Jami at-Tirmidhi 1956",
        sourceUr = "جامع ترمذی 1956",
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
        arabicText = "لَا تَقْنَطُوا مِن رَّحْمَةِ اللَّهِ",
        sourceEn = "Surah Az-Zumar 39:53",
        sourceUr = "سورۃ الزمر 39:53",
        titleEn = "Never Despair of Allah's Mercy",
        titleUr = "اللہ کی رحمت سے ہرگز مایوس نہ ہوں",
        bodyEn = "Do not despair of the mercy of Allah.",
        bodyUr = "اللہ کی رحمت سے ہرگز ناامید نہ ہو جاؤ۔",
        reflectionEn =
          "Tafsir: Tomorrow is unwritten and open to Allah's kindness. Keep a small flame of hope alive today.",
        reflectionUr =
          "تفسیر: آنے والا کل اللہ کی رحمت سے روشن ہو سکتا ہے۔ آج امید کی کرن تھامے رکھیں۔",
      ),
      IslamicDailyEntry(
        dayNumber = 20,
        type = IslamicContentType.STORY,
        arabicText = "رَبِّ إِنِّي لِمَا أَنزَلْتَ إِلَيَّ مِنْ خَيْرٍ فَقِيرٌ",
        sourceEn = "Story of Mu'adh ibn Jabal (RA)",
        sourceUr = "سیرتِ حضرت معاذ بن جبلؓ",
        titleEn = "A Quiet Limp, A Towering Scholar",
        titleUr = "محدود چال مگر علم و حکمت کا مینار",
        bodyEn =
          "Sayyiduna Mu'adh ibn Jabal (RA) walked with a noticeable limp, yet he became one of the greatest teachers and jurists in Islam, sent by the Prophet ﷺ to guide an entire region.",
        bodyUr =
          "حضرت معاذ بن جبلؓ چلنے میں معذور تھے، مگر علم، حکمت اور اخلاق میں اتنے بلند ہوئے کہ نبی کریم ﷺ نے انہیں یمن کا معلم و قاضی بنا کر بھیجا۔",
        reflectionEn =
          "Lesson: Mobility challenges never diminish mental brilliance, wisdom, or purpose.",
        reflectionUr =
          "سبق: چلنے پھرنے کی دشواری کبھی عقل، علم اور مقصدِ حیات کو کم نہیں کرتی۔",
      ),
      IslamicDailyEntry(
        dayNumber = 21,
        type = IslamicContentType.HADITH,
        arabicText = "ابْغُونِي الضُّعَفَاءَ، فَإِنَّمَا تُرْزَقُونَ وَتُنْصَرُونَ بِضُعَفَائِكُمْ",
        sourceEn = "Sunan Abi Dawud 2594",
        sourceUr = "سنن ابی داؤد 2594",
        titleEn = "Barakah Comes Through Vulnerable Souls",
        titleUr = "کمزور اور خاص افراد کے طفیل رزق و مدد ملتی ہے",
        bodyEn =
          "Seek me among the vulnerable and weak, for you are only provided for and granted victory because of them.",
        bodyUr =
          "مجھے کمزور اور حاجت مند لوگوں میں تلاش کرو، کیونکہ تمہیں رزق اور مدد انہی کے سبب عطا کی جاتی ہے۔",
        reflectionEn =
          "Meaning: Special persons are a source of mercy and Barakah for their entire home and society.",
        reflectionUr =
          "مفہوم: خاص افراد اپنے گھر اور معاشرے کے لیے رحمت اور برکت کا باعث ہوتے ہیں۔",
      ),
      IslamicDailyEntry(
        dayNumber = 22,
        type = IslamicContentType.QURAN,
        arabicText = "لَئِن شَكَرْتُمْ لَأَزِيدَنَّكُمْ",
        sourceEn = "Surah Ibrahim 14:7",
        sourceUr = "سورۃ ابراہیم 14:7",
        titleEn = "Gratitude Multiplies Peace",
        titleUr = "شکر گزاری نعمتوں کو بڑھا دیتی ہے",
        bodyEn = "If you are grateful, I will surely increase you.",
        bodyUr = "اگر تم شکر ادا کرو گے تو میں تمہیں اور زیادہ عطا کروں گا۔",
        reflectionEn =
          "Tafsir: Noticing three small comforts today — cool water, a gentle breath, a family voice — opens doors of inner peace.",
        reflectionUr =
          "تفسیر: آج کی چھوٹی نعمتوں — پانی، سانس اور اپنوں کی محبت — پر شکر دل کو وسیع کر دیتا ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 23,
        type = IslamicContentType.STORY,
        arabicText = "سَلَامٌ قَوْلًا مِّن رَّبٍّ رَّحِيمٍ",
        sourceEn = "Story of the Deaf & Mute Companion",
        sourceUr = "اشاروں کی زبان اور نبی ﷺ کی شفقت",
        titleEn = "Communication Beyond Spoken Words",
        titleUr = "الفاظ سے ماورا محبت اور سمجھ",
        bodyEn =
          "In the Prophetic era and early Islamic jurists' tradition (like Imam Sarakhsi), visual signs and gestures of non-speaking and deaf believers were honoured equally in worship, contracts, and dignity.",
        bodyUr =
          "عہدِ نبوی اور اسلامی فقہ میں نہ بول سکنے یا کم سننے والے افراد کے اشاروں کو عبادت، معاملات اور عزت میں مکمل قبولیت اور اہمیت دی گئی۔",
        reflectionEn =
          "Lesson: Every person's voice — spoken, signed, written, or visual — deserves to be understood.",
        reflectionUr =
          "سبق: ہر انسان کی بات — چاہے آواز سے ہو، اشارے سے ہو یا تحریر سے — مکمل احترام کی مستحق ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 24,
        type = IslamicContentType.HADITH,
        arabicText = "لَا تَغْضَبْ",
        sourceEn = "Sahih al-Bukhari 6116",
        sourceUr = "صحیح بخاری 6116",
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
        arabicText = "فَاذْكُرُونِي أَذْكُرْكُمْ",
        sourceEn = "Surah Al-Baqarah 2:152",
        sourceUr = "سورۃ البقرۃ 2:152",
        titleEn = "Remember Me, I Will Remember You",
        titleUr = "مجھے یاد رکھو، میں تمہیں یاد رکھوں گا",
        bodyEn = "So remember Me; I will remember you. And be grateful to Me.",
        bodyUr = "پس تم مجھے یاد کرو، میں تمہیں یاد رکھوں گا، اور میرا شکر ادا کرو۔",
        reflectionEn =
          "Tafsir: No matter how quiet your room feels, when you whisper SubhanAllah or Alhamdulillah, the Creator of the universe honours your remembrance.",
        reflectionUr =
          "تفسیر: تنہائی میں بھی جب آپ سبحان اللہ یا الحمدللہ کہتے ہیں تو کائنات کا خالق آپ کو یاد فرماتا ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 26,
        type = IslamicContentType.STORY,
        arabicText = "سَيَجْعَلُ اللَّهُ بَعْدَ عُسْرٍ يُسْرًا",
        sourceEn = "Story of Bilal ibn Rabah (RA)",
        sourceUr = "سیرتِ حضرت بلال بن رباحؓ",
        titleEn = "Resilience That Outlasted Every Trial",
        titleUr = "مشکلات پر غالب آنے والا صبر",
        bodyEn =
          "Enduring severe hardship with steadfast faith ('Ahad, Ahad'), Sayyiduna Bilal (RA) rose to become the beloved caller to prayer atop the Ka'bah.",
        bodyUr =
          "شدید تکلیفوں میں 'احد احد' کہہ کر ثابت قدم رہنے والے حضرت بلالؓ کو کعبہ کی چھت پر اذان دینے کا شرف عطا ہوا۔",
        reflectionEn =
          "Lesson: Hard seasons do not last forever — steady faith carries you into brighter mornings.",
        reflectionUr =
          "سبق: مشکل وقت ہمیشہ نہیں رہتا — ثابت قدمی آپ کو روشن صبح تک لے جاتی ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 27,
        type = IslamicContentType.HADITH,
        arabicText = "إِنَّ الرِّفْقَ لَا يَكُونُ فِي شَيْءٍ إِلَّا زَانَهُ",
        sourceEn = "Sahih Muslim 2594",
        sourceUr = "صحیح مسلم 2594",
        titleEn = "Gentleness Beautifies Everything",
        titleUr = "نرمی ہر چیز کو خوبصورت بنا دیتی ہے",
        bodyEn =
          "Kindness and gentleness are never found in anything except that they beautify it.",
        bodyUr =
          "نرمی جس چیز میں بھی آ جائے اسے خوبصورت اور بابرکت بنا دیتی ہے۔",
        reflectionEn =
          "Meaning: Speak gently to yourself on tired days. Self-compassion heals faster than harshness.",
        reflectionUr =
          "مفہوم: تھکن کے دنوں میں اپنے ساتھ بھی نرمی سے پیش آئیں؛ خود سے نرمی سکون لاتی ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 28,
        type = IslamicContentType.QURAN,
        arabicText = "وَهُوَ مَعَكُمْ أَيْنَ مَا كُنتُمْ",
        sourceEn = "Surah Al-Hadid 57:4",
        sourceUr = "سورۃ الحدید 57:4",
        titleEn = "You Are Never Alone",
        titleUr = "تم جہاں کہیں بھی ہو، وہ تمہارے ساتھ ہے",
        bodyEn = "And He is with you wherever you are.",
        bodyUr = "اور تم جہاں کہیں بھی ہو، اللہ تمہارے ساتھ ہے۔",
        reflectionEn =
          "Tafsir: Allah's knowledge, care, and protective watch surround you in every home, clinic, or quiet evening.",
        reflectionUr =
          "تفسیر: ہر جگہ اور ہر حال میں اللہ کی نگہبانی اور رحمت آپ کے ساتھ ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 29,
        type = IslamicContentType.STORY,
        arabicText = "وَاللَّهُ يُحِبُّ الصَّابِرِينَ",
        sourceEn = "Early Muslim Hospitals (Bimaristans)",
        sourceUr = "اسلامی تاریخ کے شفا خانے اور ہمدردی",
        titleEn = "Care With Music of Flowing Water & Respect",
        titleUr = "بیماروں اور خاص افراد کے لیے احترام بھری نگہداشت",
        bodyEn =
          "Historic Muslim care centres in Baghdad, Cairo, and Damascus featured courtyards with gentle fountains, peaceful gardens, wholesome food, and full dignity for every guest.",
        bodyUr =
          "بغداد، قاہرہ اور دمشق کے تاریخی شفا خانوں میں پُرسکون باغات، بہتے پانی کے فوارے، عمدہ غذا اور ہر شخص کے لیے مکمل عزت کا اہتمام ہوتا تھا۔",
        reflectionEn =
          "Lesson: Caring for your body, environment, and emotional calm has always been honoured in our heritage.",
        reflectionUr =
          "سبق: جسم، ماحول اور ذہنی سکون کا خیال رکھنا ہماری شاندار روایت کا حصہ ہے۔",
      ),
      IslamicDailyEntry(
        dayNumber = 30,
        type = IslamicContentType.HADITH,
        arabicText = "مَنْ أَصْبَحَ مِنْكُمْ آمِنًا فِي سِرْبِهِ، مُعَافًى فِي جَسَدِهِ، عِنْدَهُ قُوتُ يَوْمِهِ، فَكَأَنَّمَا حِيزَتْ لَهُ الدُّنْيَا",
        sourceEn = "Jami at-Tirmidhi 2346",
        sourceUr = "جامع ترمذی 2346",
        titleEn = "Today's Peace & Provision Are Treasure",
        titleUr = "آج کا امن اور رزق پوری دنیا کی نعمت ہے",
        bodyEn =
          "Whoever wakes up safe in their home, with comfort in their body, and has their food for today — it is as if the whole world has been gathered for them.",
        bodyUr =
          "جو شخص اس حال میں صبح کرے کہ گھر میں امن ہو، جسم میں راحت ہو اور آج کا کھانا موجود ہو تو گویا اسے ساری دنیا کی نعمت مل گئی۔",
        reflectionEn =
          "Meaning: Focus calmly on today's blessings rather than carrying next month's worries.",
        reflectionUr =
          "مفہوم: کل کی فکروں کے بجائے آج کی نعمتوں اور سکون کو محسوس کریں۔",
      ),
      IslamicDailyEntry(
        dayNumber = 31,
        type = IslamicContentType.QURAN,
        arabicText = "حَسْبُنَا اللَّهُ وَنِعْمَ الْوَكِيلُ",
        sourceEn = "Surah Aal-e-Imran 3:173",
        sourceUr = "سورۃ آل عمران 3:173",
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
