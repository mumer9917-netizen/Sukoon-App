package com.example.data.content

data class BalancedNutritionTip(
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

  val healthyEatingTips: List<BalancedNutritionTip> =
    listOf(
      BalancedNutritionTip(
        id = "nut_tip_seated",
        titleEn = "Unhurried, Seated Meals",
        titleUr = "اطمینان سے بیٹھ کر کھانا",
        bodyEn =
          "Sitting comfortably and chewing slowly aids natural digestion and helps you notice when your body feels gently satisfied.",
        bodyUr =
          "آرام سے بیٹھ کر اور آہستہ چبا کر کھانا ہاضمے کو بہتر بناتا ہے اور جسم کو متوازن توانائی دیتا ہے۔",
      ),
      BalancedNutritionTip(
        id = "nut_tip_wholesome",
        titleEn = "Wholesome Everyday Foods",
        titleUr = "سادہ اور متوازن روزمرہ غذا",
        bodyEn =
          "Simple home staples like whole-wheat roti, lentils, warm milk, dates, oats (Daliya), and seasonal fruit give steady energy without heavy refined sugar.",
        bodyUr =
          "گندم کی روٹی، دالیں، دودھ، کھجور، جو کا دلیہ اور موسمی پھل جسم کو سستی کے بغیر متوازن توانائی فراہم کرتے ہیں۔",
      ),
      BalancedNutritionTip(
        id = "nut_tip_hydration",
        titleEn = "Steady Hydration Rhythm",
        titleUr = "دن بھر وقفے وقفے سے پانی",
        bodyEn =
          "Taking small, steady sips of clean water throughout the morning and afternoon supports joints, digestion, and mental alertness.",
        bodyUr =
          "صبح سے شام تک وقفے وقفے سے صاف پانی پینا جوڑوں کے آرام، ہاضمے اور ذہنی تازگی میں مددگار ہے۔",
      ),
      BalancedNutritionTip(
        id = "nut_tip_balance",
        titleEn = "Comfortable Portion Balance",
        titleUr = "میانہ روی اور متوازن مقدار",
        bodyEn =
          "Balancing half your plate with vegetables or salad, alongside protein and whole grains, prevents post-meal heaviness.",
        bodyUr =
          "پلیٹ میں سبزیوں، پروٹین اور اناج کا مناسب توازن کھانے کے بعد بھاری پن سے بچاتا ہے۔",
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
    "باڈی ماس انڈیکس (\u2066BMI\u2069) قد اور وزن کے تناسب کو دیکھنے کا ایک سادہ پیمانہ ہے: \u2066BMI = Weight (kg) ÷ Height (m)²\u2069۔ یہ صرف ایک عمومی رہنمائی ہے (طبی تشخیص نہیں؛ ہر شخص کی جسمانی ساخت مختلف ہوتی ہے)۔"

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
