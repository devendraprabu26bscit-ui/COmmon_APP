# Changelog

All notable commit-by-commit progressions for this project are documented in this file (most recent first).

---

## [49a5680] - 2026-12-31 15:36:00 IST

- **Progression**: `22e37eb` --> `eabf2e0` --> `49a5680`
- **Old Commit Hash**: `22e37eb`
- **New Commit Hash**: `49a5680`
- **Timestamp (IST)**: `2026-12-31 15:36:00 IST`
- **Commit Message**: `refactor(home): remove search bar and Browse by Category from Home screen`

### Progression Summary
Removed the search bar and the Browse by Category 2x3 grid from the Home (front) page in ArtevaApp.kt for a cleaner editorial layout.
Both search and category filtering remain fully available inside the Explore tab.
Rebuilt and re-signed apk/arteva-1.0.0-signed.apk (BUILD SUCCESSFUL in 1m 11s, SIGNED_OK).

### Keylogger Report
No new keylogger log entries were needed beyond the ongoing session in setup/keylogger/Windows/logs/2026-12-31__13-03-01.log.
The user requested removing the search bar and Browse by Category from the front page and pushing to Git.

---

## [22e37eb] - 2026-12-31 15:21:00 IST

- **Progression**: `1355407` --> `141cef3` --> `22e37eb`
- **Old Commit Hash**: `1355407`
- **New Commit Hash**: `22e37eb`
- **Timestamp (IST)**: `2026-12-31 15:21:00 IST`
- **Commit Message**: `fix(crash): preserve Activity LocalContext and use LocalAppResources for live i18n`

### Progression Summary
Fixed a critical runtime crash where MainActivity replaced LocalContext with createConfigurationContext(...), which is not an Activity context and broke startActivity (Share Story), BackHandler, and Activity-backed Compose lookups.
Added ui/theme/Localization.kt providing LocalAppResources and appString(@StringRes) so live language switching works across English, Tamil, Hindi, Malayalam, Telugu, Kannada, and Bengali while keeping the real Activity context intact.
Wrapped the Share Story Intent.createChooser call in a safe try/catch in ArtevaApp.kt.
Verified unit tests, debug APK, release APK (BUILD SUCCESSFUL in 1m 43s), and re-signed apk/arteva-1.0.0-signed.apk (v2/v3 verified).

### Keylogger Report
No new keylogger log entries were needed beyond the ongoing session in setup/keylogger/Windows/logs/2026-12-31__13-03-01.log.
The user asked to debug the app so everything works correctly.
This commit fixes the root-cause Activity context crash and updates the signed APK.

---

## [1355407] - 2026-12-31 14:59:00 IST

- **Progression**: `6dcc0bf` --> `21d74c2` --> `1355407`
- **Old Commit Hash**: `6dcc0bf`
- **New Commit Hash**: `1355407`
- **Timestamp (IST)**: `2026-12-31 14:59:00 IST`
- **Commit Message**: `test(unit): cover 21 folk arts, daily fact rotation, and 7 Indian languages`

### Progression Summary
Updated FolkArtCatalogTest.kt to verify 21 unique folk arts (including Phulkari, Bihu, Kashmir Papier-mâché, Pung Cholom, and Chhau), DailyFactCatalog wrap-around rotation, and all 7 localized language codes (en, ta, hi, ml, te, kn, bn).
Confirmed all unit tests pass and rebuilt/signed apk/arteva-1.0.0-signed.apk via :app:testDebugUnitTest :app:assembleRelease (BUILD SUCCESSFUL in 1m 4s).

### Keylogger Report
No new keylogger log entries were needed beyond the ongoing session in setup/keylogger/Windows/logs/2026-12-31__13-03-01.log.
This commit completes the sixth and final feature of the approved real-increment batch.

---

## [6dcc0bf] - 2026-12-31 14:57:00 IST

- **Progression**: `39731e5` --> `4591a08` --> `6dcc0bf`
- **Old Commit Hash**: `39731e5`
- **New Commit Hash**: `6dcc0bf`
- **Timestamp (IST)**: `2026-12-31 14:57:00 IST`
- **Commit Message**: `feat(saved): add sorting (A-Z, Region, Category) and category filter chips`

