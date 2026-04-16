package com.example.fitnesstrackerapp

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    var steps = 5000
    val goal = 10000

    lateinit var tvSteps: TextView
    lateinit var progressBar: ProgressBar
    lateinit var tvPercent: TextView
    lateinit var btnUpdate: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvSteps = findViewById(R.id.tvSteps)
        progressBar = findViewById(R.id.progressBar)
        tvPercent = findViewById(R.id.tvPercent)
        btnUpdate = findViewById(R.id.btnUpdate)

        updateUI()

        btnUpdate.setOnClickListener {
            showDialog()
        }
    }

    private fun showDialog() {
        val input = EditText(this)
        input.hint = "Enter steps"

        AlertDialog.Builder(this)
            .setTitle("Update Steps")
            .setView(input)
            .setPositiveButton("Update") { _, _ ->
                val newSteps = input.text.toString().toIntOrNull()

                if (newSteps != null) {
                    steps = newSteps
                    updateUI()
                } else {
                    Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun updateUI() {
        tvSteps.text = steps.toString()

        val progress = (steps * 100) / goal
        progressBar.progress = progress
        tvPercent.text = "$progress%"

        if (progress >= 100) {
            Toast.makeText(this, "🎉 Goal Completed! Great Job!", Toast.LENGTH_SHORT).show()
        }
    }
}