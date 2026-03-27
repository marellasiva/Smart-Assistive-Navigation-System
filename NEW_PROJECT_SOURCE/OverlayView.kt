package com.example.obstaclewarning

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import org.tensorflow.lite.task.vision.detector.Detection
import kotlin.math.max

/**
 * Custom View that overlays bounding boxes and labels on detected objects
 * 
 * Used for visual debugging and testing. In production, this could be
 * hidden or made optional for visually impaired users.
 */
class OverlayView(context: Context?, attrs: AttributeSet?) : View(context, attrs) {

    private var results: List<Detection> = emptyList()
    private var boxPaint = Paint()
    private var textPaint = Paint()
    private var scaleFactor: Float = 1f

    init {
        initPaints()
    }

    fun clear() {
        results = emptyList()
        invalidate()
    }

    private fun initPaints() {
        // Text paint for labels
        textPaint.color = Color.WHITE
        textPaint.style = Paint.Style.FILL
        textPaint.textSize = 50f
        textPaint.isAntiAlias = true
        textPaint.setShadowLayer(5f, 0f, 0f, Color.BLACK)

        // Box paint for bounding boxes
        boxPaint.color = Color.GREEN
        boxPaint.strokeWidth = 8F
        boxPaint.style = Paint.Style.STROKE
        boxPaint.isAntiAlias = true
    }

    override fun draw(canvas: Canvas) {
        super.draw(canvas)

        // Draw bounding boxes and labels for each detection
        for (result in results) {
            val boundingBox = result.boundingBox

            // Scale coordinates to match screen size
            val top = boundingBox.top * scaleFactor
            val bottom = boundingBox.bottom * scaleFactor
            val left = boundingBox.left * scaleFactor
            val right = boundingBox.right * scaleFactor

            // Draw bounding box
            val drawableRect = RectF(left, top, right, bottom)
            canvas.drawRect(drawableRect, boxPaint)

            // Draw label and confidence score
            val label = result.categories[0].label
            val score = result.categories[0].score
            val drawableText = "$label ${String.format("%.2f", score)}"
            canvas.drawText(drawableText, left, top - 10, textPaint)
        }
    }

    /**
     * Update the detection results and recalculate scale factor
     * 
     * @param detectionResults List of detected objects
     * @param imageHeight Height of the original image
     * @param imageWidth Width of the original image
     */
    fun setResults(
        detectionResults: List<Detection>,
        imageHeight: Int,
        imageWidth: Int,
    ) {
        results = detectionResults

        // Calculate scale factor to map image coordinates to screen coordinates
        // PreviewView uses FILL_START scale type, so we use max to ensure full coverage
        scaleFactor = max(width * 1f / imageWidth, height * 1f / imageHeight)

        invalidate() // Trigger redraw
    }
}
