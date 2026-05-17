package com.example.kreedapreranascoutsports

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var btnRegister: Button
    private lateinit var spinnerRole: Spinner

    private lateinit var auth: FirebaseAuth

    private val roles = arrayOf(
        "Student",
        "Teacher"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        btnRegister = findViewById(R.id.btnRegister)
        spinnerRole = findViewById(R.id.spinnerRole)

        auth = FirebaseAuth.getInstance()

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            roles
        )

        spinnerRole.adapter = adapter

        btnRegister.setOnClickListener {

            registerUser()
        }

        btnLogin.setOnClickListener {

            loginUser()
        }
    }

    private fun registerUser() {

        val email =
            etEmail.text.toString().trim()

        val password =
            etPassword.text.toString().trim()

        if (email.isEmpty() || password.isEmpty()) {

            Toast.makeText(
                this,
                "Enter all fields",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        auth.createUserWithEmailAndPassword(
            email,
            password
        ).addOnCompleteListener {

            if (it.isSuccessful) {

                Toast.makeText(
                    this,
                    "Registration Successful",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                Toast.makeText(
                    this,
                    it.exception?.message,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun loginUser() {

        val email =
            etEmail.text.toString().trim()

        val password =
            etPassword.text.toString().trim()

        val role =
            spinnerRole.selectedItem.toString()

        if (email.isEmpty() || password.isEmpty()) {

            Toast.makeText(
                this,
                "Enter all fields",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        auth.signInWithEmailAndPassword(
            email,
            password
        ).addOnCompleteListener {

            if (it.isSuccessful) {

                Toast.makeText(
                    this,
                    "Login Successful",
                    Toast.LENGTH_SHORT
                ).show()

                if (role == "Student") {

                    startActivity(
                        Intent(
                            this,
                            StudentDashboardActivity::class.java
                        )
                    )

                } else {

                    startActivity(
                        Intent(
                            this,
                            TeacherDashboardActivity::class.java
                        )
                    )
                }

                finish()

            } else {

                Toast.makeText(
                    this,
                    it.exception?.message,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}