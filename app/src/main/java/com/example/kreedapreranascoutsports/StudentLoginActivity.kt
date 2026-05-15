package com.example.kreedapreranascoutsports

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class StudentLoginActivity : AppCompatActivity() {

    private lateinit var emailEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var loginBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.student_login)

        emailEditText = findViewById(R.id.studentEmail)
        passwordEditText = findViewById(R.id.studentPassword)
        loginBtn = findViewById(R.id.studentLoginBtn)

        val registerText: TextView = findViewById(R.id.txtRegister)

        // 🔹 Go to Register Screen
        registerText.setOnClickListener {
            startActivity(
                Intent(this, StudentRegisterActivity::class.java)
            )
        }

        // 🔹 LOGIN BUTTON
        loginBtn.setOnClickListener {

            val email = emailEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            Log.d("LOGIN", "$email $password")

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 🔥 FIREBASE AUTH (USING CLEAN MANAGER - STEP 15)
            FirebaseAuthManager.login(email, password) { success, message ->

                if (success) {

                    Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show()

                    startActivity(
                        Intent(this, StudentDashboardActivity::class.java)
                    )

                    finish()

                } else {

                    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}