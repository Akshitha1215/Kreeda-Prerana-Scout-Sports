package com.example.kreedapreranascoutsports

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.firebase.database.*

class TeacherDashboardActivity : AppCompatActivity() {

    private lateinit var addStudentCard: CardView

    private lateinit var viewStudentCard: CardView

    private lateinit var performanceCard: CardView

    private lateinit var leaderboardCard: CardView

    private lateinit var analyticsCard: CardView

    private lateinit var logoutCard: CardView

    private lateinit var analyticsBtn: Button

    // DASHBOARD COUNTS

    private lateinit var athletesCount: TextView

    private lateinit var trialsCount: TextView

    private lateinit var badgesCount: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.teacher_dashboard)

        // CONNECT XML IDS

        addStudentCard =
            findViewById(R.id.addStudentCard)

        viewStudentCard =
            findViewById(R.id.viewStudentCard)

        performanceCard =
            findViewById(R.id.performanceCard)

        leaderboardCard =
            findViewById(R.id.leaderboardCard)

        analyticsCard =
            findViewById(R.id.analyticsCard)

        logoutCard =
            findViewById(R.id.logoutCard)

        analyticsBtn =
            findViewById(R.id.analyticsBtn)

        // COUNT TEXTVIEWS

        athletesCount =
            findViewById(R.id.athletesCount)

        trialsCount =
            findViewById(R.id.trialsCount)

        badgesCount =
            findViewById(R.id.badgesCount)

        // LOAD COUNTS

        loadDashboardCounts()

        // ADD STUDENT

        addStudentCard.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AddStudentActivity::class.java
                )
            )
        }

        // VIEW STUDENTS

        viewStudentCard.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ViewStudentsActivity::class.java
                )
            )
        }

        // PERFORMANCE

        performanceCard.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    PerformanceInputActivity::class.java
                )
            )
        }

        // LEADERBOARD

        leaderboardCard.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    LeaderboardActivity::class.java
                )
            )
        }

        // ANALYTICS

        analyticsCard.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AnalyticsActivity::class.java
                )
            )
        }

        analyticsBtn.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AnalyticsActivity::class.java
                )
            )
        }

        // LOGOUT

        logoutCard.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    MainActivity::class.java
                )
            )

            finish()
        }
    }

    // LOAD DASHBOARD COUNTS

    private fun loadDashboardCounts() {

        // ATHLETES COUNT

        FirebaseDatabase.getInstance()
            .getReference("Students")
            .addValueEventListener(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    athletesCount.text =
                        snapshot.childrenCount.toString()
                }

                override fun onCancelled(error: DatabaseError) {
                }
            })

        // TRIALS COUNT

        FirebaseDatabase.getInstance()
            .getReference("Performance")
            .addValueEventListener(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    trialsCount.text =
                        snapshot.childrenCount.toString()
                }

                override fun onCancelled(error: DatabaseError) {
                }
            })

        // BADGES COUNT

        badgesCount.text = "0"
    }
}