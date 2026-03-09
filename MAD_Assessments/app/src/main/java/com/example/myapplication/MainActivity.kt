package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var btnBook: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnBook = findViewById(R.id.btnBook)

        btnBook.setOnClickListener {

            val intent = Intent(this, BookAppointmentActivity::class.java)
            startActivity(intent)

        }

    }
}