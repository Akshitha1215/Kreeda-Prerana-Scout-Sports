package com.example.kreedapreranascoutsports;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class TeacherDashboardActivity extends AppCompatActivity {

    CardView addStudentCard;
    CardView viewStudentCard;
    CardView performanceCard;
    CardView leaderboardCard;
    CardView analyticsCard;
    CardView logoutCard;

    BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.teacher_dashboard);

        // Cards

        addStudentCard =
                findViewById(R.id.addStudentCard);

        viewStudentCard =
                findViewById(R.id.viewStudentCard);

        performanceCard =
                findViewById(R.id.performanceCard);

        leaderboardCard =
                findViewById(R.id.leaderboardCard);

        analyticsCard =
                findViewById(R.id.analyticsCard);

        logoutCard =
                findViewById(R.id.logoutCard);

        // Bottom Navigation

        bottomNavigation =
                findViewById(R.id.bottomNavigation);

        // Add Athlete

        addStudentCard.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            TeacherDashboardActivity.this,
                            AddStudentActivity.class
                    )
            );

        });

        // Athlete List

        viewStudentCard.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            TeacherDashboardActivity.this,
                            ViewStudentsActivity.class
                    )
            );

        });

        // Trial Logger

        performanceCard.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            TeacherDashboardActivity.this,
                            PerformanceInputActivity.class
                    )
            );

        });

        // Leaderboard

        leaderboardCard.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            TeacherDashboardActivity.this,
                            LeaderboardActivity.class
                    )
            );

        });

        // Analytics

        analyticsCard.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            TeacherDashboardActivity.this,
                            LeaderboardActivity.class
                    )
            );

        });

        // Logout

        logoutCard.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            TeacherDashboardActivity.this,
                            MainActivity.class
                    )
            );

            finish();

        });

        // Bottom Navigation Clicks

        bottomNavigation.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            // Home

            if(id == R.id.nav_home) {

                return true;

            }

            // Athletes

            else if(id == R.id.nav_students) {

                startActivity(
                        new Intent(
                                TeacherDashboardActivity.this,
                                ViewStudentsActivity.class
                        )
                );

                return true;

            }

            // Timer

            else if(id == R.id.nav_timer) {

                startActivity(
                        new Intent(
                                TeacherDashboardActivity.this,
                                StopwatchActivity.class
                        )
                );

                return true;

            }

            // Leaderboard

            else if(id == R.id.nav_leaderboard) {

                startActivity(
                        new Intent(
                                TeacherDashboardActivity.this,
                                LeaderboardActivity.class
                        )
                );

                return true;

            }

            // Profile

            else if(id == R.id.nav_profile) {

                return true;
            }

            return false;

        });

    }
}
