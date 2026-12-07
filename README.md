# Sukoon — Offline-First Wellness, Calm & Motivation (Android)

**Sukoon** is a 100% offline-first native Android application built with Kotlin, Jetpack Compose, Material 3, Room, and DataStore, tailored for Special Persons in a Pakistani context.

## Key Features
- **Bilingual (English & Standard Urdu)**: Instant LTR/RTL toggle using clean, readable `Noto Sans` and `Noto Sans Arabic` typography.
- **Themes & Accessibility**: AMOLED Black Liquid Glass (Dark Mode), Tactile Light Mode, High Contrast Mode, 5-accent jewel picker, Large Text scaling, Simplified Layout, and Audio + Haptic feedback.
- **Daily Motivation & Calm**: Morning/Evening resilience messages, offline Android `TextToSpeech` (with speed control), Instant Boost grounding prompts, and a 4-4-6 Guided Calm Breathing timer.
- **Health & Mood Tracking**: One-tap mood check-in with 7-day trend, water intake, light stretching, Pakistani home meals (Nashta/Lunch/Dinner), sleep tracker, and medication/appointment reminders.
- **Journal & Caregiver Handover**: Optional 4-digit local PIN lock, personal diary with Personal Wins, local JSON Backup & Restore (via Android Storage Access Framework), and a Caregiver Handover summary with 1-tap dialer contact.

## Automated APK Builds
`.github/workflows/android.yml` builds the Debug APK on pushes/pull requests and builds/releases a signed Release APK when keystore secrets (`KEYSTORE_BASE64`, `STORE_PASSWORD`, `KEY_PASSWORD`) are configured in GitHub Actions Secrets.
