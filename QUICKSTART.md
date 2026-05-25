# Quick Start Guide

## Prerequisites

Before you can build and run this app, you need **Android Studio** installed.

### Install Android Studio

1. Download from: https://developer.android.com/studio
2. Run the installer and follow the setup wizard
3. When prompted, install:
   - Android SDK
   - Android Emulator
   - Wear OS system images (API 30+)

### Set up ANDROID_HOME

After installing Android Studio:

**Windows (PowerShell):**
```powershell
$ANDROID_HOME = "C:\Users\YourUsername\AppData\Local\Android\sdk"
[Environment]::SetEnvironmentVariable("ANDROID_HOME", $ANDROID_HOME, "User")
```

**macOS/Linux:**
```bash
export ANDROID_HOME=~/Library/Android/sdk  # macOS
export ANDROID_HOME=~/Android/Sdk          # Linux
# Add to ~/.zshrc or ~/.bashrc to persist
```

## Project Setup

### 1. Open in Android Studio

```bash
# From this directory, open in Android Studio
open -a "Android Studio" .  # macOS
# or use File > Open in Android Studio on Windows/Linux
```

### 2. Sync Gradle

- Android Studio will prompt to sync Gradle
- Click **Sync Now** to download all dependencies

### 3. Create/Start Emulator

**Option A: Using setup script (Windows)**
```bash
.\setup-emulator.bat
```

**Option B: Manual setup**
1. Open Android Studio → Tools → Device Manager
2. Click **Create Virtual Device**
3. Select **Wear OS** device type
4. Choose **API 34** or later
5. Finish and start the emulator

### 4. Build and Run

**Using Android Studio:**
- Click the green **Run** button (⏵)
- Select your emulator
- Wait for the app to install and launch

**Using command line:**
```bash
# Build debug APK
.\gradlew.bat assembleDebug

# Install on emulator
.\gradlew.bat installDebug

# Install and run
.\gradlew.bat installDebugRun
```

## What's Included

- **MainActivity.kt** - Compose-based Wear OS UI with navigation
- **Theme.kt** - Material Design 3 theme for watches
- **build.gradle** - Dependencies and build configuration
- **AndroidManifest.xml** - App configuration

## Navigation

The starter app has two screens:
- **Home** - Shows button to navigate to Settings
- **Settings** - Shows button to return to Home
- Swipe left to dismiss screens (standard Wear OS gesture)

## Next Steps

1. ✅ Project initialized and ready
2. 📱 Install Android Studio
3. 🔧 Open project and sync Gradle
4. ⌚ Create Wear OS emulator
5. 🚀 Run the app!

## Troubleshooting

**"gradlew not found"**
- Android Studio will create it when you sync Gradle

**"Emulator not starting"**
- Ensure virtualization is enabled in your BIOS
- Check ANDROID_HOME is set correctly
- Try: `emulator -list-avds` to list available emulators

**"Build fails with SDK errors"**
- Make sure Android SDK API 30+ is installed
- Use Android Studio SDK Manager: Tools → SDK Manager

**"App crashes on launch"**
- Check Logcat in Android Studio for error details
- Ensure target API matches your emulator API

## Resources

- [Wear OS Developer Guide](https://developer.android.com/wear)
- [Jetpack Compose for Wear](https://developer.android.com/wear/compose)
- [Android Emulator](https://developer.android.com/studio/run/emulator)
