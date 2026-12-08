package com.example.data.content

data class SunnahBarakahTip(
  val id: String,
  val titleEn: String,
  val titleUr: String,
  val bodyEn: String,
  val bodyUr: String,
)

data class NutrientInfo(
  val id: String,
  val nameEn: String,
  val nameUr: String,
  val roleEn: String,
  val roleUr: String,
  val sourcesEn: String,
  val sourcesUr: String,
)

data class BmiChartRow(
  val heightCm: Int,
  val idealRangeKg: String,
)

object NutritionAndBmiCatalog {

  val sunnahTips: List<SunnahBarakahTip> =
    listOf(
      SunnahBarakahTip(
        id = "barakah_bismillah",
        titleEn = "Begin With Bismillah & Calm Focus",
        titleUr = "بسم اللہ اور اطمینان سے کھانے کی شروعات",
        bodyEn =
          "Eating calmly while seated and chewing slowly supports digestion and brings gratitude (Shukr) and Barakah to simple home meals.",
        bodyUr =
          "بیٹھ کر، بسم اللہ پڑھ کر اور آہستہ چبا کر کھانا ہاضمے کو بہتر بناتا ہے اور سادہ گھر کے کھانے میں برکت اور شکر پیدا کرتا ہے۔",
      ),
      SunnahBarakahTip(
        id = "barakah_dates_milk",
        titleEn = "Dates, Milk & Wholesome Grains",
        titleUr = "کھجور، دودھ اور سادہ اناج کی غذائیت",
        bodyEn =
          "Simple natural foods like 2–3 dates, warm milk, oats (Daliya), and seasonal fruit offer gentle energy without heavy processed sugar.",
        bodyUr =
          "کھجور، نیم گرم دودھ، جو کا دلیہ اور موسمی پھل جسم کو متوازن توانائی دیتے ہیں اور سستی سے بچاتے ہیں۔",
      ),
      SunnahBarakahTip(
        id = "barakah_hydration",
        titleEn = "Three Sips of Clean Water",
        titleUr = "پانی بیٹھ کر تین سانسوں میں پینا",
        bodyEn =
          "Drinking clean water seated in calm sips keeps joints, digestion, and mental clarity refreshed throughout the day.",
        bodyUr =
          "بیٹھ کر تین سانسوں میں صاف پانی پینا جسم میں نمی، ذہنی تازگی اور جوڑوں کے آرام میں مددگار ہے۔",
      ),
      SunnahBarakahTip(
        id = "barakah_moderation",
        titleEn = "Moderation: One-Third Food, Water & Air",
        titleUr = "میانہ روی: ایک تہائی غذا، پانی اور سانس",
        bodyEn =
          "Leaving a little comfortable space in the stomach helps prevent heaviness and keeps energy steady for daily routine and worship.",
        bodyUr =
          "بھوک سے تھوڑا کم کھانا اور میانہ روی رکھنا پیٹ کو ہلکا رکھتا ہے اور دن بھر چستی برقرار رکھتا ہے۔",
      ),
    )

