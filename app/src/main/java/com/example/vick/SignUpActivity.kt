package com.example.vick

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)

        val emailEditText = findViewById<TextInputEditText>(R.id.emailEditText)
        val phoneEditText = findViewById<TextInputEditText>(R.id.phoneEditText)
        val passwordEditText = findViewById<TextInputEditText>(R.id.passwordEditText)
        val genderRadioGroup = findViewById<RadioGroup>(R.id.genderRadioGroup)
        val signUpButton = findViewById<Button>(R.id.signUpButton)

        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                validateAndEnableButton()
            }
            override fun afterTextChanged(s: Editable?) {}
        }

        emailEditText.addTextChangedListener(textWatcher)
        phoneEditText.addTextChangedListener(textWatcher)
        passwordEditText.addTextChangedListener(textWatcher)
        genderRadioGroup.setOnCheckedChangeListener { _, _ -> validateAndEnableButton() }

        signUpButton.setOnClickListener {
            val email = emailEditText.text.toString()
            val phone = phoneEditText.text.toString()
            val password = passwordEditText.text.toString()
            val selectedGenderId = genderRadioGroup.checkedRadioButtonId
            val gender = findViewById<RadioButton>(selectedGenderId).text.toString()

            if (validateInput(email, phone, password, gender)) {
                Toast.makeText(this, "Sign Up Successful", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, LandingActivity::class.java)
                intent.putExtra("USER_EMAIL", email)
                intent.putExtra("USER_PHONE", phone)
                intent.putExtra("USER_PASSWORD", password)
                intent.putExtra("USER_GENDER", gender)
                startActivity(intent)
            }
        }
    }

    private fun validateAndEnableButton() {
        val emailEditText = findViewById<TextInputEditText>(R.id.emailEditText)
        val phoneEditText = findViewById<TextInputEditText>(R.id.phoneEditText)
        val passwordEditText = findViewById<TextInputEditText>(R.id.passwordEditText)
        val genderRadioGroup = findViewById<RadioGroup>(R.id.genderRadioGroup)
        val signUpButton = findViewById<Button>(R.id.signUpButton)

        val email = emailEditText.text.toString()
        val phone = phoneEditText.text.toString()
        val password = passwordEditText.text.toString()
        val genderSelected = genderRadioGroup.checkedRadioButtonId != -1

        signUpButton.isEnabled = validateInput(email, phone, password, if (genderSelected) "dummy" else "", false)
    }

    private fun validateInput(email: String, phone: String, password: String, gender: String, showToast: Boolean = true): Boolean {
        val isEmailValid = Patterns.EMAIL_ADDRESS.matcher(email).matches()
        val isPhoneValid = phone.isNotEmpty()
        val isPasswordValid = password.length > 8
        val isGenderValid = gender.isNotEmpty()

        if (!isEmailValid && showToast) Toast.makeText(this, "Invalid email address", Toast.LENGTH_SHORT).show()
        if (!isPhoneValid && showToast) Toast.makeText(this, "Phone number cannot be empty", Toast.LENGTH_SHORT).show()
        if (!isPasswordValid && showToast) Toast.makeText(this, "Password must be longer than 8 characters", Toast.LENGTH_SHORT).show()
        if (!isGenderValid && showToast) Toast.makeText(this, "Please select a gender", Toast.LENGTH_SHORT).show()

        return isEmailValid && isPhoneValid && isPasswordValid && isGenderValid
    }
}