QR Utility Android App
======================

A minimal Kotlin Android app that lets you generate QR codes from website URLs.
Tap an action in the bottom menu, then generate a QR code that your smartphone
camera can scan to open the linked website.

Project structure (Kotlin + Jetpack Compose-free)
-------------------------------------------------
- Gradle 8.2, AGP 8.2.0, Kotlin 1.9.22
- compileSdk 34, minSdk 21, targetSdk 34
- ViewBinding for all layouts
- ZXing (com.google.zxing:core:3.5.3) for QR generation
- Material Components for UI

Build instructions
------------------
Open the project in Android Studio (Ladybug 2024.1.1+ or newer) or run from the
command line:

1. Ensure JDK 17+ is installed and ANDROID_HOME/SDK path points to an Android
   SDK (API level 21+). Android Studio can download the SDK on first open.
2. From the project root, run:
   ./gradlew assembleDebug
   (first run downloads Gradle wrapper distribution (~100 MB); subsequent runs
   reuse the cached wrapper.)
3. The debug APK will appear at app/build/outputs/debug/app-debug.apk.
4. Install on a device or emulator (minSdk 21, so works on Android 5.0+).

Running the app
---------------
- Launch the app. The main screen shows a simple menu list (one item currently).
- Tap "Generate QR Code". An edit-text appears — enter a website URL (e.g.
  https://example.com).
- Press "Generate". The app creates a QR code bitmap using ZXing and displays
  it in the image view below.
- Point your phone's camera at the QR code. The camera will recognise the URL
  and open it in the default browser, taking you directly to the website.

Future extensions
----------------
- Add more menu actions (share QR, save to gallery, decode existing QR from
  gallery, etc.).
- Add a "History" screen showing previously generated QR codes.
- Allow custom QR colours and error‑correction levels.

Dependencies
------------
implementation("androidx.core:core-ktx:1.12.0")
implementation("androidx.appcompat:appcompat:1.6.1")
implementation("com.google.android.material:material:1.11.0")
implementation("androidx.activity:activity-ktx:1.9.0")
implementation("androidx.recyclerview:recyclerview:1.3.2")
implementation("com.google.zxing:core:3.5.3")