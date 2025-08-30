package com.example.log_in_activity

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import android.content.Intent

class LoginActivity : AppCompatActivity() {


    private lateinit var titleBarTextView: TextView
    private lateinit var instructionTextView: TextView
    private lateinit var usernameEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var loginButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContentView(R.layout.activity_login)


        titleBarTextView = findViewById(R.id.titleBar)
        instructionTextView = findViewById(R.id.instructionText)
        usernameEditText = findViewById(R.id.usernameEditText)
        passwordEditText = findViewById(R.id.passwordEditText)
        loginButton = findViewById(R.id.loginButton)


        loginButton.setOnClickListener {
            performLogin()
        }
    }

    private fun performLogin() {
        val username = usernameEditText.text.toString().trim()
        val password = passwordEditText.text.toString().trim()


        if (username.isEmpty()) {
            usernameEditText.error = "Username is required"
            usernameEditText.requestFocus()
            Toast.makeText(this, "Please enter your username.", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.isEmpty()) {
            passwordEditText.error = "Password is required"
            passwordEditText.requestFocus()
            Toast.makeText(this, "Please enter your password.", Toast.LENGTH_SHORT).show()
            return
        }


        if (username == "Karla Urquiza" && password == "secret12345") {

            Toast.makeText(this, "Login Successful! Welcome, $username!", Toast.LENGTH_LONG).show()


            val intent = Intent(this, WelcomeActivity::class.java)
            intent.putExtra("USERNAME", username)
            startActivity(intent)


            passwordEditText.text.clear()
        } else {

            Toast.makeText(this, "Invalid username or password.", Toast.LENGTH_LONG).show()

            passwordEditText.text.clear()
            passwordEditText.requestFocus()
        }
    }
}