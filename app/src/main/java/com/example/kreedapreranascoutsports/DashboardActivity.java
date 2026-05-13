package com.example.kreedapreranascoutsports;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    Button addStudentBtn;
    Button viewStudentsBtn;
    Button leaderboardBtn;
    Button performanceBtn;
    Button stopwatchBtn;
    Button logoutBtn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.dashboard);

        addStudentBtn =
                findViewById(R.id.addStudentBtn);

        viewStudentsBtn =
                findViewById(R.id.viewStudentsBtn);

        leaderboardBtn =
                findViewById(R.id.leaderboardBtn);

        performanceBtn =
                findViewById(R.id.performanceBtn);

        stopwatchBtn =
                findViewById(R.id.stopwatchBtn);

        logoutBtn =
                findViewById(R.id.logoutBtn);

        // Add Student

        addStudentBtn.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            DashboardActivity.this,
                            AddStudentActivity.class
                    );

            startActivity(intent);
        });

        // View Students

        viewStudentsBtn.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            DashboardActivity.this,
                            ViewStudentsActivity.class
                    );

            startActivity(intent);
        });

        // Leaderboard

        leaderboardBtn.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            DashboardActivity.this,
                            LeaderboardActivity.class
                    );

            startActivity(intent);
        });

        // Performance

        performanceBtn.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            DashboardActivity.this,
                            PerformanceInputActivity.class
                    );

            startActivity(intent);
        });

        stopwatchBtn.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            DashboardActivity.this,
                            StopwatchActivity.class
                    );

            startActivity(intent);
        });

        // Logout

        logoutBtn.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            DashboardActivity.this,
                            MainActivity.class
                    );

            startActivity(intent);

            finish();
        });
    }
}