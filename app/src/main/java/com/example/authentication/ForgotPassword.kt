package com.example.authentication

// ForgotPasswordActivity.kt

import android.os.Bundle
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ForgotPasswordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        val emailInput = findViewById<EditText>(R.id.emailInput)
        val resetBtn = findViewById<Button>(R.id.resetBtn)
        val backToLogin = findViewById<TextView>(R.id.backToLogin)

        resetBtn.setOnClickListener {
            val email = emailInput.text.toString().trim()
            if (email.isNotEmpty()) {
                // Basic email validation (optional, but good practice)
                if (Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    Toast.makeText(this, "Reset link sent to $email", Toast.LENGTH_LONG).show()
                    // TODO: Implement actual logic to send reset link
                    // This often involves using Firebase Authentication's sendPasswordResetEmail()
                    // or calling your own backend API.
                } else {
                    Toast.makeText(this, "Please enter a valid email address", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Email field cannot be empty", Toast.LENGTH_SHORT).show()
            }
        }

        backToLogin.setOnClickListener {
            // Option 1: Simply finish this activity
            finish()

            // Option 2: Explicitly navigate to LoginActivity
            // This is useful if you want to ensure LoginActivity is brought to the front
            // or if ForgotPasswordActivity could be launched from multiple places.
            // val intent = Intent(this, LoginActivity::class.java)
            // intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP // Clears activities on top of LoginActivity
            // startActivity(intent)
        }
    }
}