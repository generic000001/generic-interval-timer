@echo off
REM Post-Android Studio Installation Setup Script
REM Run this AFTER Android Studio installation and first launch

echo.
echo ========================================
echo Android Studio Post-Install Setup
echo ========================================
echo.

REM Check if ANDROID_HOME is set
if "%ANDROID_HOME%"=="" (
    echo.
    echo ERROR: ANDROID_HOME not set!
    echo Please follow step 4 in INSTALL_ANDROID_STUDIO.md
    echo.
    pause
    exit /b 1
)

echo ANDROID_HOME: %ANDROID_HOME%
echo.

REM Create Wear OS emulator
echo Creating Wear OS emulator "pixel_watch"...
echo.

call "%ANDROID_HOME%\tools\bin\avdmanager.bat" create avd ^
    -n "pixel_watch" ^
    -k "system-images;android-34;wear;armeabi-v7a" ^
    -d "wearos_small_round" ^
    -c 512M ^
    -f

if errorlevel 1 (
    echo.
    echo WARNING: Emulator creation failed or already exists
) else (
    echo.
    echo ✓ Emulator created successfully
)

echo.
echo ========================================
echo Setup Complete!
echo ========================================
echo.
echo Next steps:
echo   1. Open Android Studio
echo   2. Open this project (File > Open)
echo   3. Wait for Gradle sync
echo   4. Start emulator (Tools > Device Manager > Play button)
echo   5. Run app (green Play button)
echo.
pause
