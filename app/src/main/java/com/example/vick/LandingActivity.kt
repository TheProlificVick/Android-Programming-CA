package com.example.vick

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LandingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_landing)

        val emailTextView = findViewById<TextView>(R.id.emailTextView)
        val phoneTextView = findViewById<TextView>(R.id.phoneTextView)
        val passwordTextView = findViewById<TextView>(R.id.passwordTextView)
        val genderTextView = findViewById<TextView>(R.id.genderTextView)

        val email = intent.getStringExtra("USER_EMAIL")
        val phone = intent.getStringExtra("USER_PHONE")
        val password = intent.getStringExtra("USER_PASSWORD")
        val gender = intent.getStringExtra("USER_GENDER")

        emailTextView.text = "Email: $email"
        passwordTextView.text = "Password: $password"

        phoneTextView.text = if (phone != null) "Phone: $phone" else ""
        genderTextView.text = if (gender != null) "Gender: $gender" else ""
    }
}