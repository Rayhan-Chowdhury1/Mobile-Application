package com.example.contactbookapp

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import java.util.*

class ContactAdapter(context: Context, private val contacts: MutableList<Contact>) :
    ArrayAdapter<Contact>(context, R.layout.item_contact, contacts) {

    private var filteredContacts: MutableList<Contact> = contacts

    private class ViewHolder {
        lateinit var tvAvatar: TextView
        lateinit var tvName: TextView
        lateinit var tvPhone: TextView
    }

    override fun getCount(): Int = filteredContacts.size

    override fun getItem(position: Int): Contact? = filteredContacts[position]

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View
        val viewHolder: ViewHolder

        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_contact, parent, false)
            viewHolder = ViewHolder()
            viewHolder.tvAvatar = view.findViewById(R.id.tvAvatar)
            viewHolder.tvName = view.findViewById(R.id.tvName)
            viewHolder.tvPhone = view.findViewById(R.id.tvPhone)
            view.tag = viewHolder
        } else {
            view = convertView
            viewHolder = view.tag as ViewHolder
        }

        val contact = getItem(position)
        contact?.let {
            viewHolder.tvName.text = it.name
            viewHolder.tvPhone.text = it.phone
            viewHolder.tvAvatar.text = it.initial
            
            val background = viewHolder.tvAvatar.background.mutate() as GradientDrawable
            background.setColor(getRandomColor(it.initial))
        }

        return view
    }

    private fun getRandomColor(initial: String): Int {
        val colors = intArrayOf(
            Color.parseColor("#F44336"), Color.parseColor("#E91E63"), Color.parseColor("#9C27B0"),
            Color.parseColor("#673AB7"), Color.parseColor("#3F51B5"), Color.parseColor("#2196F3"),
            Color.parseColor("#03A9F4"), Color.parseColor("#00BCD4"), Color.parseColor("#009688"),
            Color.parseColor("#4CAF50"), Color.parseColor("#8BC34A"), Color.parseColor("#CDDC39"),
            Color.parseColor("#FFEB3B"), Color.parseColor("#FFC107"), Color.parseColor("#FF9800"),
            Color.parseColor("#FF5722")
        )
        val index = if (initial.isNotEmpty()) Math.abs(initial[0].uppercaseChar().code) % colors.size else 0
        return colors[index]
    }

    fun filter(query: String) {
        val lowerCaseQuery = query.lowercase(Locale.getDefault())
        filteredContacts = if (lowerCaseQuery.isEmpty()) {
            contacts
        } else {
            contacts.filter { 
                it.name.lowercase(Locale.getDefault()).contains(lowerCaseQuery) 
            }.toMutableList()
        }
        notifyDataSetChanged()
    }
}
