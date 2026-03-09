package com.example.myapplication

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import java.util.*

class BookAppointmentActivity : AppCompatActivity() {

    private lateinit var etName: TextInputEditText
    private lateinit var etPhone: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var spinner: Spinner
    private lateinit var txtDateTimeSummary: TextView
    private lateinit var radioGender: RadioGroup
    private lateinit var checkTerms: CheckBox

    private var selectedDateStr: String? = null
    private var selectedTimeStr: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_appointment)

        etName = findViewById(R.id.etName)
        etPhone = findViewById(R.id.etPhone)
        etEmail = findViewById(R.id.etEmail)
        spinner = findViewById(R.id.spinnerType)
        txtDateTimeSummary = findViewById(R.id.txtDateTimeSummary)
        radioGender = findViewById(R.id.radioGender)
        checkTerms = findViewById(R.id.checkTerms)

        val btnDate: MaterialButton = findViewById(R.id.btnDate)
        val btnTime: MaterialButton = findViewById(R.id.btnTime)
        val btnConfirm: MaterialButton = findViewById(R.id.btnConfirm)

        // Spinner
        val types = arrayOf("Doctor Consultation","Dentist Appointment","Eye Specialist","Skin Specialist","General Checkup")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, types)
        spinner.adapter = adapter

        // Date picker
        btnDate.setOnClickListener {
            val now = Calendar.getInstance()
            val dpd = DatePickerDialog(this,
                { _, y, m, d ->
                    selectedDateStr = "$d/${m+1}/$y"
                    updateSummary()
                }, now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH))
            dpd.datePicker.minDate = now.timeInMillis
            dpd.show()
        }

        // Time picker
        btnTime.setOnClickListener {
            val now = Calendar.getInstance()
            TimePickerDialog(this,
                { _, h, m ->
                    selectedTimeStr = String.format("%02d:%02d", h, m)
                    updateSummary()
                }, now.get(Calendar.HOUR_OF_DAY), now.get(Calendar.MINUTE), true).show()
        }

        btnConfirm.setOnClickListener {
            val name = etName.text.toString().trim()
            val phone = etPhone.text.toString().trim()
            val email = etEmail.text.toString().trim()

            if(name.isEmpty()){
                etName.error = "Name is required"
                return@setOnClickListener
            }
            if(phone.length != 11){
                etPhone.error = "Enter 11-digit phone"
                return@setOnClickListener
            }
            if(!email.contains("@")){
                etEmail.error = "Invalid email"
                return@setOnClickListener
            }
            if(selectedDateStr == null || selectedTimeStr == null){
                Toast.makeText(this, "Please select date and time", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if(radioGender.checkedRadioButtonId == -1){
                Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if(!checkTerms.isChecked){
                Toast.makeText(this, "Please accept terms", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            AlertDialog.Builder(this)
                .setTitle("Confirm Booking")
                .setMessage("Proceed with booking for $name?")
                .setPositiveButton("Confirm") { _, _ ->
                    val genderId = radioGender.checkedRadioButtonId
                    val gender = findViewById<RadioButton>(genderId).text.toString()
                    
                    val intent = Intent(this, ConfirmationScreen::class.java)
                    intent.putExtra("name", name)
                    intent.putExtra("phone", phone)
                    intent.putExtra("email", email)
                    intent.putExtra("type", spinner.selectedItem.toString())
                    intent.putExtra("date", selectedDateStr)
                    intent.putExtra("time", selectedTimeStr)
                    intent.putExtra("gender", gender)
                    startActivity(intent)
                    finish()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    private fun updateSummary() {
        val date = selectedDateStr ?: "---"
        val time = selectedTimeStr ?: "---"
        txtDateTimeSummary.text = "Scheduled for: $date at $time"
    }
}