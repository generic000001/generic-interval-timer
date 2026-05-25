# Pixel Watch App

A starter template for Google Pixel Watch (Wear OS) applications built with Jetpack Compose.

## Features

- **Jetpack Compose for Wear OS**: Modern UI framework optimized for smartwatch displays
- **Wear Navigation**: Built-in swipe-to-dismiss navigation
- **Material Design for Wear**: Material 3 themed components
- **Kotlin**: Fully written in Kotlin with coroutines support
- **Sample Navigation**: Example screens demonstrating navigation patterns

## Project Structure

```
src/main/
├── java/com/example/pixelwatchapp/
│   ├── MainActivity.kt          # Entry point, sets up navigation
│   └── ui/theme/Theme.kt        # Custom theme configuration
├── res/
│   └── values/
│       ├── strings.xml          # String resources
│       └── themes.xml           # Android theme definitions
└── AndroidManifest.xml          # App manifest
```

## Requirements

- Android Studio 2023.1 or later
- Android SDK 30+ (API level for Wear OS)
- Kotlin 1.5+

## Getting Started

1. **Clone and open** the project in Android Studio
2. **Sync Gradle** to download dependencies
3. **Connect a device** or start a Wear OS emulator
4. **Build and run** the app (`Shift + F10` or Run button)

## Navigation

The app includes a basic navigation example:
- **Home Screen**: Main screen with button to navigate to Settings
- **Settings Screen**: Secondary screen with button to return to Home
- Swipe left to dismiss screens (standard Wear OS gesture)

## Customization

### Adding New Screens

Add new composable functions and routes in `MainActivity.kt`:

```kotlin
composable("new_screen") {
    NewScreen(navController)
}
```

### Theming

Modify colors and typography in `ui/theme/Theme.kt`:

```kotlin
private val wearColorPalette: Colors = Colors(
    primary = Color(...),
    // ... other colors
)
```

### Permissions

Add required permissions in `AndroidManifest.xml`:

```xml
<uses-permission android:name="android.permission.PERMISSION_NAME" />
```

## Building APK

```bash
# Debug APK
./gradlew assembleDebug

# Release APK
./gradlew assembleRelease
```

## Resources

- [Wear OS Developer Guide](https://developer.android.com/wear)
- [Jetpack Compose for Wear OS](https://developer.android.com/wear/compose)
- [Material Design for Wear](https://m3.material.io/)
- [Android Studio Emulator Setup](https://developer.android.com/studio/run/emulator)

## License

This is a starter template. Feel free to modify and use as needed.
