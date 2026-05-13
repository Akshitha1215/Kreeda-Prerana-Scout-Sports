package com.example.kreedapreranascoutsports;

import android.os.Bundle;
import android.os.SystemClock;
import android.widget.Button;
import android.widget.Chronometer;

import androidx.appcompat.app.AppCompatActivity;

public class StopwatchActivity
        extends AppCompatActivity {

    Chronometer chronometer;

    Button startBtn, stopBtn, resetBtn;

    boolean running = false;

    long pauseOffset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.stopwatch);

        chronometer =
                findViewById(R.id.chronometer);

        startBtn =
                findViewById(R.id.startBtn);

        stopBtn =
                findViewById(R.id.stopBtn);

        resetBtn =
                findViewById(R.id.resetBtn);

        // START

        startBtn.setOnClickListener(v -> {

            if(!running) {

                chronometer.setBase(
                        SystemClock.elapsedRealtime()
                                - pauseOffset
                );

                chronometer.start();

                running = true;
            }
        });

        // STOP

        stopBtn.setOnClickListener(v -> {

            if(running) {

                chronometer.stop();

                pauseOffset =
                        SystemClock.elapsedRealtime()
                                - chronometer.getBase();

                running = false;
            }
        });

        // RESET

        resetBtn.setOnClickListener(v -> {

            chronometer.setBase(
                    SystemClock.elapsedRealtime()
            );

            pauseOffset = 0;
        });
    }
}
