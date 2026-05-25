# Android Studio Installation Guide

Unfortunately, I cannot directly download Android Studio due to network restrictions in this environment. However, I've prepared everything you need to install it yourself.

## Step 1: Download Android Studio

### Download Link
👉 **https://developer.android.com/studio**

Choose: **Windows** (approx 950 MB)

Or direct link:
https://redirector.gstatic.com/edgedl/android/studio/install/2024.1.2.11/android-studio-2024.1.2.11-windows.exe

## Step 2: Run the Installer

1. Double-click the downloaded `.exe` file
2. Click **Next** through the setup wizard
3. **Choose installation path** (default is fine):
   ```
   C:\Program Files\Android\Android Studio
   ```
4. Click **Install**
5. Wait for installation to complete (5-15 minutes)
6. Click **Finish**

## Step 3: Configure Android Studio

When you first launch Android Studio:

1. **Welcome screen** → Click **Next**
2. **Install Type** → Select **Standard** (recommended)
3. **SDK Components Setup** → Keep defaults, click **Next**
4. **Accept Licenses** → Click **I Agree** on all
5. **Emulator Settings** → Click **Next**
6. Click **Finish** to download and install SDKs

This downloads:
- Android SDK (API 34)
- Android Emulator
- Build Tools
- Wear OS images

⏱️ **This takes 10-20 minutes depending on your internet speed**

## Step 4: Set Environment Variables

After installation completes:

### Open Environment Variables:
- Press `Win + X` → Select **System**
- Click **Advanced system settings**
- Click **Environment Variables...**

### Add ANDROID_HOME:
1. Under "User variables", click **New...**
2. Variable name: `ANDROID_HOME`
3. Variable value: `C:\Users\YourUsername\AppData\Local\Android\sdk`
4. Click **OK** three times

### Verify:
Open PowerShell and run:
```powershell
echo $env:ANDROID_HOME
```

Should output your SDK path.

## Step 5: Open Your Pixel Watch Project

1. Launch Android Studio
2. Click **File** → **Open**
3. Navigate to:
   ```
   D:\source\copilot-worktrees\generic-interval-timer\generic000001-jubilant-tribble
   ```
4. Click **OK**
5. Wait for Gradle to sync (first time takes 5-10 minutes)

## Step 6: Create Wear OS Emulator

In Android Studio:

1. Click **Tools** → **Device Manager**
2. Click **Create Virtual Device**
3. Select **Wear OS** category (left sidebar)
4. Choose **Wear OS Small Round** (or Round if available)
5. Click **Next**
6. Select **API Level 34** or later
7. Click **Next**
8. Name it: `pixel_watch`
9. Click **Finish**

Wait for the system image to download.

## Step 7: Run the App

1. Start the emulator:
   - In Device Manager, click the ▶️ button next to your emulator
   - Wait for it to fully boot (showing home screen)

2. Build and run the app:
   - Click the green ▶️ **Run** button in Android Studio
   - Select your running emulator
   - Click **OK**

3. Wait for the app to install and launch!

## ✅ Troubleshooting

### "Gradle sync failed"
- Click **File** → **Sync Project with Gradle Files**
- If that fails, click **File** → **Invalidate Caches...** → **Invalidate and Restart**

### "Emulator won't start"
- Ensure **Virtualization is enabled** in BIOS:
  - Windows 11: Settings → System → About → Check "Virtual machine platform"
  - Windows 10: Settings → Apps → Programs and Features → Turn Windows features on/off → Check "Hyper-V"
  - Restart your computer
  
### "No SDKs installed"
- Go to **Tools** → **SDK Manager**
- Select **SDK Platforms** tab
- Check "API 34" and any other APIs you want
- Click **Apply** → **OK**

### "No Wear OS system image"
- Go to **Tools** → **SDK Manager**
- Select **SDK Tools** tab
- Check "Wear OS System Images"
- Click **Apply** → **OK**

## 📱 Once Running

Your Pixel Watch app will display:
- **Home Screen** with a button to navigate to Settings
- **Settings Screen** with a button to go back
- Swipe left to dismiss screens

## Next Commands After Install

Once Android Studio and emulator are set up:

```powershell
cd D:\source\copilot-worktrees\generic-interval-timer\generic000001-jubilant-tribble

# Build the app
.\gradlew.bat assembleDebug

# Install on emulator
.\gradlew.bat installDebug

# Install and run
.\gradlew.bat installDebugRun
```

---

**Estimated total time: 30-45 minutes** for first-time setup

Good luck! 🚀
