package com.example.kreedapreranascoutsports

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class TeacherDashboardActivity : AppCompatActivity() {

    private lateinit var tvTotalStudents: TextView
    private lateinit var tvPerformance: TextView

    private lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_teacher_dashboard)

        tvTotalStudents =
            findViewById(R.id.tvTotalStudents)

        tvPerformance =
            findViewById(R.id.tvPerformance)

        database = FirebaseDatabase
            .getInstance()
            .getReference("leaderboard")

        loadDashboardData()

        findViewById<Button>(R.id.btnLeaderboard)
            .setOnClickListener {

                startActivity(
                    Intent(
                        this,
                        LeaderboardActivity::class.java
                    )
                )
            }

        findViewById<Button>(R.id.btnAttendance)
            .setOnClickListener {

                startActivity(
                    Intent(
                        this,
                        AttendanceActivity::class.java
                    )
                )
            }

        findViewById<Button>(R.id.btnEvents)
            .setOnClickListener {

                startActivity(
                    Intent(
                        this,
                        EventActivity::class.java
                    )
                )
            }

        findViewById<Button>(R.id.btnAnalytics)
            .setOnClickListener {

                startActivity(
                    Intent(
                        this,
                        AnalyticsActivity::class.java
                    )
                )
            }

        findViewById<Button>(R.id.btnLogout)
            .setOnClickListener {

                finish()
            }
    }

    private fun loadDashboardData() {

        database.addValueEventListener(
            object : ValueEventListener {

                override fun onDataChange(
                    snapshot: DataSnapshot
                ) {

                    val studentList =
                        ArrayList<Student>()

                    for (data in snapshot.children) {

                        val student =
                            data.getValue(
                                Student::class.java
                            )

                        if (student != null) {

                            studentList.add(student)
                        }
                    }

                    val totalStudents =
                        studentList.size

                    val averageScore =
                        if (studentList.isNotEmpty()) {

                            studentList.map {
                                it.score
                            }.average()

                        } else {

                            0.0
                        }

                    tvTotalStudents.text =
                        totalStudents.toString()

                    tvPerformance.text =
                        "%.1f%%".format(averageScore)
                }

                override fun onCancelled(
                    error: DatabaseError
                ) {

                }
            }
        )
    }
}