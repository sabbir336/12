# MIUI Window Pro V2

**Universal, Rootless Android Floating Window Launcher, Smart Sidebar & Shizuku-Assisted Multitasking System**

Inspired by **Xiaomi HyperOS** and **OPPO ColorOS** floating windows, built with **Kotlin**, **Jetpack Compose (Material 3)**, **Android Overlay API (`TYPE_APPLICATION_OVERLAY`)**, **Room**, **DataStore**, and **Shizuku API**.

---

## Core Features

- **Launchable App Auto-Detection**: Scans all launchable installed apps via `PackageManager` using Play-compliant `<queries>` declarations (Android 8–16).
- **Freeform & Floating Launch Engine**: Uses `ActivityOptions.setLaunchBounds()` and reflective `setLaunchWindowingMode(5)` where accessible, plus optional **Shizuku UID 2000 shell** launch (`am start --windowingMode 5`), with transparent fallback when OEM firmware locks third-party freeform.
- **Interactive Floating Overlay Windows**: Multiple simultaneous `TYPE_APPLICATION_OVERLAY` windows featuring:
  - Drag-to-move titlebar
  - All **4 edges & 4 corners** drag-to-resize
  - Real-time **Transparency (Opacity)** slider
  - **Snap presets** (`Left`, `Right`, `Top`, `Bottom`, `Center`)
  - **Minimize to Floating App Icon Bubble**, **Maximize / Restore**, and **Close**
  - **Per-App Remembered Bounds** stored locally in Room
- **HyperOS / ColorOS Smart Sidebar & Persistent Launcher Bubble**: Swipeable left/right edge pill handle, customizable trigger position & height, pinned quick-launch apps, and draggable edge-snapping launcher bubble.
- **Split-Screen Adjacent Launch**: Launches apps with `FLAG_ACTIVITY_LAUNCH_ADJACENT` where supported.
- **Capability Diagnostics & Permission Wizard**: Detects manufacturer, ROM family (HyperOS/MIUI, ColorOS/OxygenOS/realme UI, One UI, OriginOS, HiOS/XOS, Pixel/AOSP), freeform flags, and Shizuku status without root or silently modifying secure settings.
- **Dark & Light Themes**: Hyper Dark, Porcelain Light, Follow System, and Android 12+ Material You dynamic color toggle.

---

## Important Compatibility & Technical Honesty

- **Rootless Design**: Never requires root (`su`) and never silently alters `Settings.Global` or `Settings.Secure` values.
- **Android Platform Boundary**: Third-party Android `Activity` windows cannot be embedded inside a regular app's `TYPE_APPLICATION_OVERLAY` view. Third-party apps open in floating freeform mode only when the device firmware/ROM permits freeform windowing (`FEATURE_FREEFORM_WINDOW_MANAGEMENT`, Developer Options `enable_freeform_support`, or OEM desktop/freeform policies). When unsupported, MIUI Window Pro V2 falls back gracefully to standard launch alongside interactive floating controller overlays and Smart Sidebar tools.

---

## Build APK (Android Studio / CLI / AndroidIDE)

### 1. Android Studio / Terminal
```bash
./gradlew assembleDebug
```
Output APK: `app/build/outputs/apk/debug/app-debug.apk`

For unit & Robolectric tests:
```bash
./gradlew :app:testDebugUnitTest
```

### 2. AndroidIDE Compatibility
- Open the project root folder in **AndroidIDE**.
- Uses standard **Gradle Kotlin DSL** (`build.gradle.kts`, `settings.gradle.kts`, `gradle/libs.versions.toml`) with standard `compileSdk` / `targetSdk` and Maven Central / Google repositories (`dev.rikka.shizuku:api` & `provider` `13.1.5`).
- Run **Build -> Build Debug APK** inside AndroidIDE.

---

## বাংলা সেটআপ নির্দেশিকা (Bangla Setup Guide)

### ধাপ ১: অ্যাপ ওভারলে পারমিশন চালু করুন
1. **MIUI Window Pro V2** অ্যাপটি ওপেন করুন।
2. ড্যাশবোর্ড থেকে **Setup** অথবা **Settings → Permission Setup Wizard** এ যান।
3. **1. Display Over Other Apps (অন্যান্য অ্যাপের উপরে প্রদর্শন)** বাটনে ট্যাপ করে অনুমতি (`Allow`) দিন।
4. Android 13 বা তার উপরের ভার্সনে **Foreground Service Notification** পারমিশন `Allow` করুন যাতে Smart Sidebar ব্যাকগ্রাউন্ডে বন্ধ না হয়।

### ধাপ ২: ফোনের ব্র্যান্ড অনুযায়ী প্রয়োজনীয় সেটিংস (রুট ছাড়াই)
- **Xiaomi / Redmi / POCO (HyperOS / MIUI):**
  - *Settings → Apps → Manage apps → MIUI Window Pro V2 → Other permissions* থেকে **Display pop-up windows while running in background** এবং **Display pop-up window** চালু করুন।
  - প্রয়োজনে **Autostart** অন করুন ও Battery Saver **No restrictions** এ সেট করুন।
- **OPPO / realme / OnePlus (ColorOS / realme UI / OxygenOS):**
  - *App Info → Permissions / Special app access* থেকে **Display over other apps** ও **Allow background activity** চালু করুন।
- **Samsung (One UI):**
  - *Settings → Advanced features → Labs* থেকে **Multi window for all apps** চালু করলে প্রায় সব অ্যাপ ফ্রিফর্ম/ফ্লোটিং উইন্ডোতে খুলবে।
- **vivo / iQOO / TECNO / Infinix / Motorola:**
  - Battery Optimization থেকে অ্যাপটিকে **Unrestricted** রাখুন এবং চাইলে Developer Options থেকে **Enable freeform windows** চালু করতে পারেন।

### ধাপ ৩: Shizuku সেটআপ (ঐচ্ছিক, অ্যাডভান্সড ফ্রিফর্ম লঞ্চের জন্য)
1. Google Play Store বা অফিসিয়াল GitHub থেকে **Shizuku** অ্যাপ ইনস্টল করুন।
2. ফোনের *Settings → Developer Options* থেকে **Wireless debugging (ওয়্যারলেস ডিবাগিং)** চালু করুন।
3. Shizuku অ্যাপ ওপেন করে **Start via Wireless debugging** দিয়ে পেয়ারিং কোড বসিয়ে Shizuku সার্ভিস চালু করুন।
4. এবার **MIUI Window Pro V2** এ ফিরে এসে **Authorize Shizuku / Grant Shizuku** বাটনে ট্যাপ করে **Allow all the time** দিন।
5. *(দ্রষ্টব্য: Shizuku ছাড়াও Smart Sidebar, Floating Launcher Bubble, Split-Screen এবং Overlay Window Controller সম্পূর্ণভাবে কাজ করবে।)*

### ধাপ ৪: ব্যবহার শুরু করুন
1. ড্যাশবোর্ড থেকে **Start Sidebar & Bubble** বাটনে চাপুন।
2. স্ক্রিনের ডান/বাম প্রান্তে থাকা **Smart Sidebar** পিল টেনে বা ট্যাপ করে আপনার পিন করা অ্যাপগুলো ফ্লোটিং মোডে খুলুন।
3. যেকোনো ফ্লোটিং উইন্ডোর **চার কোণা বা চার ধার (Edge/Corner)** টেনে রিসাইজ করুন, **Opacity স্লাইডার** দিয়ে স্বচ্ছতা কমান-বাড়ান, অথবা **Minimize** করে ফ্লোটিং আইকন বাবল বানিয়ে রাখুন।
