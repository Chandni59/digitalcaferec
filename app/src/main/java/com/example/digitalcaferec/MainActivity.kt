package com.example.digitalcaferec// 🔴 Replace with your package name

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class ASS6 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val emailField = findViewById<EditText>(R.id.editEmail)
        val passwordField = findViewById<EditText>(R.id.editPassword)
        val validateBtn = findViewById<Button>(R.id.btnValidate)

        validateBtn.setOnClickListener {

            val email = emailField.text.toString().trim()
            val password = passwordField.text.toString().trim()

            // i) Check empty fields
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Fields cannot be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ii) College Email Validation (example: must end with .edu or college domain)
            val collegeEmailPattern = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.edu$")
            if (!email.matches(collegeEmailPattern)) {
                Toast.makeText(this, "Enter valid college email ID (.edu)", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // iii) Password Validation
            val passwordPattern = Regex("^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#\$%^&+=!]).{12,}$")
            if (!password.matches(passwordPattern)) {
                Toast.makeText(
                    this,
                    "Password must have 1 uppercase, 1 number, 1 special symbol & min 12 characters",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Validation Successful!", Toast.LENGTH_SHORT).show()
        }
    }
}