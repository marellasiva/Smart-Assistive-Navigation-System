package com.example.siva

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import org.tensorflow.lite.task.vision.detector.Detection
import java.util.LinkedList
import kotlin.math.max

class OverlayView(context: Context?, attrs: AttributeSet?) : View(context, attrs) {

    private var results: List<Detection> = LinkedList<Detection>()
    private var boxPaint = Paint()
    private var textPaint = Paint()
    private var scaleFactor: Float = 1f
    private var bounds = RectF()

    init {
        initPaints()
    }

    fun clear() {
        textPaint.reset()
        boxPaint.reset()
        invalidate()
        initPaints()
    }

    private fun initPaints() {
        textPaint.color = Color.WHITE
        textPaint.style = Paint.Style.FILL
        textPaint.textSize = 50f
        textPaint.isAntiAlias = true

        boxPaint.color = Color.GREEN
        boxPaint.strokeWidth = 8F
        boxPaint.style = Paint.Style.STROKE
    }

    override fun draw(canvas: Canvas) {
        super.draw(canvas)

        if (results.isEmpty() || scaleFactor <= 0f) {
            return
        }

        try {
            for (result in results) {
                if (result.categories.isEmpty()) continue
                
                val boundingBox = result.boundingBox

                val top = boundingBox.top * scaleFactor
                val bottom = boundingBox.bottom * scaleFactor
                val left = boundingBox.left * scaleFactor
                val right = boundingBox.right * scaleFactor

                // Draw bounding box
                val drawableRect = RectF(left, top, right, bottom)
                canvas.drawRect(drawableRect, boxPaint)

                // Draw text
                val label = result.categories[0].label
                val score = result.categories[0].score
                val drawableText = "$label ${String.format("%.2f", score)}"
                canvas.drawText(drawableText, left, top - 10, textPaint)
            }
        } catch (e: Exception) {
            android.util.Log.e("OverlayView", "Error drawing: ${e.message}", e)
        }
    }

    fun setResults(
      detectionResults: List<Detection>,
      imageHeight: Int,
      imageWidth: Int,
    ) {
        try {
            results = detectionResults ?: emptyList()

            // Safety checks to prevent division by zero
            if (imageWidth <= 0 || imageHeight <= 0) {
                scaleFactor = 1f
                invalidate()
                return
            }

            // Only calculate scale if view has been measured
            if (width > 0 && height > 0) {
                // PreviewView is in FILL_START mode. Preview is screen height (usually).
                // Image is usually smaller (e.g., 640x480).
                // We need to scale the results to match the screen.
                scaleFactor = max(width * 1f / imageWidth, height * 1f / imageHeight)
            } else {
                scaleFactor = 1f
            }

            invalidate()
        } catch (e: Exception) {
            android.util.Log.e("OverlayView", "Error setting results: ${e.message}", e)
            scaleFactor = 1f
        }
    }
}
