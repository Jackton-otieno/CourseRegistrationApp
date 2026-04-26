package com.uon.courseregistrationapp

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextStudentId: EditText
    private lateinit var buttonRegister: Button
    private lateinit var checkboxContainer: LinearLayout

    private val courseUnits = listOf(
        "SCS 3302 - ICT Project Management",
        "SCS 3304 - Network and Distributed Programming ",
        "SCS 3305 - Compiler Construction",
        "SCS 3308 - Embedded System and Mobile Programming ",
        "SCS 3312 - Business Intelligence and Analytics ",
        "SCS 3314 - Computer Networks Security "

    )

    private val checkboxes = mutableListOf<CheckBox>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextStudentId = findViewById(R.id.editTextStudentId)
        buttonRegister = findViewById(R.id.buttonRegister)
        checkboxContainer = findViewById(R.id.checkboxContainer)

        setupCheckboxes()
        restoreLastSession()

        buttonRegister.setOnClickListener {
            handleRegistration()
        }
    }

    private fun setupCheckboxes() {
        courseUnits.forEach { course ->
            val checkbox = CheckBox(this).apply {
                text = course
                textSize = 14f
                setTextColor(Color.parseColor("#01579B"))
                buttonTintList = resources.getColorStateList(R.color.checkbox_tint, theme)
                setPadding(8, 14, 8, 14)
            }
            checkboxes.add(checkbox)
            checkboxContainer.addView(checkbox)

            // Add a thin divider after each checkbox
            val divider = android.view.View(this).apply {
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, 1
                )
                setBackgroundColor(Color.parseColor("#B3E5FC"))
            }
            checkboxContainer.addView(divider)
        }
    }

    private fun restoreLastSession() {
        val prefs = getSharedPreferences("CourseRegPrefs", Context.MODE_PRIVATE)
        val lastId = prefs.getString("last_student_id", "") ?: ""
        if (lastId.isNotEmpty()) {
            editTextStudentId.setText(lastId)
        }
    }

    private fun saveSession(studentId: String) {
        val prefs = getSharedPreferences("CourseRegPrefs", Context.MODE_PRIVATE)
        prefs.edit().putString("last_student_id", studentId).apply()
    }
    private fun handleRegistration() {
        val studentId = editTextStudentId.text.toString().trim()

        if (studentId.isEmpty()) {
            editTextStudentId.error = "Student ID is required"
            editTextStudentId.requestFocus()
            return
        }

        val idPattern = Regex("^[A-Za-z0-9/\\-]{5,20}$")
        if (!idPattern.matches(studentId)) {
            editTextStudentId.error = "Enter a valid Student ID (e.g. C02-0001/2022)"
            editTextStudentId.requestFocus()
            return
        }

        val selectedCourses = checkboxes
            .filter { it.isChecked }
            .map { it.text.toString() }

        if (selectedCourses.isEmpty()) {
            Toast.makeText(this, "Please select at least one course unit", Toast.LENGTH_SHORT).show()
            return
        }

        saveSession(studentId)

        val intent = Intent(this, ConfirmationActivity::class.java).apply {
            putExtra("STUDENT_ID", studentId)
            putStringArrayListExtra("SELECTED_COURSES", ArrayList(selectedCourses))
        }
        startActivity(intent)
    }

}