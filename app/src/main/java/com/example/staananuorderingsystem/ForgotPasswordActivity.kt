package com.example.staananuorderingsystem

import android.os.Bundle
import android.text.InputType
import android.util.Patterns
import android.view.MotionEvent
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.ComponentActivity

class ForgotPasswordActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnBackScreen = findViewById<Button>(R.id.btnBackScreen)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etNewPassword = findViewById<EditText>(R.id.etNewPassword)
        val etConfirmNewPassword = findViewById<EditText>(R.id.etConfirmNewPassword)
        val btnResetPassword = findViewById<Button>(R.id.btnResetPassword)

        setupPasswordToggle(etNewPassword)
        setupPasswordToggle(etConfirmNewPassword)

        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        btnBackScreen.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        btnResetPassword.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val newPassword = etNewPassword.text.toString().trim()
            val confirmNewPassword = etConfirmNewPassword.text.toString().trim()

            if (email.isEmpty()) {
                Toast.makeText(this, "Please enter your email address", Toast.LENGTH_SHORT).show()
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Please enter a valid email address", Toast.LENGTH_SHORT).show()
            } else {
                val sharedPref = getSharedPreferences("UserPrefs", MODE_PRIVATE)
                val isRegistered = sharedPref.getBoolean("registered_" + email.lowercase(), false)

                if (!email.equals("student@nu.edu.ph", ignoreCase = true) && !isRegistered) {
                    Toast.makeText(this, "Email address is not registered", Toast.LENGTH_SHORT).show()
                } else if (newPassword.isEmpty() || confirmNewPassword.isEmpty()) {
                    Toast.makeText(this, "Please enter and confirm your new password", Toast.LENGTH_SHORT).show()
                } else if (newPassword != confirmNewPassword) {
                    Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Password reset successful!", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }

    private fun setupPasswordToggle(editText: EditText) {
        var isPasswordVisible = false
        editText.setOnTouchListener { _, event ->
            if (event.action == MotionEvent.ACTION_UP) {
                if (editText.compoundDrawables[2] != null) {
                    if (event.x >= (editText.width - editText.totalPaddingRight)) {
                        if (isPasswordVisible) {
                            editText.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                            editText.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_eye_off, 0)
                            isPasswordVisible = false
                        } else {
                            editText.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                            editText.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_eye, 0)
                            isPasswordVisible = true
                        }
                        editText.setSelection(editText.text.length)
                        editText.performClick()
                        return@setOnTouchListener true
                    }
                }
            }
            false
        }
    }
}
