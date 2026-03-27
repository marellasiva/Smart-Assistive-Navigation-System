========================================
TFLite Model Setup Instructions
========================================

This folder must contain a TensorFlow Lite object detection model file.

REQUIRED: Download and place a .tflite model file here.

========================================
RECOMMENDED MODEL
========================================

Model: EfficientDet Lite0
URL: https://storage.googleapis.com/download.tensorflow.org/models/tflite/efficientdet_lite0.tflite
Filename: efficientdet_lite0.tflite
Size: ~6-7 MB

========================================
ALTERNATIVE MODELS
========================================

1. SSD MobileNet V1 (with metadata)
   URL: https://tfhub.dev/tensorflow/lite-model/ssd_mobilenet_v1/1/metadata/1
   Filename: ssd_mobilenet_v1_1_metadata_1.tflite

2. SSD MobileNet V1 (basic)
   Filename: ssd_mobilenet_v1.tflite

========================================
QUICK SETUP
========================================

Option 1: Use download script
- Windows: Run download_model.bat
- Linux/Mac: Run bash download_model.sh
- Python: Run python download_model.py

Option 2: Manual download
1. Visit one of the URLs above
2. Download the .tflite file
3. Rename to one of the preferred names
4. Place in this folder (app/src/main/assets/)
5. Rebuild the project

========================================
VERIFICATION
========================================

After placing the model file:
1. Rebuild the project in Android Studio
2. Run the app
3. Check Logcat for "Model loaded successfully"

If you see "No detection model found":
- Verify file is in app/src/main/assets/
- Check file name matches expected names
- Ensure file extension is .tflite
- Rebuild project after adding file

========================================
