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
    ├── color/               # Color state lists (persona_button_tint.xml)
    ├── drawable/            # Historical vector icons, dividers & badge shapes
    ├── layout/              # XML screen & item layouts (activity_main.xml)
    ├── menu/                # Toolbar & navigation menus
    ├── mipmap-*/            # Adaptive & density launcher icons
    ├── values/              # colors.xml, dimens.xml, strings.xml, styles.xml, themes.xml
    ├── values-night/        # Dark theme overrides (Candlelit Archive)
    └── xml/                 # Backup & data extraction rules
```

### App Theme (Phase 3 — Modern Historical)
- **Light Mode (Parchment & Antique Bronze):** Royal Burgundy (`#6B2737`), Antique Gold (`#B5842A`), Archive Teal (`#2C4A52`), Aged Parchment (`#F8F3E8`), Ivory Vellum (`#FFFDF7`)
- **Dark Mode (Candlelit Archive):** Antiqued Rose (`#E3A2B0`), Gilded Gold (`#E2BD6B`), Muted Archive Teal (`#8FB7C2`), Espresso Obsidian (`#16120E`), Dark Walnut (`#1E1813`)
- **Typography:** Serif display/headline/title styles paired with clean sans-serif body/caption/overline styles in `res/values/styles.xml`
- **Icons & Ornaments:** `ic_persona_mark`, `ic_scroll`, `ic_quill`, `ic_compass`, `ic_hourglass`, `ic_bookmark`, `ic_ornament_divider`
- **Reusable Styles:** `Widget.Persona.Card`, `Widget.Persona.Card.Elevated`, `Widget.Persona.Button.Primary`, `Widget.Persona.Button.Outlined`, `Widget.Persona.Button.Text`, `Widget.Persona.Badge`, `Widget.Persona.IconBadge`

### Splash & Welcome Flow (Phase 4 & 5)
- **Splash Screen (`SplashActivity` / `activity_splash.xml`):** Launch screen with `Theme.Persona.Splash` (prevents white flash), animated crest logo (`splash_logo_in.xml`), serif app name, ornamental divider, and tagline (`splash_text_in.xml`).
- **Smooth Navigation:** Automatically transitions after 2 seconds to `WelcomeActivity` with a cross-fade (`fade_in.xml` / `fade_out.xml`) and cleans up callbacks in `onDestroy()`.
- **Welcome Screen (`WelcomeActivity` / `activity_welcome.xml`):** Introduces `persona` as a historical personalities archive with crest emblem, serif headline, category chips (`Leaders`, `Scholars`, `Scientists`, `Artists`), three highlights (**Inspiring Biographies**, **Timeless Quotes**, **Eras & Timelines**), entry animations, and a **Get Started** button transitioning smoothly to `LoginActivity`.

### Login Screen (Phase 6)
- **Login UI (`LoginActivity` / `activity_login.xml`):** Modern historical card form featuring outlined email and password `TextInputLayout` fields, password visibility toggle, **Remember me** checkbox, **Forgot password?** dialog, **Sign In** button, and a **Demo Account** helper card with one-tap **Use Demo**.
- **Validation & Local Auth (`database/AuthManager.java`):** Validates email format and password length (min 6 chars) with real-time error clearing; authenticates against salted SHA-256 hashes stored in `SharedPreferences`; persists session when **Remember me** is checked so returning users bypass onboarding.
- **Demo Account:** `historian@persona.app` / `Persona123`
- **Unit Tests:** `AuthValidatorTest` verifies valid and invalid name, email, password, and confirm-password rules.

### Registration Screen (Phase 7)
- **Registration UI (`RegisterActivity` / `activity_register.xml`):** Historical card form with **Full Name**, **Email**, **Password**, and **Confirm Password** fields, password toggles, **Create Account** button, and a **Sign In** link back to `LoginActivity`.
- **Validation & Persistence:** Validates all four fields with real-time error clearing, checks for duplicate email addresses, saves accounts locally with salted SHA-256 hashes in `AuthManager`, starts a session, and clears the auth back stack when navigating to `MainActivity`.

### Forgot Password Screen (Phase 8)
- **Account Recovery (`ForgotPasswordActivity` / `activity_forgot_password.xml`):** Two-step offline recovery flow — (1) validates the email format and checks account existence, then generates a 6-digit recovery code (displayed for offline testing); (2) verifies the code, validates the new password and confirmation, and updates the salted SHA-256 hash via `AuthManager.resetPassword()`.
- **Polish:** Prefills any email entered on `LoginActivity`, supports **Resend Code**, and returns cleanly to sign in after reset.

