package com.example.data.content

import com.example.data.local.AccessibilityCategory

data class TailoredExercise(
  val id: String,
  val category: AccessibilityCategory,
  val titleEn: String,
  val titleUr: String,
  val durationSec: Int,
  val stepsEn: List<String>,
  val stepsUr: List<String>,
  val visualCueEn: String,
  val visualCueUr: String,
)

object TailoredExerciseCatalog {

  fun exercisesFor(category: AccessibilityCategory): List<TailoredExercise> {
    return allExercises.filter { it.category == category }
  }

  private val allExercises =
    listOf(
      // 1. Physical Disability / Wheelchair Users
      TailoredExercise(
        id = "wc_shoulders",
        category = AccessibilityCategory.PHYSICAL_WHEELCHAIR,
        titleEn = "Seated Shoulder Rolls",
        titleUr = "بیٹھ کر کندھوں کی گول حرکت",
        durationSec = 45,
        stepsEn =
          listOf(
            "Sit comfortably upright with wheelchair brakes locked.",
            "Slowly lift both shoulders up toward your ears as you breathe in.",
            "Roll them gently backward and down as you breathe out.",
          ),
        stepsUr =
          listOf(
            "وہیل چیئر کی بریک لاک کر کے آرام سے سیدھے بیٹھیں۔",
            "سانس اندر لیتے ہوئے دونوں کندھے آہستہ اوپر اٹھائیں۔",
            "سانس باہر چھوڑتے ہوئے کندھے پیچھے اور نیچے گول گھمائیں۔",
          ),
        visualCueEn = "Slow upward circle • Keep back supported",
        visualCueUr = "آہستہ گول دائرہ • کمر کو سہارا دیں",
      ),
      TailoredExercise(
        id = "wc_chest",
        category = AccessibilityCategory.PHYSICAL_WHEELCHAIR,
        titleEn = "Seated Arm & Chest Opener",
        titleUr = "بیٹھ کر بازو اور سینہ کھولنے کی مشق",
        durationSec = 45,
        stepsEn =
          listOf(
            "Rest your hands comfortably near your lap or chest.",
            "Open both arms gently outward to the sides as far as feels comfortable.",
            "Pause for 3 seconds with a deep calm breath, then bring arms back.",
          ),
        stepsUr =
          listOf(
            "دونوں ہاتھ آرام سے گود یا سینے کے قریب رکھیں۔",
            "جتنا آسان لگے، دونوں بازو آہستہ سے اطراف میں کھولیں۔",
            "گہرے سانس کے ساتھ 3 سیکنڈ رکیں، پھر واپس لے آئیں۔",
          ),
        visualCueEn = "Open wide slowly • Never force stretch",
        visualCueUr = "آہستہ بازو کھولیں • زور زبردستی نہ کریں",
      ),
      TailoredExercise(
        id = "wc_wrists",
        category = AccessibilityCategory.PHYSICAL_WHEELCHAIR,
        titleEn = "Wrist & Finger Mobility",
        titleUr = "کلائی اور انگلیوں کی ہلکی ورزش",
        durationSec = 40,
        stepsEn =
          listOf(
            "Hold your hands in front of you at a comfortable height.",
            "Gently spread your fingers wide, then softly curl them into a loose fist.",
            "Circle both wrists slowly 5 times each direction.",
          ),
        stepsUr =
          listOf(
            "دونوں ہاتھ اپنے سامنے آرام دہ اونچائی پر رکھیں۔",
            "انگلیاں آہستہ پھیلائیں، پھر ہلکی مٹھی بند کریں۔",
            "دونوں کلائیاں 5 بار آہستہ گول گھمائیں۔",
          ),
        visualCueEn = "Open & close fingers smoothly",
        visualCueUr = "انگلیاں آہستہ کھولیں اور بند کریں",
      ),
      TailoredExercise(
        id = "wc_neck",
        category = AccessibilityCategory.PHYSICAL_WHEELCHAIR,
        titleEn = "Gentle Seated Neck Tilt",
        titleUr = "بیٹھ کر گردن کی نرم جھکاؤ مشق",
        durationSec = 40,
        stepsEn =
          listOf(
            "Keep your shoulders relaxed and drop your chin slightly.",
            "Gently tilt your right ear toward your right shoulder for 5 seconds.",
            "Return to center and repeat softly on the left side.",
          ),
        stepsUr =
          listOf(
            "کندھے ڈھیلے رکھیں اور ٹھوڑی ہلکی سی نیچے کریں۔",
            "دائیں کان کو آہستہ دائیں کندھے کی طرف 5 سیکنڈ جھکائیں۔",
            "درمیان میں آئیں اور بائیں جانب یہی عمل دہرائیں۔",
          ),
        visualCueEn = "Slow side-to-side tilt",
        visualCueUr = "دائیں بائیں آہستہ جھکاؤ",
      ),

      // 2. Blind / Low Vision (Audio & TalkBack Friendly)
      TailoredExercise(
        id = "bl_breath",
        category = AccessibilityCategory.BLIND_LOW_VISION,
        titleEn = "Voice-Guided Posture & Breath",
        titleUr = "آواز کی رہنمائی سے سانس اور سیدھا بیٹھنا",
        durationSec = 60,
        stepsEn =
          listOf(
            "Sit against a supportive chair or wall so you feel balanced.",
            "Place one hand gently on your belly to feel your breathing.",
            "Inhale calmly for 4 counts, pause, and exhale softly for 6 counts.",
          ),
        stepsUr =
          listOf(
            "توازن کے لیے کسی آرام دہ کرسی یا دیوار کے سہارے بیٹھیں۔",
            "سانس محسوس کرنے کے لیے ایک ہاتھ آہستہ پیٹ پر رکھیں۔",
            "4 گنتی تک سانس اندر لیں، رکیں، اور 6 گنتی میں باہر چھوڑیں۔",
          ),
        visualCueEn = "Tap Listen for spoken step-by-step guidance",
        visualCueUr = "بول کر رہنمائی سننے کے لیے Listen دبائیں",
      ),
      TailoredExercise(
        id = "bl_palms",
        category = AccessibilityCategory.BLIND_LOW_VISION,
        titleEn = "Warm Palm Relaxation",
        titleUr = "گرم ہتھیلیوں سے سکون",
        durationSec = 45,
        stepsEn =
          listOf(
            "Rub your palms together gently for 5 seconds until warm.",
            "Cup your warm palms lightly over your closed eyes or cheeks without pressing.",
            "Take three slow calm breaths and relax your forehead.",
          ),
        stepsUr =
          listOf(
            "دونوں ہتھیلیوں کو 5 سیکنڈ آہستہ رگڑ کر ہلکا گرم کریں۔",
            "بغیر دباؤ کے گرم ہتھیلیاں بند آنکھوں یا رخساروں پر رکھیں۔",
            "تین گہرے پرسکون سانس لیں اور ماتھا ڈھیلا چھوڑیں۔",
          ),
        visualCueEn = "Gentle touch only • Zero eye pressure",
        visualCueUr = "صرف ہلکا لمس • آنکھوں پر دباؤ نہ ڈالیں",
      ),
      TailoredExercise(
        id = "bl_ankles",
        category = AccessibilityCategory.BLIND_LOW_VISION,
        titleEn = "Seated Ankle & Toe Flex",
        titleUr = "بیٹھ کر ٹخنوں اور پیروں کی حرکت",
        durationSec = 45,
        stepsEn =
          listOf(
            "Stay seated safely with both feet resting on the floor.",
            "Lift your toes upward while keeping your heels down, then switch to lifting heels.",
            "Repeat 8 slow, steady cycles while listening to your breath.",
          ),
        stepsUr =
          listOf(
            "دونوں پاؤں زمین پر رکھ کر محفوظ طریقے سے بیٹھے رہیں۔",
            "ایڑیاں زمین پر رکھ کر پنجے اوپر اٹھائیں، پھر ایڑیاں اٹھائیں۔",
            "پرسکون سانس کے ساتھ یہ عمل 8 بار آہستہ دہرائیں۔",
          ),
        visualCueEn = "Safe seated movement • No standing balance needed",
        visualCueUr = "محفوظ بیٹھی حرکت • کھڑے ہونے کی ضرورت نہیں",
      ),

      // 3. Deaf / Hard of Hearing (Visual-First, Clear Step Cards)
      TailoredExercise(
        id = "df_visual_wave",
        category = AccessibilityCategory.DEAF_HARD_OF_HEARING,
        titleEn = "Visual Rhythm Arm Wave",
        titleUr = "بصری اشارے کے ساتھ بازوؤں کی لہر",
        durationSec = 45,
        stepsEn =
          listOf(
            "Watch the visual timer bar smoothly fill on screen.",
            "Raise both arms slowly up as the bar grows, matching the visual pace.",
            "Lower your arms smoothly as you exhale, relaxing your shoulders.",
          ),
        stepsUr =
          listOf(
            "اسکرین پر چلتی بصری پٹی (ٹائمر بار) کو دیکھیں۔",
            "جیسے پٹی آگے بڑھے، دونوں بازو آہستہ اوپر اٹھائیں۔",
            "سانس باہر چھوڑتے ہوئے بازو آہستہ نیچے لائیں اور کندھے ڈھیلے کریں۔",
          ),
        visualCueEn = "100% Visual Cue • Follow screen progress bar",
        visualCueUr = "مکمل بصری رہنمائی • اسکرین کی پٹی کے ساتھ چلیں",
      ),
      TailoredExercise(
        id = "df_shoulder_drop",
        category = AccessibilityCategory.DEAF_HARD_OF_HEARING,
        titleEn = "Visual Tension Release",
        titleUr = "بصری اشارے سے تناؤ میں کمی",
        durationSec = 40,
        stepsEn =
          listOf(
            "Clench your shoulders gently upward for 3 visual seconds.",
            "Watch the phase change, then drop your shoulders completely.",
            "Notice the calm vibration cue marking each restful pause.",
          ),
        stepsUr =
          listOf(
            "3 سیکنڈ تک کندھے ہلکے سے اوپر سکیڑیں۔",
            "اسکرین پر مرحلہ بدلتے ہی کندھے مکمل ڈھیلے چھوڑ دیں۔",
            "ہر وقفے پر ہلکی وائبریشن کا احساس محسوس کریں۔",
          ),
        visualCueEn = "Text + Visual Bar + Gentle Haptic Pulse",
        visualCueUr = "تحریر + بصری پٹی + ہلکی وائبریشن",
      ),
      TailoredExercise(
        id = "df_neck_stretch",
        category = AccessibilityCategory.DEAF_HARD_OF_HEARING,
        titleEn = "Clear Posture Reset",
        titleUr = "سیدھے بیٹھنے اور کمر کی بحالی",
        durationSec = 45,
        stepsEn =
          listOf(
            "Sit tall and gently tuck your chin back to align your neck.",
            "Look slowly to the right for 5 seconds, then slowly to the left.",
            "Finish with one slow smile and relaxed jaw.",
          ),
        stepsUr =
          listOf(
            "کمر سیدھی رکھیں اور گردن آرام سے سیدھی کریں۔",
            "آہستہ دائیں طرف 5 سیکنڈ دیکھیں، پھر بائیں طرف دیکھیں۔",
            "آخر میں ہلکی مسکراہٹ کے ساتھ جبڑا ڈھیلا چھوڑیں۔",
          ),
        visualCueEn = "Step-by-step text • No audio required",
        visualCueUr = "مرحلہ وار تحریر • آواز کی ضرورت نہیں",
      ),

      // 4. General / Standard User
      TailoredExercise(
        id = "gn_stretch",
        category = AccessibilityCategory.GENERAL,
        titleEn = "Gentle Morning Reach",
        titleUr = "صبح کا ہلکا کھنچاؤ",
        durationSec = 45,
        stepsEn =
          listOf(
            "Stand or sit comfortably with feet flat on the floor.",
            "Reach both arms overhead gently while breathing in deeply.",
            "Lower arms slowly to your sides and shake out your hands.",
          ),
        stepsUr =
          listOf(
            "پاؤں زمین پر رکھ کر آرام سے کھڑے ہوں یا بیٹھیں۔",
            "گہرا سانس اندر لیتے ہوئے دونوں بازو آہستہ اوپر اٹھائیں۔",
            "آہستہ بازو نیچے لائیں اور ہاتھ ڈھیلے چھوڑیں۔",
          ),
        visualCueEn = "Gentle full-body wake-up",
        visualCueUr = "جسم کو ہلکی تازگی دینے کی مشق",
      ),
      TailoredExercise(
        id = "gn_walk",
        category = AccessibilityCategory.GENERAL,
        titleEn = "Mindful Courtyard Walk",
        titleUr = "صحن یا کمرے میں پرسکون چہل قدمی",
        durationSec = 60,
        stepsEn =
          listOf(
            "Walk at an unhurried, comfortable pace around your room or courtyard.",
            "Focus on each step landing softly on the ground.",
            "Keep your breathing smooth and your shoulders relaxed.",
          ),
        stepsUr =
          listOf(
            "اپنے کمرے یا صحن میں بغیر کسی جلدی کے آرام سے چلیں۔",
            "ہر قدم کو نرمی سے زمین پر رکھتے ہوئے محسوس کریں۔",
            "سانس ہموار اور کندھے ڈھیلے رکھیں۔",
          ),
        visualCueEn = "Slow steady pace • Hydrate afterward",
        visualCueUr = "آہستہ رفتار • بعد میں پانی پئیں",
      ),
      TailoredExercise(
        id = "gn_spine",
        category = AccessibilityCategory.GENERAL,
        titleEn = "Seated Back & Shoulder Ease",
        titleUr = "کمر اور کندھوں کا آرام",
        durationSec = 45,
        stepsEn =
          listOf(
            "Sit tall on a chair and gently place hands on your knees.",
            "Arch your chest slightly forward as you inhale, then round softly as you exhale.",
            "Repeat 5 slow cycles at your own comfortable speed.",
          ),
        stepsUr =
          listOf(
            "کرسی پر سیدھے بیٹھیں اور ہاتھ گھٹنوں پر رکھیں۔",
            "سانس اندر لیتے ہوئے سینہ ہلکا آگے کریں، اور باہر چھوڑتے ہوئے کمر نرم کریں۔",
            "اپنی آرام دہ رفتار سے 5 بار دہرائیں۔",
          ),
        visualCueEn = "Smooth back mobility",
        visualCueUr = "کمر کی نرمی کے لیے آسان مشق",
      ),
    )
}
