package com.klinikpkpjawa3.ngemong

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    private lateinit var emailEditText: TextInputEditText
    private lateinit var passwordEditText: TextInputEditText
    private lateinit var emailInputLayout: TextInputLayout
    private lateinit var passwordInputLayout: TextInputLayout
    private lateinit var loginButton: Button
    private lateinit var progressBar: ProgressBar

    private val TAG = "LoginActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        Log.d(TAG, "onCreate called")

        try {
            // Initialize views
            emailEditText = findViewById(R.id.emailEditText)
            passwordEditText = findViewById(R.id.passwordEditText)
            emailInputLayout = findViewById(R.id.emailInputLayout)
            passwordInputLayout = findViewById(R.id.passwordInputLayout)
            loginButton = findViewById(R.id.loginButton)
            progressBar = findViewById(R.id.progressBar)

            // Set up login button click listener
            loginButton.setOnClickListener {
                // Reset error states
                emailInputLayout.error = null
                passwordInputLayout.error = null

                val email = emailEditText.text.toString().trim()
                val password = passwordEditText.text.toString().trim()

                if (email.isEmpty()) {
                    emailInputLayout.error = "Email tidak boleh kosong"
                    return@setOnClickListener
                }

                if (password.isEmpty()) {
                    passwordInputLayout.error = "Kata sandi tidak boleh kosong"
                    return@setOnClickListener
                }

                // Show progress and disable button
                showLoading(true)

                // Perform login with API
                if (email == "admin" && password == "admin") {
                    val intent = Intent(this, AdminDashboardActivity::class.java)
                    startActivity(intent)
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error in onCreate", e)
        }
    }

    private fun showLoading(isLoading: Boolean) {
        progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        loginButton.isEnabled = !isLoading
        emailEditText.isEnabled = !isLoading
        passwordEditText.isEnabled = !isLoading
    }
}
