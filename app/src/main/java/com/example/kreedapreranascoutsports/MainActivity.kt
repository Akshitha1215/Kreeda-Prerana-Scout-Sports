package com.example.kreedapreranascoutsports

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var studentBtn: Button
    private lateinit var teacherBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Bottom Navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        // ⭐ LOAD HOME FRAGMENT FIRST (VERY IMPORTANT)
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, HomeFragment())
            .commit()

        bottomNav.setOnItemSelectedListener { item ->

            when (item.itemId) {

                R.id.nav_home -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, HomeFragment())
                        .commit()
                    true
                }

                R.id.nav_leaderboard -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, LeaderboardFragment())
                        .commit()
                    true
                }

                R.id.nav_analytics -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, AnalyticsFragment())
                        .commit()
                    true
                }

                R.id.nav_profile -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, ProfileFragment())
                        .commit()
                    true
                }
                R.id.nav_teacher -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, TeacherFragment())
                        .commit()
                    true
                }

                else -> false
            }
        }
    }
}