package com.example.security.kashtakaala.data

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import java.io.File
import java.io.FileOutputStream

/**
 * Generates better placeholder images with furniture icons and text
 */
class PlaceholderGenerator(private val context: Context) {
    
    /**
     * Generate a placeholder image with furniture icon and text
     */
    fun generatePlaceholder(furnitureType: String, style: String, material: String, color: String): String {
        val placeholderPath = "${context.filesDir}/placeholders/${furnitureType.lowercase()}_${style.lowercase()}.jpg"
        val placeholderFile = File(placeholderPath)
        
        if (!placeholderFile.exists()) {
            placeholderFile.parentFile?.mkdirs()
            
            // Create a 512x512 bitmap
            val bitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bitmap)
            
            // Background color based on furniture type
            val bgColor = when (furnitureType.lowercase()) {
                "sofa" -> Color.parseColor("#8B4513")
                "bed" -> Color.parseColor("#4169E1")
                "table" -> Color.parseColor("#228B22")
                "chair" -> Color.parseColor("#D2691E")
                "cabinet" -> Color.parseColor("#708090")
                "shelf" -> Color.parseColor("#8B4513")
                else -> Color.parseColor("#808080")
            }
            
            canvas.drawColor(bgColor)
            
            // Draw furniture icon (simple shape)
            val paint = Paint()
            paint.color = Color.WHITE
            paint.isAntiAlias = true
            paint.style = Paint.Style.FILL
            
            // Draw different shapes based on furniture type
            when (furnitureType.lowercase()) {
                "sofa" -> drawSofaIcon(canvas, paint)
                "bed" -> drawBedIcon(canvas, paint)
                "table" -> drawTableIcon(canvas, paint)
                "chair" -> drawChairIcon(canvas, paint)
                "cabinet" -> drawCabinetIcon(canvas, paint)
                "shelf" -> drawShelfIcon(canvas, paint)
                else -> drawDefaultIcon(canvas, paint)
            }
            
            // Add text label
            val textPaint = Paint()
            textPaint.color = Color.WHITE
            textPaint.textSize = 32f
            textPaint.typeface = Typeface.DEFAULT_BOLD
            textPaint.isAntiAlias = true
            textPaint.textAlign = Paint.Align.CENTER
            
            val text = furnitureType.uppercase()
            val textBounds = android.graphics.Rect()
            textPaint.getTextBounds(text, 0, text.length, textBounds)
            
            val textX = 256f
            val textY = 450f
            
            // Draw text background
            val bgPaint = Paint()
            bgPaint.color = Color.BLACK
            bgPaint.alpha = 180
            
            canvas.drawRect(
                textX - textBounds.width().toFloat() / 2 - 20f,
                textY - textBounds.height().toFloat() / 2 - 10f,
                textX + textBounds.width().toFloat() / 2 + 20f,
                textY + textBounds.height().toFloat() / 2 + 10f,
                bgPaint
            )
            
            canvas.drawText(text, textX, textY, textPaint)
            
            // Add "AI Generated" text
            val aiPaint = Paint()
            aiPaint.color = Color.parseColor("#00FF00")
            aiPaint.textSize = 16f
            aiPaint.typeface = Typeface.DEFAULT_BOLD
            aiPaint.isAntiAlias = true
            aiPaint.textAlign = Paint.Align.CENTER
            canvas.drawText("AI Generated", 256f, 480f, aiPaint)
            
            // Save bitmap
            FileOutputStream(placeholderFile).use { out ->
                bitmap.compress(Bitmap.CompressFormat.JPEG, 90, out)
            }
        }
        
        return placeholderPath
    }
    
    private fun drawSofaIcon(canvas: Canvas, paint: Paint) {
        canvas.drawRect(100f, 200f, 412f, 250f, paint) // Main body
        canvas.drawRect(80f, 180f, 432f, 200f, paint) // Back
        canvas.drawRect(120f, 250f, 160f, 280f, paint) // Seat 1
        canvas.drawRect(200f, 250f, 240f, 280f, paint) // Seat 2
        canvas.drawRect(280f, 250f, 320f, 280f, paint) // Seat 3
    }
    
    private fun drawBedIcon(canvas: Canvas, paint: Paint) {
        canvas.drawRect(80f, 180f, 432f, 200f, paint) // Headboard
        canvas.drawRect(100f, 200f, 412f, 280f, paint) // Mattress
        canvas.drawRect(120f, 280f, 392f, 320f, paint) // Base
    }
    
    private fun drawTableIcon(canvas: Canvas, paint: Paint) {
        canvas.drawRect(150f, 250f, 362f, 280f, paint) // Top
        canvas.drawRect(120f, 280f, 392f, 320f, paint) // Leg 1
        canvas.drawRect(330f, 280f, 402f, 320f, paint) // Leg 2
        canvas.drawRect(120f, 320f, 392f, 350f, paint) // Leg 3
        canvas.drawRect(330f, 320f, 402f, 350f, paint) // Leg 4
    }
    
    private fun drawChairIcon(canvas: Canvas, paint: Paint) {
        canvas.drawRect(180f, 200f, 332f, 280f, paint) // Back
        canvas.drawRect(160f, 280f, 352f, 320f, paint) // Seat
        canvas.drawRect(140f, 320f, 372f, 350f, paint) // Leg 1
        canvas.drawRect(340f, 320f, 382f, 350f, paint) // Leg 2
    }
    
    private fun drawCabinetIcon(canvas: Canvas, paint: Paint) {
        canvas.drawRect(100f, 150f, 412f, 300f, paint) // Main body
        canvas.drawRect(120f, 170f, 180f, 200f, paint) // Door 1
        canvas.drawRect(200f, 170f, 260f, 200f, paint) // Door 2
        canvas.drawRect(320f, 170f, 340f, 200f, paint) // Door 3
    }
    
    private fun drawShelfIcon(canvas: Canvas, paint: Paint) {
        canvas.drawRect(80f, 150f, 432f, 320f, paint) // Frame
        canvas.drawRect(100f, 180f, 412f, 200f, paint) // Shelf 1
        canvas.drawRect(100f, 220f, 412f, 240f, paint) // Shelf 2
        canvas.drawRect(100f, 260f, 412f, 280f, paint) // Shelf 3
    }
    
    private fun drawDefaultIcon(canvas: Canvas, paint: Paint) {
        canvas.drawRect(150f, 200f, 362f, 280f, paint) // Default rectangle
    }
}
