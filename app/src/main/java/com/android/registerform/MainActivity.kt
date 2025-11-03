package com.android.registerform

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.NestedScrollView
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var etFirstName: EditText
    private lateinit var etLastName: EditText
    private lateinit var rgGender: RadioGroup
    private lateinit var rbMale: RadioButton
    private lateinit var rbFemale: RadioButton
    private lateinit var etBirthday: EditText
    private lateinit var btnSelect: Button
    private lateinit var calendarContainer: FrameLayout
    private lateinit var calendarView: CalendarView
    private lateinit var etAddress: EditText
    private lateinit var etEmail: EditText
    private lateinit var cbTerms: CheckBox
    private lateinit var btnRegister: Button
    private lateinit var scrollView: ScrollView

    private var isCalendarVisible = false
    private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupListeners()
        
        // Force calendar to use proper theme
        calendarView.setBackgroundColor(Color.WHITE)
    }

    private fun initViews() {
        scrollView = findViewById(R.id.scrollView)
        etFirstName = findViewById(R.id.etFirstName)
        etLastName = findViewById(R.id.etLastName)
        rgGender = findViewById(R.id.rgGender)
        rbMale = findViewById(R.id.rbMale)
        rbFemale = findViewById(R.id.rbFemale)
        etBirthday = findViewById(R.id.etBirthday)
        btnSelect = findViewById(R.id.btnSelect)
        calendarContainer = findViewById(R.id.calendarContainer)
        calendarView = findViewById(R.id.calendarView)
        etAddress = findViewById(R.id.etAddress)
        etEmail = findViewById(R.id.etEmail)
        cbTerms = findViewById(R.id.cbTerms)
        btnRegister = findViewById(R.id.btnRegister)
    }

    private fun setupListeners() {
        // Select button to toggle calendar visibility
        btnSelect.setOnClickListener {
            toggleCalendarVisibility()
        }

        // Calendar date selection
        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val calendar = Calendar.getInstance()
            calendar.set(year, month, dayOfMonth)
            val selectedDate = dateFormat.format(calendar.time)
            etBirthday.setText(selectedDate)
            // Hide calendar after selection
            hideCalendar()
        }

        // Register button validation
        btnRegister.setOnClickListener {
            validateAndRegister()
        }
    }

    private fun toggleCalendarVisibility() {
        if (isCalendarVisible) {
            hideCalendar()
        } else {
            showCalendar()
        }
    }

    private fun showCalendar() {
        calendarContainer.visibility = View.VISIBLE
        isCalendarVisible = true
        
        // Scroll to show the calendar
        scrollView.post {
            scrollView.smoothScrollTo(0, calendarContainer.top)
        }
    }

    private fun hideCalendar() {
        calendarContainer.visibility = View.GONE
        isCalendarVisible = false
    }

    private fun validateAndRegister() {
        var isValid = true

        // Reset all backgrounds to normal
        resetFieldBackgrounds()

        // Validate First Name
        if (etFirstName.text.toString().trim().isEmpty()) {
            setErrorBackground(etFirstName)
            isValid = false
        }

        // Validate Last Name
        if (etLastName.text.toString().trim().isEmpty()) {
            setErrorBackground(etLastName)
            isValid = false
        }

        // Validate Gender
        if (rgGender.checkedRadioButtonId == -1) {
            // Since we can't change RadioGroup background directly, we'll show a toast
            if (isValid) {
                Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show()
            }
            isValid = false
        }

        // Validate Birthday
        if (etBirthday.text.toString().trim().isEmpty()) {
            setErrorBackground(etBirthday)
            isValid = false
        }

        // Validate Address
        if (etAddress.text.toString().trim().isEmpty()) {
            setErrorBackground(etAddress)
            isValid = false
        }

        // Validate Email
        if (etEmail.text.toString().trim().isEmpty()) {
            setErrorBackground(etEmail)
            isValid = false
        }

        // Validate Terms checkbox
        if (!cbTerms.isChecked) {
            // Change checkbox text color to red or show message
            if (isValid) {
                Toast.makeText(this, "Please agree to Terms of Use", Toast.LENGTH_SHORT).show()
            }
            isValid = false
        }

        if (isValid) {
            // All fields are valid, proceed with registration
            Toast.makeText(this, "Registration successful!", Toast.LENGTH_LONG).show()
            // Here you would typically send data to server or perform registration logic
        } else {
            Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show()
        }
    }

    private fun resetFieldBackgrounds() {
        val normalBackground = resources.getDrawable(R.drawable.edit_text_background, null)
        etFirstName.background = normalBackground
        etLastName.background = normalBackground
        etBirthday.background = normalBackground
        etAddress.background = normalBackground
        etEmail.background = normalBackground
    }

    private fun setErrorBackground(editText: EditText) {
        val errorBackground = resources.getDrawable(R.drawable.edit_text_error_background, null)
        editText.background = errorBackground
    }
}