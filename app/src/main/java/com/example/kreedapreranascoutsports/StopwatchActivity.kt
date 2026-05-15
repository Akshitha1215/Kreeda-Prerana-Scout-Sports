package com.example.kreedapreranascoutsports

import android.os.Bundle
import android.os.SystemClock
import android.widget.Button
import android.widget.Chronometer
import androidx.appcompat.app.AppCompatActivity

class StopwatchActivity : AppCompatActivity() {

    private lateinit var chronometer: Chronometer

    private lateinit var startBtn: Button
    private lateinit var stopBtn: Button
    private lateinit var resetBtn: Button

    private var running = false

    private var pauseOffset: Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.stopwatch)

        chronometer =
                findViewById(R.id.chronometer)

        startBtn =
                findViewById(R.id.startBtn)

        stopBtn =
                findViewById(R.id.stopBtn)

        resetBtn =
                findViewById(R.id.resetBtn)

        // START

        startBtn.setOnClickListener {

            if (!running) {

                chronometer.base =
                        SystemClock.elapsedRealtime() - pauseOffset

                chronometer.start()

                running = true
            }
        }

        // STOP

        stopBtn.setOnClickListener {

            if (running) {

                chronometer.stop()

                pauseOffset =
                        SystemClock.elapsedRealtime() - chronometer.base

                running = false
            }
        }

        // RESET

        resetBtn.setOnClickListener {

            chronometer.base =
                    SystemClock.elapsedRealtime()

            pauseOffset = 0
        }
    }
}