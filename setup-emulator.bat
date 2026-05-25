@echo off
REM Pixel Watch Emulator Setup Script for Windows

echo.
echo ========================================
echo Interval Phase Timer - Emulator Setup
echo ========================================
echo.

REM Check if Android SDK is installed
if "%ANDROID_HOME%"=="" (
    echo ERROR: ANDROID_HOME environment variable not set
    echo.
    echo Please:
    echo 1. Install Android Studio from https://developer.android.com/studio
    echo 2. Set ANDROID_HOME to your SDK path (e.g., C:\Users\YourName\AppData\Local\Android\sdk)
    echo 3. Run this script again
    echo.
    pause
    exit /b 1
)

echo ANDROID_HOME: %ANDROID_HOME%
echo.

REM Create Wear OS emulator
echo Creating Wear OS emulator...
call "%ANDROID_HOME%\tools\bin\avdmanager.bat" create avd ^
    -n "pixel_watch" ^
    -k "system-images;android-34;wear;armeabi-v7a" ^
    -d "wearos_small_round" ^
    -c 512M ^
    -f

echo.
echo ========================================
echo Emulator setup complete!
echo ========================================
echo.
echo To start the emulator:
echo   "%ANDROID_HOME%\emulator\emulator.exe" -avd pixel_watch
echo.
echo Then build and run the app from Android Studio
echo or use: gradlew.bat installDebug
echo.
pause
