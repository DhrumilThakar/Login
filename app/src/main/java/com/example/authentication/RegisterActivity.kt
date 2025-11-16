package com.example.authentication

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class RegisterActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    private lateinit var usernameInput: EditText
    private lateinit var emailInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var roleSpinner: Spinner
    private lateinit var registerBtn: Button
    private lateinit var toLogin: TextView



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Firebase
        auth = Firebase.auth
        db = Firebase.firestore

        // UI
        usernameInput = findViewById(R.id.usernameInput)
        emailInput = findViewById(R.id.emailInput)
        passwordInput = findViewById(R.id.passwordInput)
        roleSpinner = findViewById(R.id.roleSpinner)
        registerBtn = findViewById(R.id.registerBtn)
        toLogin = findViewById(R.id.toLogin)

        val roles = arrayOf(getString(R.string.hint_select_role), "User", "Admin")
        roleSpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, roles)

        // Disable button initially
        registerBtn.isEnabled = false

        // Real-time validation
        val watcher = object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                validateForm()
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        }

        usernameInput.addTextChangedListener(watcher)
        emailInput.addTextChangedListener(watcher)
        passwordInput.addTextChangedListener(watcher)

        // Register button
        registerBtn.setOnClickListener {
            val username = usernameInput.text.toString().trim()
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()
            val role = roleSpinner.selectedItem.toString()
            val confirmPasswordInput = findViewById<EditText>(R.id.confirmPasswordInput)

            if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPasswordInput.text.isNullOrEmpty() || role == "--Select Role--") {
                Toast.makeText(this, getString(R.string.error_fill_all_fields), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != confirmPasswordInput.text.toString()) {
                Toast.makeText(this, getString(R.string.error_password_mismatch), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            registerBtn.isEnabled = false

            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this) { task ->
                    registerBtn.isEnabled = true
                    if (task.isSuccessful) {
                        val firebaseUser = auth.currentUser
                        firebaseUser?.let {
                            saveUserDetailsToFirestore(it.uid, username, email, role)
                        }
                        Toast.makeText(this, getString(R.string.success_registration), Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this, LoginActivity::class.java))
                        finish()
                    } else {
                        Toast.makeText(this, "${getString(R.string.error_firebase_registration)}: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                        Log.e("RegisterActivity", "Auth failed", task.exception)
                    }
                }
        }

        toLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun validateForm() {
        registerBtn.isEnabled = isFormValid()
    }

    private fun isFormValid(): Boolean {
        val username = usernameInput.text.toString().trim()
        val email = emailInput.text.toString().trim()
        val password = passwordInput.text.toString().trim()
        val role = roleSpinner.selectedItem.toString()

        if (username.isEmpty()) {
            usernameInput.error = getString(R.string.error_empty_username)
            return false
        }

        if (!username.matches(Regex("^[a-zA-Z0-9_]{3,20}$"))) {
            usernameInput.error = getString(R.string.error_invalid_username)
            return false
        }

        if (email.isEmpty()) {
            emailInput.error = getString(R.string.error_empty_email)
            return false
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailInput.error = getString(R.string.invalid_email)
            return false
        }

        if (password.isEmpty()) {
            passwordInput.error = getString(R.string.error_empty_password)
            return false
        }

        if (!password.matches(Regex("^(?=.*[A-Z])(?=.*\\d)(?=.*[!@#\$%^&*()_+=\\[\\]{};':\"\\\\|,.<>/?-]).{8,}$")
            )) {
            passwordInput.error = getString(R.string.error_password_format)
            return false
        }

        if (role == getString(R.string.hint_select_role)) {
            Toast.makeText(this, getString(R.string.error_role_not_selected), Toast.LENGTH_SHORT).show()
            return false
        }

        return true
    }

    private fun saveUserDetailsToFirestore(userId: String, username: String, email: String, role: String) {
        val user = User(uid = userId, username = username, email = email, role = role)

        db.collection("users").document(userId)
            .set(user)
            .addOnSuccessListener {
                Log.d("Firestore", getString(R.string.success_user_saved))
            }
            .addOnFailureListener { e ->
                Log.w("Firestore", "Error saving user details", e)
                Toast.makeText(this, "Firestore Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }
}
