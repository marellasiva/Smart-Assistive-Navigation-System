# Obstacle Warning System for Visually Impaired Users

An Android application that provides real-time obstacle detection and warnings using TensorFlow Lite, designed to assist visually impaired users in navigation.

## Features

- 🎥 **Real-time Object Detection**: Uses TensorFlow Lite for on-device inference
- 🔊 **Audio Warnings**: Text-to-Speech alerts for detected obstacles
- 📳 **Haptic Feedback**: Vibration patterns for different warning levels
- 🎯 **Zone-based Detection**: Focuses on center zone (33%-66% of screen width)
- ⚡ **Performance Optimized**: Runs at 5-10 FPS for battery efficiency
- 🔒 **Privacy First**: All processing happens on-device, no internet required

## Architecture

1. **CameraX**: Captures live video feed (640x480 resolution)
2. **TensorFlow Lite**: Performs object detection on each frame
3. **Danger Analyzer**: Filters and prioritizes detected objects
4. **Feedback System**: Provides TTS and vibration warnings

## Supported Objects

The system detects and warns about:
- Person
- Vehicles (car, bus, truck, motorcycle, bicycle)
- Furniture (chair, dining table)
- Other obstacles in the center zone

## Requirements

- Android 7.0 (API 24) or higher
- Camera support
- TFLite model file (see Setup Instructions)

## Installation

1. Clone or download this project
2. Open in Android Studio
3. Download TFLite model (see `SETUP_INSTRUCTIONS.md`)
4. Place model in `app/src/main/assets/`
5. Build and run

## Usage

1. Launch the app
2. Grant camera permission
3. Point camera forward while walking
4. Listen for audio warnings and feel vibrations
5. Visual overlay shows detected objects (for testing/debugging)

## Warning Types

- **Short Vibration (100ms)**: Object detected in center zone
- **Long Vibration (500ms)**: Object is very close (>30% of screen)
- **Audio**: Spoken warnings like "Person in front", "Vehicle in front"

## Technical Details

- **Framework**: Android (Kotlin)
- **ML Framework**: TensorFlow Lite Task Vision API
- **Camera**: CameraX
- **Model**: EfficientDet Lite0 or SSD MobileNet V1
- **Min SDK**: 24
- **Target SDK**: 34

## Project Structure

```
app/src/main/
├── java/com/example/obstaclewarning/
│   ├── MainActivity.kt          # Main activity, camera setup
│   ├── ObjectDetectorHelper.kt  # TFLite detector wrapper
│   ├── DangerAnalyzer.kt        # Logic for filtering/prioritizing
│   └── OverlayView.kt           # Visual overlay for debugging
├── res/
│   ├── layout/activity_main.xml
│   └── values/
└── assets/                      # Place .tflite model here
```

## License

This project is provided as-is for educational and assistive technology purposes.

## Contributing

Contributions are welcome! Please ensure:
- Code follows Kotlin style guidelines
- All features work offline
- Accessibility is maintained
- Battery usage is optimized

## Support

For issues or questions:
1. Check `SETUP_INSTRUCTIONS.md` for common problems
2. Review Logcat output (filter by "ObjectDetector")
3. Verify model file is correctly placed