### Progression Summary
Added SavedSortMode (A–Z, Region, Category) and category filter chips to ArtevaSavedScreen.
Added a dedicated filtered empty state with a Show All Saved reset button while preserving the overall heritage collection metrics bar.

### Keylogger Report
No new keylogger log entries were needed beyond the ongoing session in setup/keylogger/Windows/logs/2026-12-31__13-03-01.log.
This commit completes the fifth feature of the approved real-increment batch.

---

## [39731e5] - 2026-12-31 14:56:00 IST

- **Progression**: `8d3eb1d` --> `898ee07` --> `39731e5`
- **Old Commit Hash**: `8d3eb1d`
- **New Commit Hash**: `39731e5`
- **Timestamp (IST)**: `2026-12-31 14:56:00 IST`
- **Commit Message**: `feat(share): add native Android share sheet for folk art stories`

### Progression Summary
Added a Share Story button inside the folk art detail dialog in ArtevaApp.kt.
Uses Android's native Intent.ACTION_SEND chooser to share the tradition title, region, category, story headline, and cultural story text cleanly with any messaging or notes app.

### Keylogger Report
No new keylogger log entries were needed beyond the ongoing session in setup/keylogger/Windows/logs/2026-12-31__13-03-01.log.
This commit completes the fourth feature of the approved real-increment batch.

---

## [8d3eb1d] - 2026-12-31 14:55:00 IST

- **Progression**: `285d568` --> `1bfc99e` --> `8d3eb1d`
- **Old Commit Hash**: `285d568`
- **New Commit Hash**: `8d3eb1d`
- **Timestamp (IST)**: `2026-12-31 14:55:00 IST`
- **Commit Message**: `feat(learn): add DailyFactCatalog rotating daily heritage fact on Home and Learn`

### Progression Summary
Added DailyFactCatalog with 8 curated cultural facts (including new facts for Phulkari and Chhau) and deterministic calendar-day rotation via indexForDayOfYear and factForToday.
Updated ArtevaLearnScreen so the Home teaser card rotates automatically each day and the Learning Guide displays the full 8-fact deck.

### Keylogger Report
No new keylogger log entries were needed beyond the ongoing session in setup/keylogger/Windows/logs/2026-12-31__13-03-01.log.
This commit completes the third feature of the approved real-increment batch.

---

## [285d568] - 2026-12-31 14:54:00 IST

- **Progression**: `5bc0218` --> `80e905f` --> `285d568`
- **Old Commit Hash**: `5bc0218`
- **New Commit Hash**: `285d568`
- **Timestamp (IST)**: `2026-12-31 14:54:00 IST`
- **Commit Message**: `feat(i18n): add Malayalam, Telugu, Kannada, and Bengali string translations`

### Progression Summary
Added localized Android string resource files for Malayalam (values-ml), Telugu (values-te), Kannada (values-kn), and Bengali (values-bn).
Each file maintains exact 25-key parity with English, Tamil, and Hindi so live locale switching via MainActivity works seamlessly across 7 Indian/global languages.

### Keylogger Report
No new keylogger log entries were needed beyond the ongoing session in setup/keylogger/Windows/logs/2026-12-31__13-03-01.log.
This commit completes the second feature of the approved real-increment batch.

---

## [5bc0218] - 2026-12-31 14:53:00 IST

- **Progression**: `a494bfa` --> `ce54dde` --> `5bc0218`
- **Old Commit Hash**: `a494bfa`
- **New Commit Hash**: `5bc0218`
- **Timestamp (IST)**: `2026-12-31 14:53:00 IST`
- **Commit Message**: `feat(content): add Phulkari, Bihu, Kashmir Papier-mache, Pung Cholom, and Chhau`

