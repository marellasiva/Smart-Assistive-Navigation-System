package com.example.siva

import android.os.SystemClock
import android.util.Log
import org.tensorflow.lite.task.vision.detector.Detection

/**
 * Data class representing a warning for both Indoor and Outdoor environments
 */
data class Warning(
    val message: String,
    val isVeryClose: Boolean,
    val label: String,
    val priority: Int
)

class DangerAnalyzer {

    // OUTDOOR & INDOOR THRESHOLDS
    // Lower value = Detects further away (High sensitivity)
    // Higher value = Detects only when close (Low sensitivity)
    
    private val VEHICLE_WARN = 0.03f   
    private val VEHICLE_DANGER = 0.25f
    
    private val PERSON_WARN = 0.08f
    private val PERSON_DANGER = 0.35f
    
    // Increased sensitivity for Stairs
    private val STAIRS_WARN = 0.02f
    private val STAIRS_DANGER = 0.15f

    private val ANIMAL_WARN = 0.07f
    private val ANIMAL_DANGER = 0.25f

    private val OBSTACLE_WARN = 0.12f
    private val OBSTACLE_DANGER = 0.40f

    private val OBJECT_WARN = 0.18f
    private val OBJECT_DANGER = 0.45f

    private var lastWarningTime = 0L
    private var lastWarningLabel = ""
    private var lastWarningWasVeryClose = false
    
    private val COOLDOWN_MS = 1500L // Faster response for safety
    private val MIN_TRANSITION_MS = 400L

    fun analyze(detections: List<Detection>, imageWidth: Int, imageHeight: Int): Warning? {
        val currentTime = SystemClock.elapsedRealtime()
        if (detections.isEmpty()) return null

        // Wider detection zone (0.05 to 0.95)
        val zoneMinX = imageWidth * 0.05f
        val zoneMaxX = imageWidth * 0.95f

        var bestWarning: Warning? = null

        for (detection in detections) {
            val category = detection.categories.firstOrNull() ?: continue
            val label = category.label.lowercase()
            val score = category.score
            
            // Lowered score threshold to 0.35 to match the detector's capability
            if (score < 0.35f) continue

            val box = detection.boundingBox
            if (box.centerX() < zoneMinX || box.centerX() > zoneMaxX) continue

            val coverageRatio = (box.width() * box.height()) / (imageWidth * imageHeight).toFloat()
            val (baseMessage, warnThresh, dangerThresh, priority) = mapLabelToCategory(label)

            val isVeryClose = coverageRatio > dangerThresh
            val isWarn = coverageRatio > warnThresh

            if (isWarn) {
                val currentWarning = Warning(
                    message = if (isVeryClose) "$baseMessage very close" else "$baseMessage ahead",
                    isVeryClose = isVeryClose,
                    label = baseMessage,
                    priority = if (isVeryClose) priority + 10 else priority
                )

                if (bestWarning == null || currentWarning.priority > bestWarning!!.priority) {
                    bestWarning = currentWarning
                }
            }
        }

        if (bestWarning == null) return null

        val timeSinceLast = currentTime - lastWarningTime
        val shouldWarn = when {
            bestWarning.label != lastWarningLabel -> timeSinceLast > MIN_TRANSITION_MS
            bestWarning.isVeryClose && !lastWarningWasVeryClose -> true
            else -> timeSinceLast > COOLDOWN_MS
        }

        if (!shouldWarn) return null

        lastWarningTime = currentTime
        lastWarningLabel = bestWarning.label
        lastWarningWasVeryClose = bestWarning.isVeryClose

        return bestWarning
    }

    private fun mapLabelToCategory(label: String): DataTuple {
        return when {
            label.contains("car") || label.contains("bus") || label.contains("truck") ||
            label.contains("motor") || label.contains("bike") || label.contains("cycle") ||
            label.contains("vehicle") || label.contains("train") || label.contains("airplane") ->
                DataTuple("Vehicle", VEHICLE_WARN, VEHICLE_DANGER, 5)
                
            label.contains("person") || label.contains("human") || label.contains("man") || label.contains("woman") ->
                DataTuple("Person", PERSON_WARN, PERSON_DANGER, 4)
                
            label.contains("stair") || label.contains("step") || label.contains("escalator") ->
                DataTuple("Stairs", STAIRS_WARN, STAIRS_DANGER, 3)

            label.contains("dog") || label.contains("cat") || label.contains("horse") ||
            label.contains("cow") || label.contains("sheep") || label.contains("bird") ||
            label.contains("animal") ->
                DataTuple("Animal", ANIMAL_WARN, ANIMAL_DANGER, 2)

            label.contains("wall") || label.contains("door") || label.contains("pillar") ||
            label.contains("pole") || label.contains("post") || label.contains("sign") ||
            label.contains("traffic light") || label.contains("hydrant") || label.contains("tree") ||
            label.contains("bench") || label.contains("parking meter") || label.contains("trash") ->
                DataTuple("Obstacle", OBSTACLE_WARN, OBSTACLE_DANGER, 1)

            else -> DataTuple("Object", OBJECT_WARN, OBJECT_DANGER, 0)
        }
    }

    private data class DataTuple(val msg: String, val warn: Float, val danger: Float, val priority: Int)
}