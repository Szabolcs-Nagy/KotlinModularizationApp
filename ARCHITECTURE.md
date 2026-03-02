# Multi-Module Architecture Diagram

## Project Structure Overview

```
KotlinModularizationApp (Root)
│
├── build.gradle.kts (Top-level configuration)
├── settings.gradle.kts (Module inclusion)
├── gradle/libs.versions.toml (Version catalog)
│
└── Modules:
    │
    ├── :app (Application Module - Entry Point)
    │   ├── src/main/
    │   │   ├── AndroidManifest.xml (MAIN/LAUNCHER, queries for intents)
    │   │   └── java/com/example/kotlinmodularizationapp/
    │   │       └── MainActivity.kt (Navigation Hub)
    │   └── build.gradle.kts (Depends on all feature modules)
    │
    ├── :common (Shared Library Module)
    │   ├── src/main/
    │   │   ├── AndroidManifest.xml (Library manifest)
    │   │   └── java/com/example/common/
    │   │       ├── navigation/
    │   │       │   ├── ModuleNavigator.kt (Navigation utilities)
    │   │       │   └── IntentExtensions.kt (Helper extensions)
    │   │       └── ui/theme/
    │   │           ├── Color.kt (Theme colors)
    │   │           ├── Theme.kt (Material3 theme)
    │   │           └── Type.kt (Typography)
    │   └── build.gradle.kts (Depends on AndroidX & Compose)
    │
    ├── :feature-home (Feature Module)
    │   ├── src/main/
    │   │   ├── AndroidManifest.xml (Intent filter: com.example.home.HOME)
    │   │   └── java/com/example/feature/home/
    │   │       └── HomeActivity.kt
    │   └── build.gradle.kts (Depends on :common)
    │
    ├── :feature-dashboard (Feature Module)
    │   ├── src/main/
    │   │   ├── AndroidManifest.xml (Intent filter: com.example.dashboard.DASHBOARD)
    │   │   └── java/com/example/feature/dashboard/
    │   │       └── DashboardActivity.kt
    │   └── build.gradle.kts (Depends on :common)
    │
    ├── :feature-settings (Feature Module)
    │   ├── src/main/
    │   │   ├── AndroidManifest.xml (Intent filter: com.example.settings.SETTINGS)
    │   │   └── java/com/example/feature/settings/
    │   │       └── SettingsActivity.kt
    │   └── build.gradle.kts (Depends on :common)
    │
    └── :feature-profile (Feature Module)
        ├── src/main/
        │   ├── AndroidManifest.xml (Intent filter: com.example.profile.PROFILE)
        │   └── java/com/example/feature/profile/
        │       └── ProfileActivity.kt
        └── build.gradle.kts (Depends on :common)
```

## Dependency Graph

```
:app (Application)
├── :common ────────────────────────────┐
├── :feature-home ──→ :common           │
├── :feature-dashboard ──→ :common      │ (All feature modules
├── :feature-settings ──→ :common       │  depend on :common,
└── :feature-profile ──→ :common        │  but NOT on each other)
                                        │
                                        └→ Core Dependencies:
                                           • androidx.activity:activity-compose
                                           • androidx.compose.material3:material3
                                           • androidx.compose.ui:ui
                                           • androidx.lifecycle:lifecycle-runtime-ktx
                                           • androidx.core:core-ktx
```

## Navigation Flow Diagram

```
                            ┌──────────────────┐
                            │   MainActivity   │
                            │   (Launcher)     │
                            └────────┬─────────┘
                                     │
                   ┌─────────────────┼─────────────────┐
                   │                 │                 │
                   ▼                 ▼                 ▼
          ┌──────────────────┐ ┌─────────────┐ ┌──────────────┐
          │  HomeActivity    │ │  Dashboard  │ │  Settings    │
          │  (home.HOME)     │ │ Activity    │ │  Activity    │
          └──────────────────┘ │(dash.DASH)  │ │ (set.SETTINGS)
                               └─────────────┘ └──────────────┘
                                     │                │
                                     └────────┬───────┘
                                              │
                                              ▼
                                    ┌──────────────────┐
                                    │ ProfileActivity  │
                                    │(prof.PROFILE)    │
                                    └──────────────────┘

All Activities can navigate to each other via ModuleNavigator
```

## Intent Filter System

```
Each Feature Module Declares Custom Intent Action:

┌─────────────────────────────────────────────────────────────┐
│ Feature Module          Intent Action                       │
├─────────────────────────────────────────────────────────────┤
│ :feature-home          com.example.home.HOME               │
│ :feature-dashboard     com.example.dashboard.DASHBOARD     │
│ :feature-settings      com.example.settings.SETTINGS       │
│ :feature-profile       com.example.profile.PROFILE         │
└─────────────────────────────────────────────────────────────┘

Android Manifest (per feature):
┌──────────────────────────────────────────────────────┐
│ <activity android:name=".HomeActivity"               │
│          android:exported="true">                    │
│   <intent-filter>                                    │
│     <action android:name="com.example.home.HOME" />  │
│     <category android:name=                          │
│       "android.intent.category.DEFAULT" />           │
│   </intent-filter>                                   │
│ </activity>                                          │
└──────────────────────────────────────────────────────┘
```

