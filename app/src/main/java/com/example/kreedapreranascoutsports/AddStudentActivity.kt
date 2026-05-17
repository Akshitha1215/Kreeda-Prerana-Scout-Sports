package com.example.kreedapreranascoutsports

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase

class AddStudentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.add_student)

        val name = findViewById<EditText>(R.id.etName)
        val score = findViewById<EditText>(R.id.etScore)
        val btnAdd = findViewById<Button>(R.id.btnAdd)

        val db = FirebaseDatabase.getInstance().getReference("students")

        btnAdd.setOnClickListener {

            val n = name.text.toString()
            val s = score.text.toString().toIntOrNull()

            if (n.isEmpty() || s == null) {
                Toast.makeText(this, "Enter valid data", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val id = db.push().key!!

            val student = Student(name = n, score = s, id = id)

            db.child(id).setValue(student)
                .addOnSuccessListener {
                    Toast.makeText(this, "Added Successfully", Toast.LENGTH_SHORT).show()
                    name.text.clear()
                    score.text.clear()
                }
        }
    }
}