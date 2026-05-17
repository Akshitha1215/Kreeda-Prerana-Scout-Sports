package com.example.kreedapreranascoutsports

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class RoleSelectionActivity : AppCompatActivity() {

    private lateinit var btnTeacher: Button
    private lateinit var btnStudent: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_role_selection)

        btnTeacher =
            findViewById(R.id.btnTeacher)

        btnStudent =
            findViewById(R.id.btnStudent)

        btnTeacher.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    TeacherLoginActivity::class.java
                )
            )
        }

        btnStudent.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    StudentLoginActivity::class.java
                )
            )
        }
    }
}