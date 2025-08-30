package com.example.log_in_activity

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class WelcomeActivity : AppCompatActivity() {

    private lateinit var welcomeTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)


        welcomeTextView = findViewById(R.id.welcomeTextView)


        val username = intent.getStringExtra("USERNAME") ?: "User"
        

        welcomeTextView.text = "Welcome, $username!\n\nYou have successfully logged in."
    }
}
