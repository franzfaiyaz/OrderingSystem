package com.example.staananuorderingsystem

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.ComponentActivity

class RegistrationSuccessActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration_success)

        val fullName = intent.getStringExtra("fullName") ?: ""
        val address = intent.getStringExtra("address") ?: ""
        val email = intent.getStringExtra("email") ?: ""
        val contactNumber = intent.getStringExtra("contactNumber") ?: ""

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val tvRegisteredName = findViewById<TextView>(R.id.tvRegisteredName)
        val tvSummaryFullName = findViewById<TextView>(R.id.tvSummaryFullName)
        val tvSummaryAddress = findViewById<TextView>(R.id.tvSummaryAddress)
        val tvSummaryEmail = findViewById<TextView>(R.id.tvSummaryEmail)
        val tvSummaryContactNumber = findViewById<TextView>(R.id.tvSummaryContactNumber)
        val btnHome = findViewById<Button>(R.id.btnHome)

        tvRegisteredName.text = fullName
        tvSummaryFullName.text = fullName
        tvSummaryAddress.text = address
        tvSummaryEmail.text = email
        tvSummaryContactNumber.text = contactNumber

        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        btnHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }
}