### Progression Summary
Added five new curated Indian folk arts to FolkArtCatalog, expanding the offline collection from 16 to 21 traditions.
Included Phulkari Embroidery (Punjab), Bihu Folk Dance (Assam), Kashmir Papier-mâché (Jammu & Kashmir), Pung Cholom (Manipur), and Chhau Masked Dance (Jharkhand & West Bengal).
Created bespoke cultural vector drawables (art_phulkari.xml, art_bihu.xml, art_papier_mache.xml, art_pung_cholom.xml, art_chhau.xml) with complete materials, motifs, techniques, heritage notes, and short stories.

### Keylogger Report
No new keylogger log entries were needed beyond the ongoing session in setup/keylogger/Windows/logs/2026-12-31__13-03-01.log.
The user approved building the next 6-feature real batch with two commits per feature (change + changelog).
This commit delivers the first feature of that batch.

---

## [a494bfa] - 2026-12-31 14:30:00 IST

- **Progression**: `5406a08` --> `28710ff` --> `a494bfa`
- **Old Commit Hash**: `5406a08`
- **New Commit Hash**: `a494bfa`
- **Timestamp (IST)**: `2026-12-31 14:30:00 IST`
- **Commit Message**: `fix(i18n): apply selected language live via localized ConfigurationContext`

### Progression Summary
Fixed the live language-switching bug where changing language in Profile Settings updated Locale.setDefault() but did not update Android Resources or Compose UI strings.
Updated MainActivity to create a localized ConfigurationContext via createConfigurationContext and provide it through LocalContext and LocalConfiguration.
Wired R.string.* lookups through LocalContext across ArtevaApp, ArtevaSavedScreen, ArtevaProfileScreen, ArtevaLearnScreen, and ArtevaQuizScreen so English, Tamil, and Hindi update immediately in the APK.
Verified all unit tests and rebuilt/signed apk/arteva-1.0.0-signed.apk.

### Keylogger Report
No new keylogger log entries were needed beyond the ongoing session in setup/keylogger/Windows/logs/2026-12-31__13-03-01.log.
The user reported that in the installed APK the language was not changing according to Settings.
This commit fixes live resource resolution and updates the signed APK.

---

## [5406a08] - 2026-12-31 13:31:00 IST

- **Progression**: `dce8e93` --> `a54a14f` --> `5406a08`
- **Old Commit Hash**: `dce8e93`
- **New Commit Hash**: `5406a08`
- **Timestamp (IST)**: `2026-12-31 13:31:00 IST`
- **Commit Message**: `docs(arteva): add comprehensive README with architecture, features, and build guide`

### Progression Summary
Added Source-Code/arteva/README.md documenting the ARTEVA app identity, feature overview, 16 folk arts, project folder structure, and localization support.
Included verified offline Gradle build, unit test, release packaging, and adb install/launch commands.
Noted security exclusions for release keystores, local.properties, and large APK/AAB artifacts.

### Keylogger Report
No new keylogger log entries were needed beyond the ongoing session in setup/keylogger/Windows/logs/2026-12-31__13-03-01.log.
This commit completes the fifth approved incremental feature batch.

---

## [dce8e93] - 2026-12-31 13:30:00 IST

- **Progression**: `d92b445` --> `c4e3254` --> `dce8e93`
- **Old Commit Hash**: `d92b445`
- **New Commit Hash**: `dce8e93`
- **Timestamp (IST)**: `2026-12-31 13:30:00 IST`
- **Commit Message**: `test(unit): add JUnit tests for FolkArtCatalog, presets, WorldLanguages, and settings`

### Progression Summary
Added junit:4.13.2 testImplementation dependency in Source-Code/arteva/app/build.gradle.kts (using the locally cached artifact).
Created FolkArtCatalogTest.kt covering 7 assertions: 16 unique folk arts, required traditions, non-empty stories/materials/motifs, category filter accuracy, valid preset references, world languages & RTL detection, and default settings.
Verified all unit tests pass via :app:testDebugUnitTest --offline --no-daemon (BUILD SUCCESSFUL in 37s).

### Keylogger Report
No new keylogger log entries were needed beyond the ongoing session in setup/keylogger/Windows/logs/2026-12-31__13-03-01.log.
This commit implements the fourth requested increment: real JVM unit tests passing offline.

