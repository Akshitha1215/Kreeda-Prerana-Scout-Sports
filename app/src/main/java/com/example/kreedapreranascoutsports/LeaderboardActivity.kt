package com.example.kreedapreranascoutsports

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class LeaderboardActivity : AppCompatActivity() {

    private lateinit var etStudentName: EditText
    private lateinit var etStudentScore: EditText
    private lateinit var btnAddScore: Button
    private lateinit var recyclerLeaderboard: RecyclerView

    private lateinit var database: DatabaseReference

    private val studentList =
        ArrayList<Student>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_leaderboard)

        etStudentName =
            findViewById(R.id.etStudentName)

        etStudentScore =
            findViewById(R.id.etStudentScore)

        btnAddScore =
            findViewById(R.id.btnAddScore)

        recyclerLeaderboard =
            findViewById(R.id.recyclerLeaderboard)

        recyclerLeaderboard.layoutManager =
            LinearLayoutManager(this)

        database = FirebaseDatabase
            .getInstance()
            .getReference("leaderboard")

        btnAddScore.setOnClickListener {

            addStudentScore()
        }

        loadLeaderboard()
    }

    private fun addStudentScore() {

        val studentName =
            etStudentName.text.toString().trim()

        val scoreText =
            etStudentScore.text.toString().trim()

        if (studentName.isEmpty()
            || scoreText.isEmpty()
        ) {

            Toast.makeText(
                this,
                "Enter all fields",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val studentId =
            database.push().key

        if (studentId == null) {

            Toast.makeText(
                this,
                "Failed to Generate ID",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val student = Student(
            id = studentId,
            name = studentName,
            score = scoreText.toInt()
        )

        database.child(studentId)
            .setValue(student)
            .addOnSuccessListener {

                Toast.makeText(
                    this,
                    "Score Added",
                    Toast.LENGTH_SHORT
                ).show()

                etStudentName.text.clear()
                etStudentScore.text.clear()
            }
    }

    private fun loadLeaderboard() {

        database.addValueEventListener(
            object : ValueEventListener {

                override fun onDataChange(
                    snapshot: DataSnapshot
                ) {

                    studentList.clear()

                    for (data in snapshot.children) {

                        val student =
                            data.getValue(
                                Student::class.java
                            )

                        if (student != null) {

                            studentList.add(student)
                        }
                    }

                    studentList.sortByDescending {

                        it.score
                    }

                    recyclerLeaderboard.adapter =
                        LeaderboardAdapter(
                            studentList,
                            database
                        )
                }

                override fun onCancelled(
                    error: DatabaseError
                ) {

                    Toast.makeText(
                        this@LeaderboardActivity,
                        error.message,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        )
    }
}