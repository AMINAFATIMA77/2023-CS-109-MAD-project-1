package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ConfirmationScreen : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation_screen)

        val txtName = findViewById<TextView>(R.id.txtName)
        val txtPhone = findViewById<TextView>(R.id.txtPhone)
        val txtEmail = findViewById<TextView>(R.id.txtEmail)
        val txtType = findViewById<TextView>(R.id.txtType)
        val txtDate = findViewById<TextView>(R.id.txtDate)
        val txtTime = findViewById<TextView>(R.id.txtTime)
        val txtGender = findViewById<TextView>(R.id.txtGender)
        val btnAnother = findViewById<Button>(R.id.btnAnother)
        val btnHome = findViewById<Button>(R.id.btnHome)
        val btnSplash = findViewById<Button>(R.id.btnSplash)

        txtName.text="Name: ${intent.getStringExtra("name")}"
        txtPhone.text="Phone: ${intent.getStringExtra("phone")}"
        txtEmail.text="Email: ${intent.getStringExtra("email")}"
        txtType.text="Type: ${intent.getStringExtra("type")}"
        txtDate.text="Date: ${intent.getStringExtra("date")}"
        txtTime.text="Time: ${intent.getStringExtra("time")}"
        txtGender.text="Gender: ${intent.getStringExtra("gender")}"

        Toast.makeText(this,"Appointment Booked Successfully!", Toast.LENGTH_LONG).show()

        btnAnother.setOnClickListener {
            startActivity(Intent(this, BookAppointmentActivity::class.java))
            finish()
        }

        btnHome.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        btnSplash.setOnClickListener {
            startActivity(Intent(this, SplashScreen::class.java))
            finish()
        }
    }
}