package com.example.obstaclewarning

import android.os.SystemClock
import org.tensorflow.lite.task.vision.detector.Detection

/**
 * Data class representing a warning to be issued to the user
 */
data class Warning(
    val message: String,
    val isVeryClose: Boolean
)

/**
 * Analyzes object detections and determines if warnings should be issued
 * 
 * Logic:
 * 1. Filters for high-priority objects (person, vehicles, furniture)
 * 2. Checks if objects are in the center zone (33%-66% of screen width)
 * 3. Calculates proximity based on bounding box size
 * 4. Applies cooldown to prevent spam
 * 5. Generates appropriate warning messages
 */
class DangerAnalyzer {

    // Objects that are considered dangerous/important to detect
    private val HIGH_PRIORITY_LABELS = setOf(
        "person",
        "bicycle",
        "car",
        "bus",
        "truck",
        "motorcycle",
        "chair",
        "dining table"
    )

    // Cooldown management
    private var lastWarningTime = 0L
    private var lastWarningLabel = ""
    private val COOLDOWN_MS = 2500L // General cooldown between any warnings
    private val REPEAT_COOLDOWN_MS = 4000L // Longer cooldown for same object type

    /**
     * Analyzes detections and returns a warning if needed
     * 
     * @param detections List of detected objects
     * @param imageWidth Width of the image
     * @param imageHeight Height of the image
     * @return Warning object if warning should be issued, null otherwise
     */
    fun analyze(detections: List<Detection>, imageWidth: Int, imageHeight: Int): Warning? {
        val currentTime = SystemClock.elapsedRealtime()

        // Step 1: Filter for relevant objects (high priority + confidence > 0.5)
        val relevantDetections = detections.filter { detection ->
            val label = detection.categories[0].label.lowercase()
            detection.categories[0].score > 0.5f && (label in HIGH_PRIORITY_LABELS)
        }

        if (relevantDetections.isEmpty()) return null

        // Step 2: Define center zone (33% to 66% of screen width)
        // This focuses on objects directly in front of the user
        val zoneMinX = imageWidth * 0.33f
        val zoneMaxX = imageWidth * 0.66f

        // Step 3: Find the most dangerous object in the center zone
        // Priority: largest object (closest) in center zone
        var priorityDetection: Detection? = null
        var maxArea = 0f

        for (detection in relevantDetections) {
            val box = detection.boundingBox
            val centerX = box.centerX()

            // Check if object is in center zone
            if (centerX in zoneMinX..zoneMaxX) {
                val area = box.width() * box.height()
                if (area > maxArea) {
                    maxArea = area
                    priorityDetection = detection
                }
            }
        }

        if (priorityDetection == null) return null

        val label = priorityDetection.categories[0].label
        
        // Step 4: Calculate closeness/proximity
        // Objects covering >30% of screen are considered "very close"
        val imageArea = (imageWidth * imageHeight).toFloat()
        val coverageRatio = maxArea / imageArea
        val isVeryClose = coverageRatio > 0.30f

        // Step 5: Cooldown logic to prevent spam
        if (currentTime - lastWarningTime < COOLDOWN_MS) {
            return null
        }
        
        // Longer cooldown if it's the same object type
        if (label == lastWarningLabel && currentTime - lastWarningTime < REPEAT_COOLDOWN_MS) {
            return null
        }

        // Update cooldown timers
        lastWarningTime = currentTime
        lastWarningLabel = label

        // Step 6: Generate warning message
        val normalized = label.lowercase()
        val message = when {
            normalized == "person" -> "Person in front"
            normalized == "bicycle" -> "Bicycle in front"
            normalized in setOf("car", "bus", "truck", "motorcycle") -> "Vehicle in front"
            normalized in setOf("chair", "dining table") -> "Obstacle ahead"
            else -> "Obstacle ahead"
        }
        
        return Warning(message, isVeryClose)
    }
}
