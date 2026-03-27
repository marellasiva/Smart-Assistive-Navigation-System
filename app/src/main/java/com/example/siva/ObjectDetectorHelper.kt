package com.example.siva

import android.content.Context
import android.graphics.Bitmap
import android.os.SystemClock
import android.util.Log
import org.tensorflow.lite.gpu.CompatibilityList
import org.tensorflow.lite.support.image.ImageProcessor
import org.tensorflow.lite.support.image.TensorImage
import org.tensorflow.lite.task.core.BaseOptions
import org.tensorflow.lite.task.vision.detector.Detection
import org.tensorflow.lite.task.vision.detector.ObjectDetector

/**
 * Helper class for TensorFlow Lite Object Detection
 * 
 * Handles:
 * - Model loading from assets
 * - Detection configuration (CPU/GPU, threads, threshold)
 * - Image preprocessing
 * - Detection execution
 */
class ObjectDetectorHelper(
    var threshold: Float = 0.30f,  // Lower threshold for better architectural detection
    var numThreads: Int = 4,       // Increased threads for better performance
    var maxResults: Int = 15,      // Increased to detect more objects
    var currentDelegate: Int = DELEGATE_CPU,
    val context: Context,
    val objectDetectorListener: DetectorListener?
) {

    private var objectDetector: ObjectDetector? = null
    
    // Preferred model names (in order of preference)
    private val preferredNames = listOf(
        "efficientdet_lite0.tflite",
        "ssd_mobilenet_v1_1_metadata_1.tflite",
        "ssd_mobilenet_v1.tflite"
    )

    init {
        setupObjectDetector()
    }

    fun clearObjectDetector() {
        objectDetector = null
    }

    fun setupObjectDetector() {
        val optionsBuilder = ObjectDetector.ObjectDetectorOptions.builder()
            .setScoreThreshold(threshold)
            .setMaxResults(maxResults)

        val baseOptionsBuilder = BaseOptions.builder().setNumThreads(numThreads)

        // Configure delegate (CPU or GPU)
        when (currentDelegate) {
            DELEGATE_CPU -> {
                // Default CPU execution
                Log.d("ObjectDetector", "Using CPU delegate")
            }
            DELEGATE_GPU -> {
                if (CompatibilityList().isDelegateSupportedOnThisDevice) {
                    baseOptionsBuilder.useGpu()
                    Log.d("ObjectDetector", "Using GPU delegate")
                } else {
                    objectDetectorListener?.onError("GPU not supported on this device")
                    Log.w("ObjectDetector", "GPU not supported, falling back to CPU")
                }
            }
        }

        optionsBuilder.setBaseOptions(baseOptionsBuilder.build())

        try {
            // Find model file in assets
            val assets = listAssets()
            Log.d("ObjectDetector", "Available assets: ${assets.joinToString()}")
            
            val anyTflite = assets.firstOrNull { it.lowercase().endsWith(".tflite") }
            val selected = preferredNames.firstOrNull { it in assets } ?: anyTflite
            
            if (selected == null) {
                val errorMsg = "No detection model found in assets. " +
                        "Please download a TFLite model (e.g., efficientdet_lite0.tflite) " +
                        "and place it in app/src/main/assets/"
                Log.e("ObjectDetector", errorMsg)
                objectDetectorListener?.onError(errorMsg)
                return
            }
            
            Log.d("ObjectDetector", "Loading model: $selected")
            objectDetector = ObjectDetector.createFromFileAndOptions(
                context,
                selected,
                optionsBuilder.build()
            )
            Log.d("ObjectDetector", "Model loaded successfully")
        } catch (e: Exception) {
            val errorMsg = "ObjectDetector failed to initialize: ${e.message}"
            Log.e("ObjectDetector", errorMsg, e)
            objectDetectorListener?.onError(errorMsg)
        }
    }

    /**
     * Perform object detection on the given bitmap
     * 
     * @param image Bitmap to analyze
     * @param imageRotation Rotation degrees (currently not used but kept for compatibility)
     */
    fun detect(image: Bitmap, imageRotation: Int) {
        if (objectDetector == null) {
            Log.w("ObjectDetector", "Detector is null, attempting to setup...")
            setupObjectDetector()
            if (objectDetector == null) {
                Log.e("ObjectDetector", "Cannot detect: detector is still null after setup")
                return
            }
        }

        val inferenceTime = SystemClock.uptimeMillis()

        // Preprocess image for TensorFlow Lite
        val imageProcessor = ImageProcessor.Builder()
            .build()

        val tensorImage = imageProcessor.process(TensorImage.fromBitmap(image))

        // Perform detection
        val results = objectDetector?.detect(tensorImage)
        
        val elapsedTime = SystemClock.uptimeMillis() - inferenceTime
        
        Log.d("ObjectDetector", "Detection completed: ${results?.size ?: 0} objects found in ${elapsedTime}ms")
        
        // Notify listener with results
        objectDetectorListener?.onResults(results, elapsedTime, tensorImage.height, tensorImage.width)
    }

    private fun listAssets(): List<String> {
        return try {
            context.assets.list("")?.toList() ?: emptyList()
        } catch (e: Exception) {
            Log.e("ObjectDetector", "Failed to list assets: ${e.message}", e)
            emptyList()
        }
    }

    /**
     * Listener interface for detection results and errors
     */
    interface DetectorListener {
        fun onError(error: String)
        fun onResults(
            results: MutableList<Detection>?,
            inferenceTime: Long,
            imageHeight: Int,
            imageWidth: Int
        )
    }

    companion object {
        const val DELEGATE_CPU = 0
        const val DELEGATE_GPU = 1
    }
}
