# karpagavallii017

## persona — Native Android Application (Phase 1)

Native Android application built with **Java** and **XML** in Android Studio (no Flutter).

### Project Configuration
- **App Name:** `persona`
- **Package / Application ID:** `com.example.persona`
- **Language:** Java (Java 11 compatibility)
- **UI:** XML Layouts + Material 3 (`Theme.Material3.DayNight.NoActionBar`)
- **Gradle:** 8.11.1 (wrapper included)
- **Android Gradle Plugin:** 8.9.1
- **SDK Versions:** `minSdk = 24`, `targetSdk = 35`, `compileSdk = 35`

### Opening & Running in Android Studio
1. Open **Android Studio** and select **Open**.
2. Choose this repository folder containing `settings.gradle.kts`.
3. Wait for Gradle Sync to finish.
4. Select an Android Emulator or USB-connected Android device and click **Run** (Shift+F10).

### Command-Line Build & Tests
```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest
```
