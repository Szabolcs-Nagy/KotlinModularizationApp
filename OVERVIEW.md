# 📇 Overview

## Module Structure

```
┌─────────────────────────────────────────────────────┐
│ :app (Application Module - Entry Point)            │
│ ├─ MainActivity - Navigation Hub                    │
│ └─ Depends on: :common, :feature-home, etc.        │
└─────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────┐
│ :common (Shared Library)                            │
│ ├─ ModuleNavigator - Navigation Utilities           │
│ ├─ Theme - Material3 colors, theme, typography     │
│ └─ Used by: all other modules                       │
└─────────────────────────────────────────────────────┘

┌─────────┬───────────┬──────────┬─────────────────┐
│ :feature│ :feature  │ :feature │ :feature        │
│ -home   │ -dashboard│ -settings│ -profile        │
├─────────┼───────────┼──────────┼─────────────────┤
│HOME     │DASHBOARD  │SETTINGS  │PROFILE          │
└─────────┴───────────┴──────────┴─────────────────┘
   ↓            ↓           ↓            ↓
(all depend on :common)
```

## Navigation Quick Start

```kotlin
// From any Activity:
ModuleNavigator.navigateToHome(this)
ModuleNavigator.navigateToDashboard(this)
ModuleNavigator.navigateToSettings(this)
ModuleNavigator.navigateToProfile(this)
```

## Intent Actions Map

```
Action                          → Activity                   Module
─────────────────────────────────────────────────────────────────────
com.example.home.HOME          → HomeActivity              :feature-home
com.example.dashboard.DASHBOARD → DashboardActivity        :feature-dashboard
com.example.settings.SETTINGS   → SettingsActivity         :feature-settings
com.example.profile.PROFILE     → ProfileActivity          :feature-profile
```

## File Organization

```
Root/
├── settings.gradle.kts          (includes all 6 modules)
├── build.gradle.kts             (declares library plugin)
├── gradle/libs.versions.toml    (dependency versions)
│
├── app/
│   ├── build.gradle.kts         (depends on all features)
│   ├── AndroidManifest.xml      (MAIN/LAUNCHER + queries)
│   └── MainActivity.kt          (navigation hub)
│
├── common/
│   ├── build.gradle.kts
│   ├── navigation/ModuleNavigator.kt
│   └── ui/theme/*.kt
│
├── feature-home/
│   ├── build.gradle.kts
│   ├── AndroidManifest.xml      (intent filter for HOME)
│   └── HomeActivity.kt
│
├── feature-dashboard/
│   ├── build.gradle.kts
│   ├── AndroidManifest.xml      (intent filter for DASHBOARD)
│   └── DashboardActivity.kt
│
├── feature-settings/
│   ├── build.gradle.kts
│   ├── AndroidManifest.xml      (intent filter for SETTINGS)
│   └── SettingsActivity.kt
│
├── feature-profile/
│   ├── build.gradle.kts
│   ├── AndroidManifest.xml      (intent filter for PROFILE)
│   └── ProfileActivity.kt
│
└── Documentation/
    ├── README.md                (full documentation)
    ├── ARCHITECTURE.md          (technical details)
    └── SUMMARY.md
```

## Gradle Build Files

### settings.gradle.kts
```kotlin
include(":app", ":common", ":feature-home", 
        ":feature-dashboard", ":feature-settings", ":feature-profile")
```

### app/build.gradle.kts (Key Dependencies)
```kotlin
dependencies {
    implementation(project(":common"))
    implementation(project(":feature-home"))
    implementation(project(":feature-dashboard"))
    implementation(project(":feature-settings"))
    implementation(project(":feature-profile"))
}
```

### Feature Module build.gradle.kts
```kotlin
plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.compose)
}

dependencies {
    implementation(project(":common"))
    // ... compose and androidx dependencies
}
```

## AndroidManifest.xml Patterns

### App Module (with queries for Android 11+)
```xml
<manifest>
    <application>
        <activity
            android:name=".MainActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>
    
    <queries>
        <intent>
            <action android:name="com.example.home.HOME" />
        </intent>
        <!-- ... other intents ... -->
    </queries>
</manifest>
```

