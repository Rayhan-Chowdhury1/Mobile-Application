package com.example.gradereportapp

import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tableLayout: TableLayout
    private lateinit var etSubject: EditText
    private lateinit var etMarks: EditText
    private lateinit var etTotal: EditText
    private lateinit var tvGPA: TextView

    private var totalGPA = 0.0
    private var subjectCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tableLayout = findViewById(R.id.tableLayout)
        etSubject = findViewById(R.id.etSubject)
        etMarks = findViewById(R.id.etMarks)
        etTotal = findViewById(R.id.etTotal)
        tvGPA = findViewById(R.id.tvGPA)

        val btnAdd = findViewById<Button>(R.id.btnAdd)

        btnAdd.setOnClickListener {
            addSubject()
        }
    }

    private fun addSubject() {

        val subject = etSubject.text.toString().trim()
        val marks = etMarks.text.toString().toIntOrNull()
        val total = etTotal.text.toString().toIntOrNull()

        if (subject.isEmpty() || marks == null || total == null || total == 0) {
            Toast.makeText(this, "Invalid Input", Toast.LENGTH_SHORT).show()
            return
        }

        val percentage = (marks * 100) / total
        val (grade, gpa) = getGrade(percentage)

        subjectCount++
        totalGPA += gpa

        val row = TableRow(this)

        val subjectTV = TextView(this)
        val marksTV = TextView(this)
        val totalTV = TextView(this)
        val gradeTV = TextView(this)

        subjectTV.text = subject
        marksTV.text = marks.toString()
        totalTV.text = total.toString()
        gradeTV.text = grade

        val padding = 8
        subjectTV.setPadding(padding, padding, padding, padding)
        marksTV.setPadding(padding, padding, padding, padding)
        totalTV.setPadding(padding, padding, padding, padding)
        gradeTV.setPadding(padding, padding, padding, padding)

        // PASS / FAIL COLOR
        if (gpa == 0.0) {
            row.setBackgroundColor(Color.parseColor("#FFCDD2")) // red fail
        } else {
            row.setBackgroundColor(Color.parseColor("#C8E6C9")) // green pass
        }

        row.addView(subjectTV)
        row.addView(marksTV)
        row.addView(totalTV)
        row.addView(gradeTV)

        tableLayout.addView(row)

        updateGPA()

        etSubject.text.clear()
        etMarks.text.clear()
        etTotal.text.clear()
    }

    private fun updateGPA() {
        val gpa = if (subjectCount == 0) 0.0 else totalGPA / subjectCount
        tvGPA.text = "GPA: %.2f".format(gpa)
    }

    private fun getGrade(p: Int): Pair<String, Double> {
        return when {
            p >= 90 -> "A+" to 4.0
            p >= 80 -> "A" to 3.7
            p >= 70 -> "B+" to 3.3
            p >= 60 -> "B" to 3.0
            p >= 50 -> "C" to 2.0
            p >= 40 -> "D" to 1.0
            else -> "F" to 0.0
        }
    }
}