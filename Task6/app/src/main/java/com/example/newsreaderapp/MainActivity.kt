package com.example.newsreaderapp

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.NestedScrollView

class MainActivity : AppCompatActivity() {

    lateinit var scrollView: NestedScrollView

    lateinit var secIntro: TextView
    lateinit var secKey: TextView
    lateinit var secAnalysis: TextView
    lateinit var secConclusion: TextView

    var bookmarked = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        scrollView = findViewById(R.id.scrollView)

        secIntro = findViewById(R.id.secIntro)
        secKey = findViewById(R.id.secKey)
        secAnalysis = findViewById(R.id.secAnalysis)
        secConclusion = findViewById(R.id.secConclusion)

        val btnBookmark = findViewById<ImageButton>(R.id.btnBookmark)
        val btnShare = findViewById<ImageButton>(R.id.btnShare)

        val btnIntro = findViewById<Button>(R.id.btnIntro)
        val btnKey = findViewById<Button>(R.id.btnKey)
        val btnAnalysis = findViewById<Button>(R.id.btnAnalysis)
        val btnConclusion = findViewById<Button>(R.id.btnConclusion)

        val btnTop = findViewById<Button>(R.id.btnTop)

        // NAVIGATION
        btnIntro.setOnClickListener {
            scrollView.smoothScrollTo(0, secIntro.top)
        }

        btnKey.setOnClickListener {
            scrollView.smoothScrollTo(0, secKey.top)
        }

        btnAnalysis.setOnClickListener {
            scrollView.smoothScrollTo(0, secAnalysis.top)
        }

        btnConclusion.setOnClickListener {
            scrollView.smoothScrollTo(0, secConclusion.top)
        }

        // BACK TO TOP
        btnTop.setOnClickListener {
            scrollView.smoothScrollTo(0, 0)
        }

        // BOOKMARK
        btnBookmark.setOnClickListener {
            bookmarked = !bookmarked

            if (bookmarked) {
                Toast.makeText(this, "Article Bookmarked", Toast.LENGTH_SHORT).show()
                btnBookmark.setImageResource(android.R.drawable.btn_star_big_on)
            } else {
                Toast.makeText(this, "Bookmark Removed", Toast.LENGTH_SHORT).show()
                btnBookmark.setImageResource(android.R.drawable.btn_star)
            }
        }

        // SHARE
        btnShare.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, "AI is Changing the World")
            startActivity(Intent.createChooser(intent, "Share Article"))
        }
    }
}