### Home Dashboards & Navigation (Phase 9 & 10)
- **5-Tab Bottom Navigation (`MainActivity` / `activity_main.xml` / `bottom_nav_menu.xml`):** Smooth cross-fade navigation between **Home**, **Categories**, **Favorites**, **Learning**, and **Profile** screens (`layout_tab_*.xml`) with `OnBackPressedCallback` returning to Home before exiting.
- **Categories (`layout_tab_categories.xml` / `CategoryAdapter`):** Dedicated category directory displaying live figure counts (`All Figures`, `Leaders`, `Scholars`, `Scientists`, `Artists`). Selecting any category switches to Home with that filter applied automatically.
- **Cross-Screen Shortcuts:** Profile **Favorites** and **Completed** stat cards jump directly to their tabs; Favorites empty state navigates back to Home; **Sign Out** returns cleanly to `LoginActivity`.
- **Home (`layout_tab_home.xml`):** Personalized welcome greeting, live **Search Bar**, interactive **Category** filter chips (`All`, `Leaders`, `Scholars`, `Scientists`, `Artists`), featured **Quote of the Day**, and historical personalities RecyclerView (`PersonalityAdapter`) with detail quote dialog and bookmark toggle.
- **Favorites (`layout_tab_favorites.xml`):** Persisted bookmarked personalities with empty state and quick action back to Home.
- **Learning (`layout_tab_learning.xml`):** Curated historical reading journeys (`LearningAdapter`) with animated progress indicator and persistent completion state.
- **Profile (`layout_tab_profile.xml`):** User monogram avatar, name, email, live Favorites/Completed stats, app summary, and **Sign Out** confirmation returning to `LoginActivity`.
- **Models & Data (`models/`, `database/ArchiveStore.java`):** `Personality`, `CategoryItem`, and `LearningModule` models with search/category filtering and counting unit-tested by `ArchiveFilterTest`.

### Historical Categories (Phase 11)
- **6 Curated Categories (18 Figures):** **Indian Leaders**, **Freedom Fighters**, **Scientists**, **Writers**, **Social Reformers**, and **World Leaders** — synced across the **Categories** tab, **Home** filter chips, **Welcome** preview chips, and `ArchiveStore`.
- **Sample Highlights:** A. P. J. Abdul Kalam, Chhatrapati Shivaji Maharaj, Emperor Ashoka, Mahatma Gandhi, Rani Lakshmibai, Subhas Chandra Bose, C. V. Raman, Ada Lovelace, Marie Curie, Thiruvalluvar, Rabindranath Tagore, William Shakespeare, Savitribai Phule, Dr. B. R. Ambedkar, Raja Ram Mohan Roy, Nelson Mandela, Abraham Lincoln, and Queen Elizabeth I.

### Personality List & Details (Phase 12 & 13)
- **RecyclerView Cards (`item_personality.xml` / `PersonalityAdapter`):** Displays each historical personality with a rounded gold-framed **portrait illustration** (`ShapeableImageView`), serif **name**, role & era, **short description**, category chip, and favorite bookmark button.
- **18 Offline Portrait Assets (`res/drawable-nodpi/portrait_*.png`):** Bundled locally so every personality loads instantaneously offline with zero broken URLs.
- **Detailed Personality Profile & Biography (`PersonalityDetailActivity` / `activity_personality_detail.xml`):** Dedicated full-screen profile showing the enlarged portrait, **name**, role, category badge, **birth date** and **death date** cards, **overview**, full **biography** (`Biography` / `BiographyData` covering **Early Life**, **Education**, **Major Achievements**, **Key Contributions**, and **Historical Importance** for all 18 figures), **memorable quote**, synced **Save to Favorites** toggle, and **Share Profile** action.
- **Biography Unit Tests:** `BiographyDataTest` validates that all 18 biographies contain complete, non-empty sections.

### Historical Timeline (Phase 15)
- **Chronological Life Timelines (`TimelineEvent` / `TimelineData` / `TimelineAdapter`):** Displays 5 key events and achievements in chronological order for each of the **18 personalities** inside `PersonalityDetailActivity`.
- **Visual Timeline Rail (`item_timeline_event.xml` / `bg_timeline_dot.xml`):** Antique-gold vertical connecting line with ringed burgundy milestone dots, year pill badges, serif event headings, and descriptions.
- **Timeline Unit Tests:** `TimelineDataTest` verifies all 18 personalities have complete, multi-event timelines.

### Search Feature (Phase 16)
- **Dedicated Search Screen (`SearchActivity` / `activity_search.xml`):** Accessible from the search icon on both **Home** and **Categories** tabs, with auto-focused input, live results status (`"X results for ..."`), **Category** filter chips (`All` + 6 categories), **Quick Search** suggestion chips (`Kalam`, `Gandhi`, `Raman`, `Lovelace`, `Tagore`, `Mandela`), and empty-state **Reset Search**.
- **Multi-Token Search (`ArchiveStore.filterPersonalities`):** Case-insensitive matching across personality **name**, **category**, role, era, summary, and historical importance, unit-tested by `SearchFunctionTest`.
- **Inline Home Search:** Remains live with instant filtering and a **Reset Search** button on empty results.

### Filter & Sort Persistence (Phase 17)
- **Category Filtering & Saved State (`ArchiveStore`):** Persists both the active **Category Filter** and **Sort Order** in `SharedPreferences` so preferences are restored automatically across launches.
- **Sort Options (`MainActivity`):** Choose **Featured (Default)**, **Name (A–Z)**, **Name (Z–A)**, **Category**, or **Favorites First** from the **Sort** dialog; displays a saved-filter banner with one-tap **Reset**.
- **Unit Tests:** `FilterSortTest` verifies all sorting modes and combined category filter + sort pipelines.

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
