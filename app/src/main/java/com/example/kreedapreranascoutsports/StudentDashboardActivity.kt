package com.example.kreedapreranascoutsports

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class StudentDashboardActivity : AppCompatActivity() {

    private lateinit var leaderboardBtn: Button
    private lateinit var stopwatchBtn: Button
    private lateinit var logoutBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.student_dashboard)

        leaderboardBtn =
                findViewById(R.id.leaderboardBtn)

        stopwatchBtn =
                findViewById(R.id.stopwatchBtn)

        logoutBtn =
                findViewById(R.id.logoutBtn)

        // Leaderboard

        leaderboardBtn.setOnClickListener {

            startActivity(
                    Intent(
                            this,
                            LeaderboardActivity::class.java
                )
            )
        }

        // Stopwatch

        stopwatchBtn.setOnClickListener {

            startActivity(
                    Intent(
                            this,
                            StopwatchActivity::class.java
                )
            )
        }

        // Logout

        logoutBtn.setOnClickListener {

            startActivity(
                    Intent(
                            this,
                            MainActivity::class.java
                )
            )

            finish()
        }
    }
}