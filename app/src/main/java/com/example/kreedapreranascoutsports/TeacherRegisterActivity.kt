package com.example.kreedapreranascoutsports

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class TeacherRegisterActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnRegister: Button

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_teacher_register)

        etName =
            findViewById(R.id.etName)

        etEmail =
            findViewById(R.id.etEmail)

        etPassword =
            findViewById(R.id.etPassword)

        btnRegister =
            findViewById(R.id.btnRegister)

        auth = FirebaseAuth.getInstance()

        btnRegister.setOnClickListener {

            registerTeacher()
        }
    }

    private fun registerTeacher() {

        val name =
            etName.text.toString().trim()

        val email =
            etEmail.text.toString().trim()

        val password =
            etPassword.text.toString().trim()

        if (name.isEmpty()
            || email.isEmpty()
            || password.isEmpty()
        ) {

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
        )
            .addOnSuccessListener {

                Toast.makeText(
                    this,
                    "Teacher Registered Successfully",
                    Toast.LENGTH_SHORT
                ).show()

                startActivity(
                    Intent(
                        this,
                        TeacherLoginActivity::class.java
                    )
                )

                finish()
            }
            .addOnFailureListener {

                Toast.makeText(
                    this,
                    it.message,
                    Toast.LENGTH_SHORT
                ).show()
            }
    }
}