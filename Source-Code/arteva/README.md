# ARTEVA — Folk Arts & Heritage

A modern, offline-first Android application built with **Kotlin** and **Jetpack Compose (Material 3)** celebrating living folk arts, regional craft traditions, and cultural heritage across India.

- **Package ID:** `com.arteva.folkarts`
- **Version:** `1.0.0` (`versionCode = 1`)
- **Min / Target SDK:** `24` / `36`
- **Theme:** Earthy terracotta, handmade cream, espresso brown, and antique gold (Light & Dark mode)

## Features

- **Animated Splash Screen:** Rotating antique-gold mandala rings, spring-animated lotus-diamond logo mark, staggered wordmark, and smooth transition into onboarding.
- **3-Screen Onboarding:** Introduces *Folk Arts*, *Cultural Heritage*, and *Discover Traditions* with skip/back navigation and animated indicators.
- **4-Tab Bottom Navigation:** `Home`, `Explore`, `Saved`, and `Profile` with smooth transitions and Android system `BackHandler` support.
- **16 Curated Folk Arts (Offline):**
  - *Pan-India:* Madhubani (Bihar), Warli (Maharashtra), Pattachitra (Odisha), Kalamkari (Andhra Pradesh), Gond (Madhya Pradesh), Dhokra (Odisha & Bastar), Channapatna (Karnataka), Kathakali (Kerala), Phad (Rajasthan), Rogan (Gujarat), Baul (West Bengal)
  - *Tamil Nadu:* Kolam, Therukoothu, Karagattam, Oyilattam, Thappattam
- **Instant Search, Filters & Presets:** Filter by `Painting`, `Dance`, `Music`, `Crafts`, `Storytelling`, or `Traditional Performance`; quick presets and persistent recent search history (`SearchHistoryStore`).
- **Stories & Learning Guide:** Short cultural stories on every art card, 3 expandable plain-language lessons, 6 *"Did You Know?"* facts, and a glossary.
- **Interactive Folk Art Quiz:** 8 multiple-choice questions with live scoring, instant explanations, and an animated score ring result screen.
- **Persistent Favourites & Progress:** Offline `SharedPreferences` storage (`FavoritesStore`) for bookmarked folk arts, explored traditions progress, and best quiz score.
- **Settings & World Languages:** Live Light / Dark / System mode, Small / Medium / Large font scaling, notifications toggle, searchable world-language selector (with live LTR/RTL switching), and **Clear Saved Data**.
- **String Localization:** English (`values`), Tamil (`values-ta`), and Hindi (`values-hi`).

## Project Structure

```text
Source-Code/arteva/
  app/
    src/main/java/com/arteva/folkarts/
      MainActivity.kt
      data/
        AppSettings.kt
        FavoritesStore.kt
        SearchHistoryStore.kt
      model/
        FolkArt.kt
      ui/
        ArtevaApp.kt
        ArtevaExploreScreen.kt
        ArtevaLearnScreen.kt
        ArtevaOnboardingScreen.kt
        ArtevaProfileScreen.kt
        ArtevaQuizScreen.kt
        ArtevaSavedScreen.kt
        ArtevaSplashScreen.kt
        theme/
          Color.kt
          Shapes.kt
          Spacing.kt
          Theme.kt
          Type.kt
    src/main/res/
      drawable/          # 6 raster (.jpg) + 10 vector (.xml) illustrations + launcher icon
      values/            # Default English strings
      values-ta/         # Tamil translations
      values-hi/         # Hindi translations
    src/test/java/com/arteva/folkarts/
      FolkArtCatalogTest.kt
```

## Build & Test Commands

```powershell
# Run unit tests
gradle -p Source-Code\arteva :app:testDebugUnitTest --offline --no-daemon

# Build debug APK
gradle -p Source-Code\arteva :app:assembleDebug --offline --no-daemon

# Build release APK & AAB (skip uncached lintVital offline)
gradle -p Source-Code\arteva :app:assembleRelease :app:bundleRelease -x lintVitalRelease -x lintVitalAnalyzeRelease --offline --no-daemon
```

## Install Signed Release APK

```powershell
adb install -r "apk\arteva-1.0.0-signed.apk"
adb shell am start -n com.arteva.folkarts/.MainActivity
```

> Release keystores (`*.jks`, `*.keystore`), `local.properties`, and large APK/AAB binaries are intentionally excluded from Git.
