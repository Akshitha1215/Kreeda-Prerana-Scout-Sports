package com.example.kreedapreranascoutsports;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class StudentDashboardActivity
        extends AppCompatActivity {

    Button leaderboardBtn;
    Button stopwatchBtn;
    Button logoutBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.student_dashboard
        );

        leaderboardBtn =
                findViewById(R.id.leaderboardBtn);

        stopwatchBtn =
                findViewById(R.id.stopwatchBtn);

        logoutBtn =
                findViewById(R.id.logoutBtn);

        // Leaderboard

        leaderboardBtn.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            StudentDashboardActivity.this,
                            LeaderboardActivity.class
                    )
            );
        });

        // Stopwatch

        stopwatchBtn.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            StudentDashboardActivity.this,
                            StopwatchActivity.class
                    )
            );
        });

        // Logout

        logoutBtn.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            StudentDashboardActivity.this,
                            MainActivity.class
                    )
            );

            finish();
        });
    }
}
