# Setup Instructions - Obstacle Warning System

## Step 1: Download TFLite Model

The app requires a TFLite object detection model. Download one of the following:

### Option 1: EfficientDet Lite0 (Recommended)
- **URL**: https://storage.googleapis.com/download.tensorflow.org/models/tflite/efficientdet_lite0.tflite
- **Save as**: `efficientdet_lite0.tflite`
- **Size**: ~6-7 MB

### Option 2: SSD MobileNet V1
- **URL**: https://tfhub.dev/tensorflow/lite-model/ssd_mobilenet_v1/1/metadata/1
- **Save as**: `ssd_mobilenet_v1_1_metadata_1.tflite`

### Option 3: Use Download Script
Run the provided download script:
- Windows: `download_model.bat`
- Linux/Mac: `bash download_model.sh`
- Python: `python download_model.py`

## Step 2: Place Model File

1. Navigate to: `app/src/main/assets/`
2. If folder doesn't exist, create it
3. Copy the downloaded `.tflite` file to this folder
4. Ensure the file is named correctly (see Option 1 or 2 above)

## Step 3: Build and Run

1. Open project in Android Studio
2. Wait for Gradle sync
3. Connect Android device or start emulator
4. Click Run (▶️) button
5. Grant camera permission when prompted

## Step 4: Verify

Check Logcat (filter by "ObjectDetector"):
- ✅ "Model loaded successfully"
- ✅ "Detection completed: X objects found"

## Troubleshooting

### "No detection model found"
- Verify file is in `app/src/main/assets/`
- Check file name matches expected names
- Rebuild project after adding file

### Camera permission denied
- Go to Settings → Apps → [Your App] → Permissions → Enable Camera

### Build errors
- File → Invalidate Caches → Invalidate and Restart
- Build → Clean Project → Rebuild Project
