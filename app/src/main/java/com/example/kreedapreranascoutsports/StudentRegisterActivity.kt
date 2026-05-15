package com.example.kreedapreranascoutsports

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class StudentRegisterActivity : AppCompatActivity() {

    private lateinit var emailEditText: EditText
    private lateinit var passwordEditText: EditText

    private lateinit var registerBtn: Button

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_student_register)

        auth = FirebaseAuth.getInstance()

        emailEditText =
                findViewById(R.id.etEmail)

        passwordEditText =
                findViewById(R.id.etPassword)

        registerBtn =
                findViewById(R.id.btnRegister)

        registerBtn.setOnClickListener {

            val email =
                    emailEditText.text
                            .toString()
                            .trim()

            val password =
                    passwordEditText.text
                            .toString()
                            .trim()

            if (email.isEmpty() || password.isEmpty()) {

                Toast.makeText(
                        this,
                        "Enter all fields",
                        Toast.LENGTH_SHORT
                ).show()

            } else {

                auth.createUserWithEmailAndPassword(
                        email,
                        password
                ).addOnCompleteListener { task ->

                    if (task.isSuccessful) {

                        Toast.makeText(
                                this,
                                "Registration Successful",
                                Toast.LENGTH_SHORT
                        ).show()

                        finish()

                    } else {

                        Toast.makeText(
                                this,
                                task.exception?.message,
                                Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        }
    }
}