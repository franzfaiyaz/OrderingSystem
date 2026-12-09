package com.example.staananuorderingsystem

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.ComponentActivity

class ProfileConfirmationActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile_confirmation)

        val fullName = intent.getStringExtra("fullName") ?: ""
        val address = intent.getStringExtra("address") ?: ""
        val email = intent.getStringExtra("email") ?: ""
        val contactNumber = intent.getStringExtra("contactNumber") ?: ""

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val tvFullNameValue = findViewById<TextView>(R.id.tvFullNameValue)
        val tvAddressValue = findViewById<TextView>(R.id.tvAddressValue)
        val tvEmailValue = findViewById<TextView>(R.id.tvEmailValue)
        val tvContactNumberValue = findViewById<TextView>(R.id.tvContactNumberValue)
        val btnConfirm = findViewById<Button>(R.id.btnConfirm)

        tvFullNameValue.text = fullName
        tvAddressValue.text = address
        tvEmailValue.text = email
        tvContactNumberValue.text = contactNumber

        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        btnConfirm.setOnClickListener {
            val intent = Intent(this, RegistrationSuccessActivity::class.java)
            intent.putExtra("fullName", fullName)
            intent.putExtra("address", address)
            intent.putExtra("email", email)
            intent.putExtra("contactNumber", contactNumber)
            startActivity(intent)
        }
    }
}