---

## [d92b445] - 2026-12-31 13:28:30 IST

- **Progression**: `f3e2731` --> `ffdfe23` --> `d92b445`
- **Old Commit Hash**: `f3e2731`
- **New Commit Hash**: `d92b445`
- **Timestamp (IST)**: `2026-12-31 13:28:30 IST`
- **Commit Message**: `feat(explore): add persistent search history and quick filter presets`

### Progression Summary
Added SearchHistoryStore backed by SharedPreferences to persist up to 8 most-recent search queries locally with deduplication and clear support.
Added ArtevaFilterPresets with one-tap discovery pills (Tamil Nadu Heritage, Storytelling Scrolls, Dance & Music, Handcrafted Textiles & Crafts).
Wired both Quick Presets and Recent Searches directly into ArtevaExploreScreen and verified a clean debug APK build.

### Keylogger Report
No new keylogger log entries were needed beyond the ongoing session in setup/keylogger/Windows/logs/2026-12-31__13-03-01.log.
This commit implements the third requested increment: persistent search history and quick filter presets.

---

## [f3e2731] - 2026-12-31 13:27:00 IST

- **Progression**: `dcb30c0` --> `d5baca8` --> `f3e2731`
- **Old Commit Hash**: `dcb30c0`
- **New Commit Hash**: `f3e2731`
- **Timestamp (IST)**: `2026-12-31 13:27:00 IST`
- **Commit Message**: `feat(content): add Kathakali, Phad, Rogan, and Baul regional folk arts`

### Progression Summary
Added four new regional folk arts to FolkArtCatalog, bringing ARTEVA from 12 to 16 curated traditions across India.
Included Kathakali Dance-Drama (Kerala), Phad Scroll Painting (Rajasthan), Rogan Art (Gujarat), and Baul Folk Music (West Bengal).
Created bespoke cultural vector drawables (art_kathakali.xml, art_phad.xml, art_rogan.xml, art_baul.xml) along with materials, motifs, techniques, heritage notes, and short stories.

### Keylogger Report
No new keylogger log entries were needed beyond the ongoing session in setup/keylogger/Windows/logs/2026-12-31__13-03-01.log.
This commit implements the second requested increment: expanding regional folk art entries and illustrations.

---

## [dcb30c0] - 2026-12-31 13:26:00 IST

- **Progression**: `58a8402` --> `f993472` --> `dcb30c0`
- **Old Commit Hash**: `58a8402`
- **New Commit Hash**: `dcb30c0`
- **Timestamp (IST)**: `2026-12-31 13:26:00 IST`
- **Commit Message**: `feat(i18n): add Tamil (values-ta) and Hindi (values-hi) string translations`

### Progression Summary
Added localized Android string resources for Tamil (values-ta/strings.xml) and Hindi (values-hi/strings.xml).
Expanded the default English values/strings.xml with 25 UI keys covering navigation tabs, welcome header, search, sections, saved empty state, and settings labels.
All three locale files stay in exact key parity so Android automatically resolves localized text by system locale.

### Keylogger Report
No new keylogger log entries were needed beyond the ongoing session in setup/keylogger/Windows/logs/2026-12-31__13-03-01.log.
The user approved adding real incremental features with two commits each (feature + changelog).
This commit delivers the first approved increment: genuine Tamil and Hindi translations.

---

## [58a8402] - 2026-12-31 13:05:00 IST

- **Progression**: `a95a8d8` --> `58a8402`
- **Old Commit Hash**: `a95a8d8`
- **New Commit Hash**: `58a8402`
- **Timestamp (IST)**: `2026-12-31 13:05:00 IST`
- **Commit Message**: `feat(arteva): build complete Kotlin Compose folk arts app (v1.0.0)`

