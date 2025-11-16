package com.example.authentication

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class ForgotPasswordActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        // Initialize Firebase Auth
        auth = Firebase.auth

        val emailInput = findViewById<EditText>(R.id.emailInput)
        val resetBtn = findViewById<Button>(R.id.resetBtn)
        val backToLogin = findViewById<TextView>(R.id.backToLogin)

        // Real-time email validation
        emailInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val email = s.toString()
                if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    emailInput.error = "Invalid email format"
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Handle reset password
        resetBtn.setOnClickListener {
            val email = emailInput.text.toString().trim()

            // Validate input
            if (email.isEmpty()) {
                Toast.makeText(this, "Email field cannot be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Please enter a valid email address", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Disable button to prevent multiple clicks
            resetBtn.isEnabled = false

            // Send password reset email
            auth.sendPasswordResetEmail(email)
                .addOnCompleteListener { task ->
                    // Re-enable the button
                    resetBtn.isEnabled = true

                    if (task.isSuccessful) {
                        Log.d("ForgotPassword", "Reset email sent to $email")
                        Toast.makeText(this, "If an account exists with $email, you'll receive a reset link.", Toast.LENGTH_LONG).show()
                    } else {
                        val errorMessage = task.exception?.localizedMessage ?: "Error sending reset email"
                        Log.e("ForgotPassword", "Reset email failed", task.exception)
                        Toast.makeText(this, "Error: $errorMessage", Toast.LENGTH_LONG).show()
                    }
                }
        }

        // Navigate back to Login
        backToLogin.setOnClickListener {
            finish()
        }
    }
}
