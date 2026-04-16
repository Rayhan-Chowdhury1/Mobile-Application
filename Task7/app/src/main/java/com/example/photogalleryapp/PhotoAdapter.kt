package com.example.photogalleryapp

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView

class PhotoAdapter(private val context: Context, private var photos: List<Photo>) : BaseAdapter() {

    private var isSelectionMode = false
    private var filteredPhotos: List<Photo> = photos
    private var currentCategory: String = "All"

    fun setPhotos(newPhotos: List<Photo>) {
        this.photos = newPhotos
        filterByCategory(currentCategory)
    }

    fun filterByCategory(category: String) {
        currentCategory = category
        filteredPhotos = if (category == "All") {
            photos
        } else {
            photos.filter { it.category.equals(category, ignoreCase = true) }
        }
        notifyDataSetChanged()
    }

    fun setSelectionMode(enabled: Boolean) {
        isSelectionMode = enabled
        if (!enabled) {
            photos.forEach { it.isSelected = false }
        }
        notifyDataSetChanged()
    }

    fun isSelectionMode(): Boolean = isSelectionMode

    override fun getCount(): Int = filteredPhotos.size

    override fun getItem(position: Int): Photo = filteredPhotos[position]

    override fun getItemId(position: Int): Long = filteredPhotos[position].id.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_photo, parent, false)
        val photo = getItem(position)

        val ivPhoto = view.findViewById<ImageView>(R.id.ivPhoto)
        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val cbSelect = view.findViewById<CheckBox>(R.id.cbSelect)

        ivPhoto.setImageResource(photo.resourceId)
        tvTitle.text = photo.title
        
        cbSelect.visibility = if (isSelectionMode) View.VISIBLE else View.GONE
        cbSelect.isChecked = photo.isSelected

        return view
    }
    
    fun getSelectedPhotos(): List<Photo> = photos.filter { it.isSelected }
    
    fun removeSelectedPhotos() {
        photos = photos.filter { !it.isSelected }
        filterByCategory(currentCategory)
    }
}
