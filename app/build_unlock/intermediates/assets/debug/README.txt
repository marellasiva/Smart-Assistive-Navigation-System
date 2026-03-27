To run this application, you must download a TFLite object detection model.

QUICK SETUP:
============

Option 1: Download EfficientDet Lite0 (Recommended - Smaller & Faster)
-----------------------------------------------------------------------
1. Visit: https://www.kaggle.com/models/tensorflow/efficientdet-lite0/frameworks/tfLite
2. Download the model file (should be named like "lite-model_efficientdet_lite0_1.tflite")
3. Rename it to: efficientdet_lite0.tflite
4. Place it in this directory: app/src/main/assets/

Option 2: Download SSD MobileNet V1 (Alternative)
---------------------------------------------------
1. Visit: https://www.kaggle.com/models/tensorflow/ssd-mobilenet-v1/tfLite/metadata
2. Download the model file (should be named like "lite-model_ssd_mobilenet_v1_1_metadata_2.tflite")
3. Rename it to: ssd_mobilenet_v1_1_metadata_1.tflite
4. Place it in this directory: app/src/main/assets/

Option 3: Use TensorFlow Hub (Direct Download)
-----------------------------------------------
1. Visit: https://tfhub.dev/tensorflow/lite-model/ssd_mobilenet_v1/1/metadata/1
2. Click "Download" to get the .tflite file
3. Rename to: ssd_mobilenet_v1_1_metadata_1.tflite
4. Place it in this directory: app/src/main/assets/

VERIFICATION:
=============
After placing the model file, rebuild the app. The app will automatically detect
and load the model. Check Logcat for "ObjectDetector" logs to verify successful loading.

SUPPORTED MODELS:
=================
- efficientdet_lite0.tflite (preferred)
- ssd_mobilenet_v1_1_metadata_1.tflite
- ssd_mobilenet_v1.tflite
- Any .tflite file with metadata will work
