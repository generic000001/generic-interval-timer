#!/bin/bash
# Pixel Watch Emulator Setup Script

echo "========================================"
echo "Interval Phase Timer - Emulator Setup"
echo "========================================"
echo ""

# Check if Android SDK is installed
if [ -z "$ANDROID_HOME" ]; then
    echo "ERROR: ANDROID_HOME environment variable not set"
    echo "Please install Android Studio or set ANDROID_HOME to your SDK path"
    exit 1
fi

echo "ANDROID_HOME: $ANDROID_HOME"
echo ""

# Create Wear OS emulator
echo "Creating Wear OS emulator..."
$ANDROID_HOME/tools/bin/avdmanager create avd \
    -n "pixel_watch" \
    -k "system-images;android-34;wear;armeabi-v7a" \
    -d "wearos_small_round" \
    -c 512M \
    -f || echo "Note: Emulator may already exist"

echo ""
echo "Emulator setup complete!"
echo ""
echo "To start the emulator, run:"
echo "  $ANDROID_HOME/emulator/emulator -avd pixel_watch &"
echo ""
echo "Then build and run the app:"
echo "  ./gradlew installDebug"