## Navigation Sequence Example

```
User clicks "Go to Dashboard" in HomeActivity
                    │
                    ▼
ModuleNavigator.navigateToDashboard(context)
                    │
                    ▼
Intent(ACTION_DASHBOARD).apply {
    addCategory(Intent.CATEGORY_DEFAULT)
}.apply {
    context.startActivity(this)
}
                    │
                    ▼
Android Intent Resolution System
                    │
                    ├─ Checks all installed apps
                    ├─ Matches intent action: "com.example.dashboard.DASHBOARD"
                    ├─ Matches category: DEFAULT
                    │
                    ▼
DashboardActivity (from :feature-dashboard module)
                    │
                    ▼
DashboardActivity.onCreate() called
                    │
                    ▼
DashboardScreen Composable displayed
```

## Module Independence

```
Feature Modules:
┌─────────────────────────────────────────────────────────┐
│  :feature-home                                          │
│  ├─ Independent Activity (HomeActivity)                │
│  ├─ Independent UI (HomeScreen Composable)             │
│  ├─ Independent Logic                                  │
│  └─ Can only depend on :common                         │
└─────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────┐
│  :feature-dashboard                                     │
│  ├─ Independent Activity (DashboardActivity)           │
│  ├─ Independent UI (DashboardScreen Composable)        │
│  ├─ Independent Logic                                  │
│  └─ Can only depend on :common                         │
└─────────────────────────────────────────────────────────┘

(Same for :feature-settings and :feature-profile)

Key Principle: Feature modules do NOT depend on each other!
              They ONLY depend on :common for navigation.
```

## Build System Architecture

```
gradle/libs.versions.toml
│
├─ Versions (agp, kotlin, androidx libs versions)
│
└─ Plugins
   ├─ android-application (for :app)
   ├─ android-library (for :common and all :feature-*)
   └─ kotlin-compose

settings.gradle.kts
│
└─ Includes all 6 modules:
   ├─ :app
   ├─ :common
   ├─ :feature-home
   ├─ :feature-dashboard
   ├─ :feature-settings
   └─ :feature-profile

build.gradle.kts (root)
│
└─ Applies plugins to all modules (apply false)

Each module's build.gradle.kts
│
├─ Applies module-specific plugins
├─ Configures module-specific settings
└─ Declares module-specific dependencies
```

## Data Flow Architecture

```
User Input (Button Click in UI)
         │
         ▼
Composable Lambda (onNavigateToDashboard)
         │
         ▼
ModuleNavigator.navigateToDashboard(context)
         │
         ▼
Intent Creation with Custom Action
         │
         ▼
Context.startActivity(intent)
         │
         ▼
Android Intent Resolution
         │
         ▼
Matching Activity's Intent Filter
         │
         ▼
Target Activity Launched
         │
         ▼
Composable UI Recomposition
         │
         ▼
User Sees New Screen
```

## Scalability Path

```
Current State (4 Feature Modules):
:app → (:common, :feature-home, :feature-dashboard, :feature-settings, :feature-profile)

Future State (N Feature Modules):
:app → (:common, :feature-home, :feature-dashboard, :feature-settings, :feature-profile,
        :feature-analytics, :feature-notifications, :feature-payments, ...)

Each new feature:
1. Create new module :feature-xyz
2. Implement ActivityXyz with intent filter
3. Add navigation method to ModuleNavigator
4. Add dependency to :app/build.gradle.kts
5. Update :app/AndroidManifest.xml queries
6. Reuse theme and utilities from :common

No modifications needed to existing feature modules!
```

## Architecture Benefits Visualization

```
┌──────────────────────────────────────────────────────────┐
│              Architecture Benefits                       │
├──────────────────────────────────────────────────────────┤
│                                                          │
│  ✓ Modularity      - Separate concerns per module       │
│  ✓ Scalability     - Add features without modification  │
│  ✓ Testability     - Test modules independently         │
│  ✓ Reusability     - Share code via :common             │
│  ✓ Performance     - Faster incremental builds          │
│  ✓ Team Structure  - Independent teams per feature      │
│  ✓ Maintenance     - Easy to update/fix individual mod  │
│  ✓ Flexibility     - Runtime feature toggling possible  │
│                                                          │
└──────────────────────────────────────────────────────────┘
```

---

This architecture represents a **scalable, maintainable, and industry-standard** approach
to Android app development, suitable for projects that expect to grow and evolve.

