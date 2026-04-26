// 📁 app/src/main/java/com/uon/courseregistrationapp/ConfirmationActivity.kt

package com.uon.courseregistrationapp

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class ConfirmationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        val textViewCourseList: LinearLayout = findViewById(R.id.courseListContainer)
        val textViewStudentId: TextView = findViewById(R.id.textViewStudentId)
        val textViewTimestamp: TextView = findViewById(R.id.textViewTimestamp)
        val textViewCount: TextView = findViewById(R.id.textViewCount)
        val buttonHome: Button = findViewById(R.id.buttonHome)
        val buttonDone: Button = findViewById(R.id.buttonDone)

        // Retrieve intent extras
        val studentId = intent.getStringExtra("STUDENT_ID") ?: "Unknown"
        val selectedCourses = intent.getStringArrayListExtra("SELECTED_COURSES") ?: arrayListOf()

        // Populate Student ID and timestamp
        textViewStudentId.text = "Student ID: $studentId"
        val sdf = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
        textViewTimestamp.text = "Registered on: ${sdf.format(Date())}"
        textViewCount.text = "${selectedCourses.size} unit(s) registered"

        // Dynamically add each course as a row
        selectedCourses.forEachIndexed { index, course ->
            val row = TextView(this).apply {
                text = "${index + 1}.  $course"
                textSize = 13f
                setTextColor(resources.getColor(R.color.text_primary, theme))
                setTypeface(null, Typeface.BOLD)
                setPadding(0, 10, 0, 10)
            }
            textViewCourseList.addView(row)

            // Add divider between rows (not after the last one)
            if (index < selectedCourses.size - 1) {
                val divider = android.view.View(this).apply {
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT, 1
                    )
                    setBackgroundColor(resources.getColor(R.color.divider, theme))
                }
                textViewCourseList.addView(divider)
            }
        }

        // Home — goes back to MainActivity
        buttonHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
        }

        // Done — closes the app completely
        buttonDone.setOnClickListener {
            finishAffinity()
        }
    }
}