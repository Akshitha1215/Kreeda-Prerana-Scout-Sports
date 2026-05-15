package com.example.kreedapreranascoutsports

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    private lateinit var addStudentBtn: Button
    private lateinit var viewStudentsBtn: Button
    private lateinit var leaderboardBtn: Button
    private lateinit var performanceBtn: Button
    private lateinit var stopwatchBtn: Button
    private lateinit var logoutBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.dashboard)

        // 🔹 Bind Views
        addStudentBtn = findViewById(R.id.addStudentBtn)
        viewStudentsBtn = findViewById(R.id.viewStudentsBtn)
        leaderboardBtn = findViewById(R.id.leaderboardBtn)
        performanceBtn = findViewById(R.id.performanceBtn)
        stopwatchBtn = findViewById(R.id.stopwatchBtn)
        logoutBtn = findViewById(R.id.logoutBtn)

        // 🔥 ADD STUDENT
        addStudentBtn.setOnClickListener {
            startActivity(Intent(this, AddStudentActivity::class.java))
        }

        // 👨‍🎓 VIEW STUDENTS
        viewStudentsBtn.setOnClickListener {
            startActivity(Intent(this, ViewStudentsActivity::class.java))
        }

        // 🏆 LEADERBOARD
        leaderboardBtn.setOnClickListener {
            startActivity(Intent(this, LeaderboardActivity::class.java))
        }

        // 📊 PERFORMANCE INPUT
        performanceBtn.setOnClickListener {
            startActivity(Intent(this, PerformanceInputActivity::class.java))
        }

        // ⏱ STOPWATCH
        stopwatchBtn.setOnClickListener {
            startActivity(Intent(this, StopwatchActivity::class.java))
        }

        // 🚪 LOGOUT (CLEAN FLOW)
        logoutBtn.setOnClickListener {

            // If Firebase is used, you can also logout like this:
            // FirebaseAuth.getInstance().signOut()

            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)

            finish()
        }
    }
}