@rem This is a wrapper script for Windows
@setlocal enableextensions enabledelayedexpansion
set APP_BASE_NAME=%~dp0..
set GRADLE_EXIT_CONSOLE=
set DIRNAME=%~dp0
if "%DIRNAME%" == "" set DIRNAME=.
set APP_HOME=%DIRNAME%\..
if exist "%APP_HOME%\gradle\wrapper\gradle-wrapper.jar" (
    echo Gradle wrapper found
) else (
    echo ERROR: Gradle wrapper JAR not found
    echo Please download Android Studio or install Gradle manually
    exit /b 1
)
