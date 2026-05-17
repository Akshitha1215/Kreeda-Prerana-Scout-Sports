package com.example.kreedapreranascoutsports

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class StudentDashboardActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView

    private lateinit var btnViewLeaderboard: Button
    private lateinit var btnViewAttendance: Button
    private lateinit var btnViewEvents: Button
    private lateinit var btnViewPerformance: Button
    private lateinit var btnViewAchievements: Button
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_student_dashboard)

        tvWelcome =
            findViewById(R.id.tvWelcome)

        btnViewLeaderboard =
            findViewById(R.id.btnViewLeaderboard)

        btnViewAttendance =
            findViewById(R.id.btnViewAttendance)

        btnViewEvents =
            findViewById(R.id.btnViewEvents)

        btnViewPerformance =
            findViewById(R.id.btnViewPerformance)

        btnViewAchievements =
            findViewById(R.id.btnViewAchievements)

        btnLogout =
            findViewById(R.id.btnLogout)

        val user =
            FirebaseAuth.getInstance().currentUser

        tvWelcome.text =
            "Welcome, Student\n${user?.email}"

        btnViewLeaderboard.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    StudentLeaderboardActivity::class.java
                )
            )
        }

        btnViewAttendance.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    StudentAttendanceActivity::class.java
                )
            )
        }

        btnViewEvents.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    EventActivity::class.java
                )
            )
        }

        btnViewPerformance.setOnClickListener {
            startActivity(Intent(this, PerformanceActivity::class.java))
        }

        btnViewAchievements.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AchievementActivity::class.java
                )
            )
        }

        btnLogout.setOnClickListener {

            FirebaseAuth.getInstance().signOut()

            finish()
        }
    }
}