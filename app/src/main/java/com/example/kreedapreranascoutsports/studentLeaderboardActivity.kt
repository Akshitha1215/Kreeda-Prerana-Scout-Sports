package com.example.kreedapreranascoutsports

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class StudentLeaderboardActivity
    : AppCompatActivity() {

    private lateinit var recyclerLeaderboard:
            RecyclerView

    private lateinit var database:
            DatabaseReference

    private val studentList =
        ArrayList<Student>()

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_student_leaderboard
        )

        recyclerLeaderboard =
            findViewById(
                R.id.recyclerLeaderboard
            )

        recyclerLeaderboard.layoutManager =
            LinearLayoutManager(this)

        database = FirebaseDatabase
            .getInstance()
            .getReference("leaderboard")

        loadLeaderboard()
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
                        StudentLeaderboardAdapter(
                            studentList
                        )
                }

                override fun onCancelled(
                    error: DatabaseError
                ) {

                }
            }
        )
    }
}