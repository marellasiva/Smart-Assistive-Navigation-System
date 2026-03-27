# How to Run the Object Detection App

## Prerequisites

Before running the app, make sure you have:

1. **Android Studio** (latest version recommended)
   - Download from: https://developer.android.com/studio
   - Includes Android SDK, Gradle, and emulator

2. **Android SDK** (API 24 or higher)
   - Usually installed with Android Studio
   - Check: Tools → SDK Manager

3. **Physical Android Device OR Android Emulator**
   - Device: Enable USB Debugging in Developer Options
   - Emulator: Create via Tools → Device Manager in Android Studio

## Step-by-Step Instructions

### Step 1: Open the Project

1. Launch **Android Studio**
2. Click **"Open"** or **File → Open**
3. Navigate to the project folder: `c:\Users\Dell\Downloads\siva`
4. Click **OK** to open the project
5. Wait for Gradle sync to complete (may take a few minutes on first open)

### Step 2: Download the TFLite Model (REQUIRED)

**⚠️ IMPORTANT**: The app will not work without a model file!

#### Option A: Using Python Script (Recommended)
```bash
# Open terminal in Android Studio (View → Tool Windows → Terminal)
# Or use Command Prompt/PowerShell in the project root
python download_model.py
```

#### Option B: Manual Download
1. Visit: https://www.kaggle.com/models/tensorflow/efficientdet-lite0/frameworks/tfLite
2. Download the `.tflite` file
3. Rename it to: `efficientdet_lite0.tflite`
4. Copy it to: `app/src/main/assets/` folder
   - Create the `assets` folder if it doesn't exist

#### Option C: Direct Download
Download from:
- EfficientDet Lite0: https://storage.googleapis.com/download.tensorflow.org/models/tflite/efficientdet_lite0.tflite
- Save as: `app/src/main/assets/efficientdet_lite0.tflite`

### Step 3: Verify Model File

Check that the file exists:
- Path: `app/src/main/assets/efficientdet_lite0.tflite` (or similar `.tflite` file)
- File size should be around 2-10 MB

### Step 4: Connect Device or Start Emulator

#### Using Physical Device:
1. Enable **Developer Options** on your Android device:
   - Go to Settings → About Phone
   - Tap "Build Number" 7 times
2. Enable **USB Debugging**:
   - Settings → Developer Options → USB Debugging (ON)
3. Connect device via USB
4. Accept the USB debugging prompt on your device

#### Using Emulator:
1. In Android Studio: **Tools → Device Manager**
2. Click **"Create Device"** (if no emulator exists)
3. Select a device (e.g., Pixel 5)
4. Download a system image (API 24 or higher)
5. Click **Finish**
6. Click the **Play** button to start the emulator

### Step 5: Build and Run

#### Method 1: Using Android Studio UI
1. Select your device/emulator from the device dropdown (top toolbar)
2. Click the **Green Play Button** (▶️) or press `Shift + F10`
3. Wait for the build to complete
4. The app will install and launch automatically

#### Method 2: Using Gradle Commands
```bash
# In terminal (Android Studio terminal or Command Prompt)
# Windows:
gradlew.bat assembleDebug
gradlew.bat installDebug

# Linux/Mac:
./gradlew assembleDebug
./gradlew installDebug
```

#### Method 3: Using ADB (if app is already built)
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n com.example.siva/.MainActivity
```

### Step 6: Grant Permissions

When the app launches:
1. **Camera Permission**: The app will request camera permission
2. Click **"Allow"** when prompted
3. If denied, go to: Settings → Apps → Siva → Permissions → Camera → Allow

### Step 7: Verify It's Working

1. **Check Logcat** (View → Tool Windows → Logcat):
   - Filter by tag: `ObjectDetector`
   - Look for:
     - `"Available assets: ..."` - Shows model file found
     - `"Loading model: efficientdet_lite0.tflite"` - Model loading
     - `"Model loaded successfully"` - ✅ Success!
     - `"Detection completed: X objects found"` - Detection working

2. **Visual Check**:
   - Camera preview should appear
   - Green bounding boxes around detected objects
   - Text labels showing object names and confidence scores

3. **Audio/Haptic Feedback**:
   - TTS should speak warnings (e.g., "Person in front")
   - Device should vibrate when objects detected

## Troubleshooting

### "No detection model found in assets"
- **Solution**: Download the model file (Step 2)
- Verify file is in `app/src/main/assets/`
- Rebuild the project after adding the file

### "Camera permission denied"
- **Solution**: Go to Settings → Apps → Siva → Permissions → Enable Camera

### "ObjectDetector failed to init"
- **Solution**: 
  - Check Logcat for detailed error
  - Verify model file is valid (not corrupted)
  - Try downloading a different model

### Build Errors
- **Solution**: 
  - File → Invalidate Caches → Invalidate and Restart
  - Build → Clean Project
  - Build → Rebuild Project

### Gradle Sync Failed
- **Solution**:
  - Check internet connection (needed to download dependencies)
  - File → Settings → Build → Gradle → Use Gradle from: (select wrapper)
  - Try: File → Sync Project with Gradle Files

### App Crashes on Launch
- **Solution**:
  - Check Logcat for crash logs
  - Verify Android SDK is properly installed
  - Ensure device/emulator has API 24 or higher

## Quick Command Reference

```bash
# Build debug APK
gradlew.bat assembleDebug          # Windows
./gradlew assembleDebug             # Linux/Mac

# Install on connected device
gradlew.bat installDebug            # Windows
./gradlew installDebug              # Linux/Mac

# Run tests
gradlew.bat test                    # Windows
./gradlew test                      # Linux/Mac

# Clean build
gradlew.bat clean                   # Windows
./gradlew clean                     # Linux/Mac
```

## Project Structure

```
siva/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── assets/          ← Place .tflite model here
│   │       ├── java/com/example/siva/
│   │       │   ├── MainActivity.kt
│   │       │   ├── ObjectDetectorHelper.kt
│   │       │   ├── DangerAnalyzer.kt
│   │       │   └── OverlayView.kt
│   │       └── res/             ← Layouts, resources
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── gradlew / gradlew.bat
```

## Need Help?

- Check `FIXES_APPLIED.md` for technical details
- Check `app/src/main/assets/README.txt` for model download info
- Check Logcat for runtime errors and debug information
