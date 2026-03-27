# Indian Currency Detection Module

## Overview
This document describes the implementation of Indian currency detection for blind users using image classification with TensorFlow Lite.

## Architecture

### Core Components

1. **CurrencyDetector.kt** - Main currency classification module
2. **MainActivity Integration** - Mode switching and UI controls
3. **Voice Feedback System** - TTS announcements for currency denominations

## Supported Denominations

- ₹10 - "Ten rupees"
- ₹20 - "Twenty rupees" 
- ₹50 - "Fifty rupees"
- ₹100 - "One hundred rupees"
- ₹200 - "Two hundred rupees"
- ₹500 - "Five hundred rupees"
- ₹2000 - "Two thousand rupees"

## Technical Implementation

### Image Classification Approach
- Uses TensorFlow Lite Image Classifier
- Input size: 224x224 pixels (standard for mobile models)
- Preprocessing: Resize with bilinear interpolation
- Confidence threshold: 70% minimum
- Cooldown period: 3 seconds between announcements

### Mode Switching Logic
```
Normal Mode (Default):
- Object detection active
- Currency detection paused
- Standard obstacle warnings

Currency Mode (Activated):
- Object detection paused
- Currency classification active
- Voice announcements for denominations
```

### Integration Points

#### MainActivity Modifications:
1. Added `CurrencyDetector` instance
2. Added mode tracking variables (`isCurrencyMode`)
3. Modified `detectObjects()` to route frames appropriately
4. Added toggle button in UI layout
5. Implemented callback methods for currency detection

#### UI Elements:
- Currency mode toggle button (bottom-right corner)
- Visual indicator (sensor changes color: blue for currency mode)
- Vibration feedback for successful detection
- Toast notifications for mode changes

## Voice Commands Structure

### Fixed Announcements:
- "Ten rupees"
- "Twenty rupees"
- "Fifty rupees" 
- "One hundred rupees"
- "Two hundred rupees"
- "Five hundred rupees"
- "Two thousand rupees"

### Rules:
- Speak only denomination name
- No confidence percentages
- No repeated announcements (3-second cooldown)
- Different note triggers immediate announcement

## Performance Characteristics

### Offline Processing:
- Fully on-device inference
- No internet connectivity required
- Privacy-preserving (no cloud upload)

### Efficiency Metrics:
- Low latency classification (<200ms typical)
- Battery optimized (100ms frame interval)
- Minimal CPU usage (4 threads max)

## Implementation Status

### Completed Components:
✅ CurrencyDetector class with TFLite integration
✅ Mode switching logic in MainActivity
✅ UI toggle button and visual indicators
✅ Voice announcement system
✅ Confidence filtering and cooldown logic

### Pending Items:
⚠️ Actual currency classification model needs training
⚠️ Model file placement in assets directory
⚠️ Final testing with real Indian currency notes

## Model Requirements

### Expected Model Specifications:
- Format: TensorFlow Lite (.tflite)
- Input: 224x224 RGB images
- Output: 7 classes (₹10, ₹20, ₹50, ₹100, ₹200, ₹500, ₹2000)
- Labels: Integer indices mapped to denominations
- Size: <5MB for mobile deployment

### Training Recommendations:
- Dataset: 1000+ images per denomination
- Variations: Different lighting, angles, conditions
- Augmentation: Rotation, brightness, contrast adjustments
- Validation: Test with worn/damaged notes

## Usage Instructions

### For End Users:
1. Launch the app (starts in normal object detection mode)
2. Press "Currency Mode" button to switch modes
3. Point camera at single currency note
4. Listen for voice announcement of denomination
5. Press button again to return to object detection

### For Developers:
1. Place trained `.tflite` model in `app/src/main/assets/`
2. Name file: `currency_classifier.tflite`
3. Build and test with sample currency images
4. Adjust confidence thresholds as needed

## Error Handling

### Common Scenarios:
- **Model not found**: Falls back to simulated detection
- **Low confidence**: Ignores results below 70% threshold
- **Same note repeated**: Cooldown prevents spamming
- **Multiple notes**: Designed for single-note detection only

## Future Enhancements

### Potential Improvements:
- Multi-note detection capability
- Damaged note recognition
- Orientation-independent detection
- Additional currencies support
- Custom confidence thresholds per denomination

## Testing Protocol

### Verification Steps:
1. Confirm mode switching works correctly
2. Test voice announcements for all denominations
3. Verify cooldown timing prevents repetition
4. Check visual and haptic feedback
5. Validate performance with various lighting conditions
6. Test with actual Indian currency notes

---

*This module maintains full compatibility with existing object detection features while providing independent currency identification capabilities.*