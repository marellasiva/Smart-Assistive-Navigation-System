# Obstacle Warning System for Visually Impaired Users

## High-Level Architecture

The system follows a reactive pipeline architecture:

1.  **Input Source (CameraX)**: 
    - Captures live video feed.
    - Uses `ImageAnalysis` use case to deliver frames to the detector buffer.
    - Optimized resolution (e.g., 640x480) for TFLite performance.

2.  **Processing Unit (TFLite Object Detector)**:
    - Runs on a background thread (Coroutines/Executor).
    - Model: SSD MobileNet V2 or YOLOv8 Nano (Quantized for speed).
    - Input: Bitmap/ByteBuffer from CameraX.
    - Output: List of Bounding Boxes, Classes, and Confidence scores.

3.  **Logic Core (Danger Analyzer)**:
    - **Zone Filtering**: Discards objects not in the CENTER zone (horizontal range 33% - 66%).
    - **Relevance Filtering**: Ignores harmless objects (books, bottles). Keeps dangers (Person, Vehicle, Pole, Stairs).
    - **Proximity Calculation**: Calculates bounding box area vs. screen area. >30% area = "Very Close".
    - **Cooldown Manager**: Prevents spamming. 2-3s delay per object type.

4.  **Feedback Output (TTS & Haptics)**:
    - **TTS**: Speaks "Person in front", "Vehicle ahead".
    - **Vibration**: 
        - Short (100ms): Object detected.
        - Long (500ms): Object dangerously close.

## Detection & Warning Logic Pseudocode

```kotlin
class DangerAnalyzer {
    val DANGER_LABELS = setOf("person", "car", "bicycle", "bus", "truck", "motorcycle", "stop sign", "fire hydrant")
    var lastWarningTime = 0L
    val COOLDOWN_MS = 2500

    fun analyze(detections: List<Detection>, screenWidth: Int, screenHeight: Int): Warning? {
        val centerZoneMinX = screenWidth * 0.33
        val centerZoneMaxX = screenWidth * 0.66
        
        // 1. Filter relevant objects
        val dangerousObjects = detections.filter { 
            it.label in DANGER_LABELS && it.confidence > 0.5 
        }

        // 2. Find critical object in center
        val criticalObject = dangerousObjects.find { obj ->
            val centerX = obj.boundingBox.centerX()
            centerX in centerZoneMinX..centerZoneMaxX
        } ?: return null

        // 3. Calculate size (Closeness)
        val boxArea = criticalObject.boundingBox.width() * criticalObject.boundingBox.height()
        val screenArea = screenWidth * screenHeight
        val coverageRatio = boxArea / screenArea
        
        val isVeryClose = coverageRatio > 0.30

        // 4. Cooldown Check
        val currentTime = System.currentTimeMillis()
        if (currentTime - lastWarningTime < COOLDOWN_MS) return null

        lastWarningTime = currentTime

        // 5. Generate Warning
        return Warning(
            message = "${criticalObject.label} in front",
            vibration = if (isVeryClose) LONG_VIBRATION else SHORT_VIBRATION
        )
    }
}
```

## Best Practices for Accessibility & Safety

1.  **Fail-Safe**: System should vibrate a specific pattern if the camera or model fails, alerting the user they are "flying blind".
2.  **Battery Optimization**: High frame rate processing drains battery. Cap analysis at 5-10 FPS, which is sufficient for walking speed.
3.  **Audio Ducking**: Ensure TTS warnings duck other audio (music/calls) using AudioFocus.
4.  **Thermal Management**: Continuous camera + ML usage generates heat. Monitor thermal status.
5.  **Offline Capability**: The app must work 100% offline (on-device inference).