### Feature Module (with custom intent filter)
```xml
<manifest>
    <application>
        <activity
            android:name=".HomeActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="com.example.home.HOME" />
                <category android:name="android.intent.category.DEFAULT" />
            </intent-filter>
        </activity>
    </application>
</manifest>
```

## Common Code Patterns

### Activity Setup
```kotlin
class HomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinModularizationAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HomeScreen(
                        modifier = Modifier.padding(innerPadding),
                        onNavigateToDashboard = { 
                            ModuleNavigator.navigateToDashboard(this@HomeActivity) 
                        }
                    )
                }
            }
        }
    }
}
```

### Composable with Navigation
```kotlin
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onNavigateToDashboard: () -> Unit = {}
) {
    Column(modifier = modifier.fillMaxSize()) {
        Text("Welcome!")
        Button(onClick = onNavigateToDashboard) {
            Text("Go to Dashboard")
        }
    }
}
```

## Build Commands

```bash
# Build entire project
./gradlew build

# Build specific module
./gradlew :feature-home:build
./gradlew :common:build

# Clean build
./gradlew clean build

# Install on device
./gradlew installDebug

# Run tests
./gradlew test
./gradlew :feature-home:test

# Gradle sync
./gradlew sync
```

## Key Dependencies

| Library | Version | Purpose |
|---------|---------|---------|
| androidx.activity:activity-compose | 1.12.4 | Compose integration |
| androidx.compose.material3:material3 | Latest | Material Design 3 |
| androidx.lifecycle:lifecycle-runtime-ktx | 2.10.0 | Lifecycle management |
| androidx.core:core-ktx | 1.17.0 | Core Android |

## Intent Resolution Flow

```
ModuleNavigator.navigateToHome(context)
         ↓
Intent("com.example.home.HOME")
    .addCategory(Intent.CATEGORY_DEFAULT)
         ↓
context.startActivity(intent)
         ↓
Android Intent Resolution
    ↓ Checks all installed packages
    ↓ Matches action: com.example.home.HOME
    ↓ Matches category: DEFAULT
         ↓
HomeActivity.onCreate()
         ↓
HomeScreen Composable
```

## Dependency Graph

```
:app
├─ :common ─────────────┐
├─ :feature-home ─→ :common
├─ :feature-dashboard → :common
├─ :feature-settings → :common
└─ :feature-profile → :common

KEY RULE: Feature modules never depend on each other!
```

## Troubleshooting Quick Guide

| Problem | Solution |
|---------|----------|
| Activity not launching | Check intent action matches exactly (case-sensitive) |
| Gradle sync fails | Update Android Studio, check Java 11+, run `gradlew --version` |
| Preview not showing | Add @Preview decorator, wrap in theme, use valid composable |
| Build fails | Run `./gradlew clean sync`, check module in settings.gradle.kts |
| Navigation not working | Verify `android:exported="true"` in manifest |

## API Level Support

```
Minimum SDK:   26 (Android 8.0)  ✓ Required for most features
Target SDK:    36 (Android 15)   ✓ Latest Android
Compile SDK:   36                ✓ Build against latest API
Java Version:  11+               ✓ Kotlin 2.0.21 requirement
```

## Key Principles

```
1. MODULARITY
   ✓ Each feature is independent
   ✓ Clear module boundaries
   ✓ Minimal dependencies

2. SCALABILITY  
   ✓ Add features without touching existing code
   ✓ Team can work independently
   ✓ Supports large projects

3. TESTABILITY
   ✓ Test modules separately
   ✓ Mock dependencies easily
   ✓ Faster test execution

4. MAINTAINABILITY
   ✓ Easy to locate and fix bugs
   ✓ Clear code organization
   ✓ Well documented

5. NAVIGATION
   ✓ Intent-based (loose coupling)
   ✓ Custom action filters
   ✓ Android 11+ compatible
```

## Cheat Sheet

**Open documentation**: Read `GETTING_STARTED.md` or `INDEX.md`

**Build project**: `./gradlew build`

**Navigate in code**: `ModuleNavigator.navigateTo*(this)`

**Change theme**: Edit `common/ui/theme/*.kt`

**Add feature**: Copy any `feature-*` module and update references

**Debug issue**: Check `GETTING_STARTED.md` troubleshooting section

**Learn architecture**: Read `ARCHITECTURE.md`

---
