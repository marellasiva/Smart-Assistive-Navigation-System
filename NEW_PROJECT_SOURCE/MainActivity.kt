package com.example.obstaclewarning

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Matrix
import android.os.Build
import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.speech.tts.TextToSpeech
import android.util.Log
import android.util.Size
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import com.example.obstaclewarning.databinding.ActivityMainBinding
import org.tensorflow.lite.task.vision.detector.Detection
import java.util.Locale
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

/**
 * Main Activity for Obstacle Warning System
 * 
 * Features:
 * - Real-time camera feed using CameraX
 * - Object detection using TensorFlow Lite
 * - Audio warnings via Text-to-Speech
 * - Haptic feedback via vibration
 */
class MainActivity : AppCompatActivity(), ObjectDetectorHelper.DetectorListener, TextToSpeech.OnInitListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var objectDetectorHelper: ObjectDetectorHelper
    private lateinit var cameraExecutor: ExecutorService
    private var tts: TextToSpeech? = null
    private var vibrator: Vibrator? = null
    private val dangerAnalyzer = DangerAnalyzer()
    
    // Throttle detection to 10 FPS (100ms interval) for battery optimization
    private var lastAnalysisTime = 0L
    private val analysisIntervalMs = 100L

    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
            if (isGranted) {
                startCamera()
            } else {
                Toast.makeText(this, "Camera permission is required for obstacle detection", Toast.LENGTH_LONG).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initializeServices()
        initializeDetector()
        checkPermissions()
    }

    private fun initializeServices() {
        // Initialize Vibration Service
        vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vibratorManager = getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
            vibratorManager.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        }

        // Initialize Text-to-Speech
        tts = TextToSpeech(this, this)

        // Initialize Camera Executor (single thread for image processing)
        cameraExecutor = Executors.newSingleThreadExecutor()
    }

    private fun initializeDetector() {
        objectDetectorHelper = ObjectDetectorHelper(
            context = this,
            objectDetectorListener = this
        )
    }

    private fun checkPermissions() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            == PackageManager.PERMISSION_GRANTED
        ) {
            startCamera()
        } else {
            requestPermissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale.US)
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Log.e("TTS", "Language not supported")
            } else {
                Log.d("TTS", "Text-to-Speech initialized successfully")
            }
        } else {
            Log.e("TTS", "Text-to-Speech initialization failed")
        }
    }

    private fun startCamera() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(this)

        cameraProviderFuture.addListener({
            try {
                val cameraProvider: ProcessCameraProvider = cameraProviderFuture.get()

                // Setup Preview
                val preview = Preview.Builder()
                    .build()
                    .also {
                        it.setSurfaceProvider(binding.viewFinder.surfaceProvider)
                    }

                // Setup Image Analysis for object detection
                val imageAnalyzer = ImageAnalysis.Builder()
                    .setTargetResolution(Size(640, 480)) // Optimized resolution for TFLite
                    .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                    .setOutputImageFormat(ImageAnalysis.OUTPUT_IMAGE_FORMAT_RGBA_8888)
                    .build()
                    .also {
                        it.setAnalyzer(cameraExecutor) { image ->
                            detectObjects(image)
                        }
                    }

                // Bind use cases to lifecycle
                cameraProvider.unbindAll()
                cameraProvider.bindToLifecycle(
                    this,
                    CameraSelector.DEFAULT_BACK_CAMERA,
                    preview,
                    imageAnalyzer
                )
                
                Log.d("Camera", "Camera started successfully")
            } catch (exc: Exception) {
                Log.e("Camera", "Use case binding failed", exc)
                Toast.makeText(this, "Camera initialization failed: ${exc.message}", Toast.LENGTH_LONG).show()
            }

        }, ContextCompat.getMainExecutor(this))
    }

    private fun detectObjects(imageProxy: ImageProxy) {
        // Convert ImageProxy to Bitmap for TensorFlow Lite
        val bitmap = try {
            imageProxy.toBitmap()
        } catch (e: Exception) {
            Log.e("Camera", "Failed to convert ImageProxy to Bitmap: ${e.message}", e)
            imageProxy.close()
            return
        }

        // Handle image rotation
        val rotationDegrees = imageProxy.imageInfo.rotationDegrees
        val rotatedBitmap = if (rotationDegrees != 0) {
            val matrix = Matrix().apply { postRotate(rotationDegrees.toFloat()) }
            Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true)
        } else {
            bitmap
        }

        // Throttle detection to save battery
        val now = System.currentTimeMillis()
        if (now - lastAnalysisTime >= analysisIntervalMs) {
            lastAnalysisTime = now
            objectDetectorHelper.detect(rotatedBitmap, rotationDegrees)
        }

        imageProxy.close()
    }

    override fun onResults(
        results: MutableList<Detection>?,
        inferenceTime: Long,
        imageHeight: Int,
        imageWidth: Int
    ) {
        runOnUiThread {
            // Update visual overlay (for debugging/testing)
            binding.overlay.setResults(
                results ?: emptyList(),
                imageHeight,
                imageWidth
            )

            // Analyze detections and generate warnings
            results?.let {
                val warning = dangerAnalyzer.analyze(it, imageWidth, imageHeight)
                if (warning != null) {
                    performWarning(warning)
                }
            }
        }
    }

    private fun performWarning(warning: Warning) {
        // Provide audio feedback
        tts?.speak(warning.message, TextToSpeech.QUEUE_FLUSH, null, null)

        // Provide haptic feedback
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val duration = if (warning.isVeryClose) 500L else 100L
            val amplitude = if (warning.isVeryClose) VibrationEffect.DEFAULT_AMPLITUDE else 100
            vibrator?.vibrate(VibrationEffect.createOneShot(duration, amplitude))
        } else {
            @Suppress("DEPRECATION")
            vibrator?.vibrate(if (warning.isVeryClose) 500L else 100L)
        }
    }

    override fun onError(error: String) {
        runOnUiThread {
            Log.e("MainActivity", error)
            Toast.makeText(this, error, Toast.LENGTH_LONG).show()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        cameraExecutor.shutdown()
        tts?.stop()
        tts?.shutdown()
    }
}
