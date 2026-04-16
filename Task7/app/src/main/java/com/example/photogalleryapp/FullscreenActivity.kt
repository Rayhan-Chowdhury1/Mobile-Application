package com.example.photogalleryapp

import android.graphics.Matrix
import android.os.Bundle
import android.view.ScaleGestureDetector
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class FullscreenActivity : AppCompatActivity() {

    private lateinit var matrix: Matrix
    private var scale = 1f
    private lateinit var scaleGestureDetector: ScaleGestureDetector
    private lateinit var ivFullscreen: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fullscreen)

        ivFullscreen = findViewById(R.id.ivFullscreen)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)

        val imageResId = intent.getIntExtra("image_res_id", 0)
        if (imageResId != 0) {
            ivFullscreen.setImageResource(imageResId)
        }

        matrix = Matrix()
        scaleGestureDetector = ScaleGestureDetector(this, object : ScaleGestureDetector.SimpleOnScaleGestureListener() {
            override fun onScale(detector: ScaleGestureDetector): Boolean {
                scale *= detector.scaleFactor
                scale = Math.max(0.1f, Math.min(scale, 5.0f))
                matrix.setScale(scale, scale, detector.focusX, detector.focusY)
                ivFullscreen.imageMatrix = matrix
                return true
            }
        })

        ivFullscreen.setOnTouchListener { v, event ->
            scaleGestureDetector.onTouchEvent(event)
            if (event.action == android.view.MotionEvent.ACTION_DOWN) {
                v.performClick()
            }
            true
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}
