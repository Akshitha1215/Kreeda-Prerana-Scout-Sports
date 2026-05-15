package com.example.kreedapreranascoutsports

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class TeacherLoginActivity : AppCompatActivity() {

    private lateinit var emailEditText: EditText
    private lateinit var passwordEditText: EditText

    private lateinit var loginBtn: Button

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.teacher_login)

        auth = FirebaseAuth.getInstance()

        emailEditText =
                findViewById(R.id.teacherEmail)

        passwordEditText =
                findViewById(R.id.teacherPassword)

        loginBtn =
                findViewById(R.id.teacherLoginBtn)

        val registerText: TextView =
                findViewById(R.id.teacherRegisterText)

        // REGISTER PAGE

        registerText.setOnClickListener {

            val intent = Intent(
                    this,
                    TeacherRegisterActivity::class.java
            )

            startActivity(intent)
        }

        // LOGIN BUTTON

        loginBtn.setOnClickListener {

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

                auth.signInWithEmailAndPassword(
                        email,
                        password
                ).addOnCompleteListener { task ->

                    if (task.isSuccessful) {

                        Toast.makeText(
                                this,
                                "Teacher Login Successful",
                                Toast.LENGTH_SHORT
                        ).show()

                        val intent = Intent(
                                this,
                                TeacherDashboardActivity::class.java
                        )

                        startActivity(intent)

                    } else {

                        Toast.makeText(
                                this,
                                "Invalid Teacher Login",
                                Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        }
    }
}