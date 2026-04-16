package com.example.photogalleryapp

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var photoAdapter: PhotoAdapter
    private var photoList = mutableListOf<Photo>()
    private lateinit var gridView: GridView
    private lateinit var selectionToolbar: LinearLayout
    private lateinit var tvSelectionCount: TextView
    private var currentCategory = "All"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupDummyData()

        gridView = findViewById(R.id.gridView)
        selectionToolbar = findViewById(R.id.selectionToolbar)
        tvSelectionCount = findViewById(R.id.tvSelectionCount)
        val btnDelete = findViewById<ImageButton>(R.id.btnDelete)
        val btnShare = findViewById<ImageButton>(R.id.btnShare)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAdd)

        photoAdapter = PhotoAdapter(this, photoList.toList())
        gridView.adapter = photoAdapter

        setupCategoryTabs()

        gridView.setOnItemClickListener { _, _, position, _ ->
            val photo = photoAdapter.getItem(position)
            if (photoAdapter.isSelectionMode()) {
                photo.isSelected = !photo.isSelected
                updateSelectionUI()
                photoAdapter.notifyDataSetChanged()
            } else {
                val intent = Intent(this, FullscreenActivity::class.java)
                intent.putExtra("image_res_id", photo.resourceId)
                startActivity(intent)
            }
        }

        gridView.setOnItemLongClickListener { _, _, position, _ ->
            if (!photoAdapter.isSelectionMode()) {
                photoAdapter.setSelectionMode(true)
                photoAdapter.getItem(position).isSelected = true
                selectionToolbar.visibility = View.VISIBLE
                updateSelectionUI()
            }
            true
        }

        btnDelete.setOnClickListener {
            val selectedPhotos = photoAdapter.getSelectedPhotos()
            val selectedCount = selectedPhotos.size
            if (selectedCount > 0) {
                photoList.removeAll { p -> selectedPhotos.any { it.id == p.id } }
                photoAdapter.setPhotos(photoList.toList())
                photoAdapter.filterByCategory(currentCategory)
                exitSelectionMode()
                Toast.makeText(this, "$selectedCount photos deleted", Toast.LENGTH_SHORT).show()
            }
        }

        btnShare.setOnClickListener {
            val selectedCount = photoAdapter.getSelectedPhotos().size
            if (selectedCount > 0) {
                Toast.makeText(this, "Sharing $selectedCount photos", Toast.LENGTH_SHORT).show()
                exitSelectionMode()
            }
        }

        fabAdd.setOnClickListener {
            showAddPhotoDialog()
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (photoAdapter.isSelectionMode()) {
                    exitSelectionMode()
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }

    private fun showAddPhotoDialog() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_photo, null)
        val etTitle = dialogView.findViewById<EditText>(R.id.etPhotoTitle)
        val etCategory = dialogView.findViewById<EditText>(R.id.etPhotoCategory)

        AlertDialog.Builder(this)
            .setTitle("Add New Photo")
            .setView(dialogView)
            .setPositiveButton("Add") { _, _ ->
                val title = etTitle.text.toString().trim()
                val category = etCategory.text.toString().trim()
                
                if (title.isNotEmpty() && category.isNotEmpty()) {
                    val newId = if (photoList.isEmpty()) 1 else photoList.maxOf { it.id } + 1
                    // Use a placeholder image
                    val resId = R.drawable.ic_launcher_foreground
                    val newPhoto = Photo(newId, resId, title, category)
                    
                    photoList.add(newPhoto)
                    photoAdapter.setPhotos(photoList.toList())
                    
                    // Stay in current category filter
                    photoAdapter.filterByCategory(currentCategory)
                    
                    Toast.makeText(this, "Photo added to $category", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Please enter both title and category", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun setupDummyData() {
        val categories = listOf("Nature", "City", "Animals", "Food", "Travel")
        for (i in 1..12) {
            val category = categories[(i - 1) % categories.size]
            val resId = if (i % 2 == 0) R.drawable.ic_launcher_background else R.drawable.ic_launcher_foreground
            photoList.add(Photo(i, resId, "$category $i", category))
        }
    }

    private fun setupCategoryTabs() {
        val clickListener = View.OnClickListener { v ->
            val category = when (v.id) {
                R.id.btnNature -> "Nature"
                R.id.btnCity -> "City"
                R.id.btnAnimals -> "Animals"
                R.id.btnFood -> "Food"
                R.id.btnTravel -> "Travel"
                R.id.btnArchitecture -> "Architecture"
                R.id.btnPortraits -> "Portraits"
                R.id.btnNight -> "Night"
                R.id.btnSports -> "Sports"
                else -> "All"
            }
            currentCategory = category
            photoAdapter.filterByCategory(category)
            Toast.makeText(this, "Category: $category", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnAll).setOnClickListener(clickListener)
        findViewById<Button>(R.id.btnNature).setOnClickListener(clickListener)
        findViewById<Button>(R.id.btnCity).setOnClickListener(clickListener)
        findViewById<Button>(R.id.btnAnimals).setOnClickListener(clickListener)
        findViewById<Button>(R.id.btnFood).setOnClickListener(clickListener)
        findViewById<Button>(R.id.btnTravel).setOnClickListener(clickListener)
        
        // These might be null if not in layout, but we handle it with optional call
        findViewById<Button>(R.id.btnArchitecture)?.setOnClickListener(clickListener)
        findViewById<Button>(R.id.btnPortraits)?.setOnClickListener(clickListener)
        findViewById<Button>(R.id.btnNight)?.setOnClickListener(clickListener)
        findViewById<Button>(R.id.btnSports)?.setOnClickListener(clickListener)
    }

    private fun updateSelectionUI() {
        val count = photoAdapter.getSelectedPhotos().size
        tvSelectionCount.text = "$count selected"
    }

    private fun exitSelectionMode() {
        photoAdapter.setSelectionMode(false)
        selectionToolbar.visibility = View.GONE
    }
}
