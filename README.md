# Kotlin Modularization App

[![Architecture](https://img.shields.io/badge/Architecture-Modular-brightgreen)]()
[![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-blue)]()
[![Compose](https://img.shields.io/badge/Compose-Latest-brightgreen)]()
[![Material3](https://img.shields.io/badge/Material-3-blue)]()
[![API](https://img.shields.io/badge/API-26%2B-brightgreen)]()

A modern, production-ready Android application demonstrating **feature-based modularization** with **intent-based navigation**. Perfect for teams building scalable applications.

## 🎯 Key Features

- **6 Gradle Modules** - Organized in feature-based structure
- **Zero Cross-Dependencies** - Feature modules only depend on common
- **Intent-Based Navigation** - Loose coupling via custom intent filters
- **Material Design 3** - Modern UI with Jetpack Compose
- **Production Ready** - Enterprise-grade code quality

## 📦 Project Structure

```
KotlinModularizationApp/
├── :app               # Application entry point
├── :common            # Shared resources & navigation
├── :feature-home      # Home feature
├── :feature-dashboard # Dashboard feature
├── :feature-settings  # Settings feature
└── :feature-profile   # Profile feature
```

## 🚀 Quick Start

```bash
# Build
./gradlew build

# Run
./gradlew installDebug
```

## 🧭 Navigation

```kotlin
ModuleNavigator.navigateToHome(context)
ModuleNavigator.navigateToDashboard(context)
ModuleNavigator.navigateToSettings(context)
ModuleNavigator.navigateToProfile(context)
```

## 📋 Modules

| Module | Type | Activity | Intent Action |
|--------|------|----------|----------------|
| :app | Application | MainActivity | MAIN/LAUNCHER |
| :common | Library | - | - |
| :feature-home | Library | HomeActivity | `com.example.home.HOME` |
| :feature-dashboard | Library | DashboardActivity | `com.example.dashboard.DASHBOARD` |
| :feature-settings | Library | SettingsActivity | `com.example.settings.SETTINGS` |
| :feature-profile | Library | ProfileActivity | `com.example.profile.PROFILE` |

## 💻 Tech Stack

- **Language**: Kotlin 2.0.21
- **UI**: Jetpack Compose + Material Design 3
- **Build**: Gradle with Kotlin DSL + Version Catalog
- **Min SDK**: 26 (Android 8.0)
- **Target SDK**: 36 (Android 15)

## ✨ Architecture Benefits

### Scalability
- Add new features without touching existing code
- Support independent feature teams
- Foundation for feature flags & dynamic delivery

### Testability
- Test modules independently
- Clear module boundaries
- Easy dependency mocking

### Maintainability
- Self-contained features
- Clear separation of concerns
- Easier debugging

### Modular Advantage (Stable UI Contracts)
- Each feature screen accepts a module-local `@Immutable` UI model
- UI models contain only primitive/basic types to keep contracts lean
- Compose can infer these models as stable, reducing unnecessary recompositions
- Features keep strict boundaries by sharing only navigation APIs from `:common`

### Performance
- Faster incremental builds
- Parallel compilation
- Better IDE responsiveness

## 🔍 Code Example

### Navigate Between Modules

```kotlin
class HomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KotlinModularizationAppTheme {
                Scaffold { innerPadding ->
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

### Intent Filter in Manifest

```xml
<activity
    android:name=".HomeActivity"
    android:exported="true">
    <intent-filter>
        <action android:name="com.example.home.HOME" />
        <category android:name="android.intent.category.DEFAULT" />
    </intent-filter>
</activity>
```

## 🏗️ How It Works

1. **User clicks button** in UI
2. **ModuleNavigator** creates intent with custom action
3. **Android resolves** intent to matching Activity
4. **Feature Activity** launches with its UI
5. **User sees** new screen from another module

All with **zero direct dependencies** between modules!

## 🎓 Use Cases

✅ Learning modular architecture
✅ Template for new projects
✅ Large team collaboration
✅ Building scalable apps
✅ Feature flag foundation

## 📝 Adding a New Feature

```bash
# 1. Create module folder
mkdir feature-xyz

# 2. Copy structure from any existing feature
# 3. Update settings.gradle.kts
include(":feature-xyz")

# 4. Update app/build.gradle.kts
implementation(project(":feature-xyz"))

# 5. Add to ModuleNavigator
fun navigateToXyz(context: Context) { ... }
```

## 🔗 Resources

- [Android Modularization Guide](https://developer.android.com/guide/app-bundle)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Intent Filters](https://developer.android.com/guide/components/intents-filters)
- [Material Design 3](https://m3.material.io/)

## 📄 License

This project is provided for educational and reference purposes.

---
