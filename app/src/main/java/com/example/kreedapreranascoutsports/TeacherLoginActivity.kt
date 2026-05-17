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

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvRegister: TextView

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_teacher_login)

        etEmail =
            findViewById(R.id.etEmail)

        etPassword =
            findViewById(R.id.etPassword)

        btnLogin =
            findViewById(R.id.btnLogin)

        tvRegister =
            findViewById(R.id.tvRegister)

        auth = FirebaseAuth.getInstance()

        btnLogin.setOnClickListener {

            loginTeacher()
        }

        tvRegister.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    TeacherRegisterActivity::class.java
                )
            )
        }
    }

    private fun loginTeacher() {

        val email =
            etEmail.text.toString().trim()

        val password =
            etPassword.text.toString().trim()

        auth.signInWithEmailAndPassword(
            email,
            password
        )
            .addOnSuccessListener {

                startActivity(
                    Intent(
                        this,
                        TeacherDashboardActivity::class.java
                    )
                )

                finish()
            }
            .addOnFailureListener {

                Toast.makeText(
                    this,
                    "Teacher Login Failed",
                    Toast.LENGTH_SHORT
                ).show()
            }
    }
}