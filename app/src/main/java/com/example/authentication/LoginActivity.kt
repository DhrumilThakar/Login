package com.example.authentication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.authentication.ForgotPasswordActivity
import com.example.authentication.RegisterActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Find views once in onCreate
        val emailInput = findViewById<EditText>(R.id.emailInput)
        val passwordInput = findViewById<EditText>(R.id.passwordInput)
        val loginBtn = findViewById<Button>(R.id.loginBtn)
        val toRegister = findViewById<TextView>(R.id.toRegister)
        val toForgot = findViewById<TextView>(R.id.toForgot) // Find the "Forgot Password?" TextView

        loginBtn.setOnClickListener {
            val email = emailInput.text.toString()
            val password = passwordInput.text.toString()

            if (email == "admin@example.com" && password == "admin123") {
                Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show()
                // TODO: Navigate to Dashboard
                // val intent = Intent(this, DashboardActivity::class.java)
                // startActivity(intent)
                // finish() // Optional: finish LoginActivity so user can't go back
            } else {
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show()
            }
        }

        toRegister.setOnClickListener {
            // Create an Intent to start RegisterActivity
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        // Set OnClickListener for the "Forgot Password?" TextView
        toForgot.setOnClickListener {
            val intent = Intent(this, ForgotPasswordActivity::class.java)
            startActivity(intent)
        }
    }
}