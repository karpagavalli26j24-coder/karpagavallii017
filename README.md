# karpagavallii017

## persona — Native Android Application

Native Android application built with **Java** and **XML** in Android Studio (no Flutter).

### Project Configuration
- **App Name:** `persona`
- **Package / Application ID:** `com.example.persona`
- **Language:** Java (Java 11 compatibility)
- **UI:** XML Layouts + Material 3 (`Theme.Material3.DayNight.NoActionBar`)
- **Gradle:** 8.11.1 (wrapper included)
- **Android Gradle Plugin:** 8.9.1
- **SDK Versions:** `minSdk = 24`, `targetSdk = 35`, `compileSdk = 35`

### Project Structure (Phase 2)
```text
app/src/main/
├── AndroidManifest.xml
├── java/com/example/persona/
│   ├── activities/          # Screen Activities (MainActivity)
│   ├── adapter/             # RecyclerView / list adapters
│   ├── models/              # Data model classes (POJOs)
│   └── database/            # Local database & persistence classes
└── res/
    ├── anim/                # View / transition animations
    ├── color/               # Color state lists
    ├── drawable/            # Vector & shape drawables (ic_persona_mark, launcher layers)
    ├── layout/              # XML screen & item layouts (activity_main.xml)
    ├── menu/                # Toolbar & navigation menus
    ├── mipmap-*/            # Adaptive & density launcher icons
    ├── values/              # colors.xml, dimens.xml, strings.xml, themes.xml
    ├── values-night/        # Dark theme overrides
    └── xml/                 # Backup & data extraction rules
```

### Opening & Running in Android Studio
1. Open **Android Studio** and select **Open**.
2. Choose this repository folder containing `settings.gradle.kts`.
3. Wait for Gradle Sync to finish.
4. Select an Android Emulator or USB-connected Android device and click **Run** (`Shift+F10`).

### Command-Line Build & Tests
```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest
```