### Progression Summary
Built the complete ARTEVA Kotlin + Jetpack Compose Android app (com.arteva.folkarts, v1.0.0) in Source-Code/arteva/ with an earthy terracotta, cream, brown, and antique-gold Material 3 theme.
Added animated splash screen, 3-screen onboarding, 4-tab bottom navigation (Home, Explore, Saved, Profile), instant search, and 6-category filtering (Painting, Dance, Music, Crafts, Storytelling, Traditional Performance).
Curated 12 folk arts including Madhubani, Warli, Pattachitra, Kalamkari, Gond, Dhokra, Channapatna, and 5 Tamil Nadu traditions (Kolam, Therukoothu, Karagattam, Oyilattam, Thappattam) with offline drawable illustrations and short stories.
Implemented persistent SharedPreferences favorites, learning guide, 8-question quiz with scoring, Profile progress dashboard, Dark/Light/System mode, font scaling, notifications toggle, searchable world-language selector with RTL support, and signed release APK verification.

### Keylogger Report
setup/keylogger/Windows/logs/2026-12-31__12-00-00.log (3.7 KB) captures the user typing Prompts 10 through 25 in VS Code during this build session.
It records requests for Tamil Nadu folk arts, local illustrative images, short cultural stories, instant search and category filters, persistent favorites, learning guide, quiz, profile, settings, world languages, responsive polish, bug fixes, and signed release APK generation.
The newest file, setup/keylogger/Windows/logs/2026-12-31__13-03-01.log (1 byte), has just rotated and is empty.
All recorded development prompts match the 44 source and asset files committed in Source-Code/arteva/.

---

## [a2b4a70] - 2026-12-10 23:51:22 IST

- **Progression**: `a46535e` --> `57bde24` --> `a2b4a70`
- **Old Commit Hash**: `a46535e`
- **New Commit Hash**: `a2b4a70`
- **Timestamp (IST)**: `2026-12-10 23:51:22 IST`
- **Commit Message**: `chore(template): single-copy agent layout and 5-step build prompt`

### Progression Summary
Removed the duplicate root .agents/, keylogger/ and .opencode/commands copies so setup/ is the single home for the agent.
Added a root opencode.json that registers the nested skill, loads setup/AGENTS.md and defines /commit from setup/COMMIT_COMMAND.md.
Renamed the app folder SRC/ to Source-Code/ and rewrote PROMPT.md as a five-step build plan with commit checkpoints, screenshots, APK and AAB output.
Deleted the 53.63 MB apk/app-release.apk artifact and repointed setup docs, SKILL.md and update_changelog.py to setup/ paths.

### Keylogger Report
setup/keylogger/Windows/logs/2026-12-10__22-20-26.log (6.8 KB) covers this session in VS Code on application-02.
It records the OpenCode chat asking which files matter, the request to stop duplicating the agent, and the SRC to Source-Code rename.
It also shows edits to PROMPT.md, README.md and COMMIT_COMMAND.md, plus typing /commit.
A newer log, 2026-12-10__23-00-00.log, is empty, and no root keylogger/ logs exist because that folder was removed.

---

## [a46535e] - 2026-12-10 22:34:40 IST

- **Progression**: `None (Initial Commit)` --> `a46535e`
- **Old Commit Hash**: `None (Initial Commit)`
- **New Commit Hash**: `a46535e`
- **Timestamp (IST)**: `2026-12-10 22:34:40 IST`
- **Commit Message**: `first commit on the opencode`

### Progression Summary
Added the commit-progression-changelog-builder skill and the /commit slash command.
Documented the mandatory two-commit changelog workflow in AGENTS.md and PROMPT.md.
Promoted the keylogger to keylogger/ with logs/.gitkeep tracked and binaries/logs ignored.
Captured the initial project template (docs, assets, APK) in the repository's first commit.

### Keylogger Report
keylogger/Windows/logs/ contains only .gitkeep; no promoted-keylogger .log exists for this session.
The active keylogger is klog_main.exe (pid 11636) running from setup/keylogger/Windows/, writing to setup logs.
Its newest log, 2026-12-10__22-20-26.log, records the VS Code edits and git add/commit typing behind this commit.
No root-path keylog matched this commit; start the promoted keylogger/Windows copy to populate that folder.

---
