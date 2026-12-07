# Sukoon (سکون) — Offline-First Bilingual Wellness Companion (Android)

**Sukoon (سکون)** is a 100% offline-first native Android wellness and daily self-care companion ("ایک دوست ایپ") built with Kotlin, Jetpack Compose, Material 3, Room, and DataStore. It is strictly a non-medical daily companion app with zero external servers or pre-loaded medical prescriptions.

## Key Features
- **Sequential Onboarding**:
  1. **Privacy Policy, Terms & Medical Disclaimer**: Bilingual English & Urdu policy with mandatory consent checkbox before entering the app.
  2. **Profile & Accessibility Category**: Name, Date of Birth picker, optional wellness notes, and mandatory selection across **Blind / Low Vision**, **Deaf / Hard of Hearing**, **Physical Disability / Wheelchair**, and **General / Standard User**.
- **Bilingual (English & Urdu)**: Instant LTR/RTL toggle using `Noto Sans` (English) and `Noto Nastaliq Urdu` (Urdu).
- **5-Tab Navigation**:
  - **Home**: Personalized greeting, Morning/Evening resilience quotes, offline TTS, Instant Boost, 4-4-6 Guided Calm Breathing, hydration, meals/rest, and mood check-in.
  - **Diary (`Personal Diary` / `ذاتی ڈائری`)**: Create, edit, and delete dated entries, Personal Wins filter, and optional 4-digit local PIN lock.
  - **Exercise (`Exercise` / `ایکسرسائز`)**: Tailored exercises for the selected accessibility category with safety reminder, visual step progress timer, and read-aloud TTS.
  - **Meds (`My Medications` / `ذاتی ادویات`)**: Starts empty with a doctor-prescription reminder banner; users manually add, edit, mark taken, and delete their own entries.
  - **Settings**: Edit Profile & Accessibility Category, Light / Dark / High Contrast modes, 5 Accent Colors, Language & TTS speed, Privacy Policy viewer, Local JSON Backup/Restore, and **Clear / Reset All Data**.

## Automated APK Builds
`.github/workflows/android.yml` builds `Sukoon-debug.apk` on pushes/pull requests and builds/releases signed `Sukoon.apk` when keystore secrets (`KEYSTORE_BASE64`, `STORE_PASSWORD`, `KEY_PASSWORD`) are configured in GitHub Actions Secrets.
