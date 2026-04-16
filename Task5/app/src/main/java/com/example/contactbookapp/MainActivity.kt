package com.example.contactbookapp

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var searchView: SearchView
    private lateinit var fabAdd: FloatingActionButton
    private lateinit var tvEmptyState: TextView
    private lateinit var adapter: ContactAdapter
    private val contacts = mutableListOf<Contact>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        listView = findViewById(R.id.listView)
        searchView = findViewById(R.id.searchView)
        fabAdd = findViewById(R.id.fabAdd)
        tvEmptyState = findViewById(R.id.tvEmptyState)

        // Initial Sample Data
        contacts.add(Contact("Alice Smith", "123-456-7890", "alice@example.com"))
        contacts.add(Contact("Bob Johnson", "987-654-3210", "bob@example.com"))

        adapter = ContactAdapter(this, contacts)
        listView.adapter = adapter

        updateEmptyState()

        fabAdd.setOnClickListener {
            showAddContactDialog()
        }

        listView.setOnItemClickListener { _, _, position, _ ->
            val contact = adapter.getItem(position)
            contact?.let {
                Toast.makeText(this, "Name: ${it.name}\nPhone: ${it.phone}\nEmail: ${it.email}", Toast.LENGTH_LONG).show()
            }
        }

        listView.setOnItemLongClickListener { _, _, position, _ ->
            val contact = adapter.getItem(position)
            contact?.let { showDeleteConfirmation(it) }
            true
        }

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                adapter.filter(newText ?: "")
                updateEmptyState()
                return true
            }
        })
    }

    private fun showAddContactDialog() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_contact, null)
        val etName = dialogView.findViewById<EditText>(R.id.etName)
        val etPhone = dialogView.findViewById<EditText>(R.id.etPhone)
        val etEmail = dialogView.findViewById<EditText>(R.id.etEmail)

        AlertDialog.Builder(this)
            .setTitle("Add New Contact")
            .setView(dialogView)
            .setPositiveButton("Add") { _, _ ->
                val name = etName.text.toString().trim()
                val phone = etPhone.text.toString().trim()
                val email = etEmail.text.toString().trim()

                if (name.isNotEmpty() && phone.isNotEmpty()) {
                    val newContact = Contact(name, phone, email)
                    contacts.add(newContact)
                    adapter.notifyDataSetChanged()
                    updateEmptyState()
                    // Re-filter if search is active
                    adapter.filter(searchView.query.toString())
                } else {
                    Toast.makeText(this, "Name and Phone are required", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showDeleteConfirmation(contact: Contact) {
        AlertDialog.Builder(this)
            .setTitle("Delete Contact")
            .setMessage("Are you sure you want to delete ${contact.name}?")
            .setPositiveButton("Delete") { _, _ ->
                contacts.remove(contact)
                adapter.notifyDataSetChanged()
                updateEmptyState()
                // Re-filter if search is active
                adapter.filter(searchView.query.toString())
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun updateEmptyState() {
        if (adapter.count == 0) {
            tvEmptyState.visibility = android.view.View.VISIBLE
        } else {
            tvEmptyState.visibility = android.view.View.GONE
        }
    }
}