  val nutrientGroups: List<NutrientInfo> =
    listOf(
      NutrientInfo(
        id = "nut_protein",
        nameEn = "Protein",
        nameUr = "پروٹین",
        roleEn = "Helps maintain muscle strength, tissue repair, and steady recovery.",
        roleUr = "پٹھوں کی مضبوطی، جسم کی مرمت اور روزمرہ طاقت برقرار رکھنے میں مدد دیتا ہے۔",
        sourcesEn = "Lentils (Daal), chickpeas, eggs, yogurt, milk, chicken, fish, nuts.",
        sourcesUr = "دالیں، چنے، انڈے، دہی، دودھ، مرغی، مچھلی اور خشک میوہ جات۔",
      ),
      NutrientInfo(
        id = "nut_carbs",
        nameEn = "Carbohydrates",
        nameUr = "کاربوہائیڈریٹس",
        roleEn = "Primary source of steady daily energy for the brain and body.",
        roleUr = "دماغ اور جسم کو دن بھر کام کرنے کے لیے بنیادی توانائی فراہم کرتے ہیں۔",
        sourcesEn = "Whole-wheat roti, brown rice, oats (Daliya), potatoes, bananas.",
        sourcesUr = "گندم کی روٹی، چاول، جو کا دلیہ، آلو اور کیلا۔",
      ),
      NutrientInfo(
        id = "nut_vitamins",
        nameEn = "Vitamins",
        nameUr = "وٹامنز",
        roleEn = "Support immunity, skin vitality, vision, nerves, and daily mood balance.",
        roleUr = "قوتِ مدافعت، بینائی، اعصاب، جلد اور روزمرہ تازگی کے لیے ضروری ہیں۔",
        sourcesEn = "Citrus fruits, guava, spinach, carrots, tomatoes, morning sunlight.",
        sourcesUr = "مالٹا، امرود، پالک، گاجر، ٹماٹر اور صبح کی ہلکی دھوپ۔",
      ),
      NutrientInfo(
        id = "nut_micro",
        nameEn = "Micronutrients & Minerals",
        nameUr = "مائیکرونیوٹرینٹس اور معدنیات",
        roleEn = "Essential trace nutrients (Iron, Calcium, Zinc, Potassium) for bones and blood health.",
        roleUr = "ہڈیوں، خون اور دل کے توازن کے لیے آئرن، کیلشیم، زنک اور پوٹاشیم نہایت اہم ہیں۔",
        sourcesEn = "Milk/lassi, sesame seeds, dates, leafy greens, bananas, beans.",
        sourcesUr = "دودھ، لسی، تل، کھجور، ہری سبزیاں، کیلا اور لوبیا۔",
      ),
      NutrientInfo(
        id = "nut_fats_fiber",
        nameEn = "Healthy Fats & Fiber",
        nameUr = "صحت مند چکنائی اور فائبر",
        roleEn = "Supports gentle digestion, brain focus, and warm joint comfort.",
        roleUr = "ہاضمے کی آسانی، ذہنی یکسوئی اور جوڑوں کی نرمی میں مددگار ہیں۔",
        sourcesEn = "Olive oil, almonds, walnuts, chia/flax seeds, whole vegetables, cucumber.",
        sourcesUr = "زیتون کا تیل، بادام، اخروٹ، تخم ملنگا، تازہ سبزیاں اور کھیرا۔",
      ),
    )

  val bmiGuideEn =
    "Body Mass Index (BMI) is a simple general-wellness ratio calculated from your height and weight: BMI = Weight (kg) ÷ [Height (m)]². It helps you observe broad weight balance trends over time (not a medical diagnosis; muscle mass and personal conditions vary)."
  val bmiGuideUr =
    "باڈی ماس انڈیکس (BMI) قد اور وزن کے تناسب کو دیکھنے کا ایک سادہ پیمانہ ہے: BMI = وزن (کلوگرام) ÷ [قد (میٹر)]²۔ یہ صرف ایک عمومی رہنمائی ہے (طبی تشخیص نہیں؛ ہر شخص کی جسمانی ساخت مختلف ہوتی ہے)۔"

  val internationalBmiChart: List<BmiChartRow> =
    listOf(
      BmiChartRow(150, "42 – 56 kg"),
      BmiChartRow(155, "45 – 60 kg"),
      BmiChartRow(160, "47 – 64 kg"),
      BmiChartRow(165, "50 – 68 kg"),
      BmiChartRow(170, "54 – 72 kg"),
      BmiChartRow(175, "57 – 76 kg"),
      BmiChartRow(180, "60 – 81 kg"),
      BmiChartRow(185, "63 – 85 kg"),
    )

  fun calculateBmi(weightKg: Float, heightCm: Float): Float? {
    if (weightKg <= 10f || heightCm <= 50f) return null
    val heightM = heightCm / 100f
    return weightKg / (heightM * heightM)
  }

  fun bmiCategoryLabel(bmi: Float, isUrdu: Boolean): String =
    when {
      bmi < 18.5f -> if (isUrdu) "کم وزن (18.5 سے کم)" else "Underweight (< 18.5)"
      bmi < 25.0f -> if (isUrdu) "متوازن وزن (18.5 تا 24.9)" else "Healthy Range (18.5 – 24.9)"
      bmi < 30.0f -> if (isUrdu) "زیادہ وزن (25.0 تا 29.9)" else "Overweight (25.0 – 29.9)"
      else -> if (isUrdu) "اضافی وزن (30.0 یا زائد)" else "Elevated Range (30.0+)"
    }
}
