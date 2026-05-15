package com.example.kreedapreranascoutsports

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class PerformanceInputActivity : AppCompatActivity() {

    private lateinit var performanceName: EditText
    private lateinit var performanceEvent: EditText
    private lateinit var performanceScore: EditText
    private lateinit var performanceTiming: EditText

    private lateinit var savePerformanceBtn: Button

    private lateinit var databaseReference: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.performance_input)

        performanceName =
                findViewById(R.id.performanceName)

        performanceEvent =
                findViewById(R.id.performanceEvent)

        performanceScore =
                findViewById(R.id.performanceScore)

        performanceTiming =
                findViewById(R.id.performanceTiming)

        savePerformanceBtn =
                findViewById(R.id.savePerformanceBtn)

        databaseReference =
                FirebaseDatabase.getInstance()
                        .getReference("Performance")

        savePerformanceBtn.setOnClickListener {

            val name =
                    performanceName.text
                            .toString()

            val event =
                    performanceEvent.text
                            .toString()

            val score =
                    performanceScore.text
                            .toString()

            val timing =
                    performanceTiming.text
                            .toString()

            if (name.isEmpty()
                    || event.isEmpty()
                    || score.isEmpty()
                    || timing.isEmpty()
            ) {

                Toast.makeText(
                        this,
                        "Fill all fields",
                        Toast.LENGTH_SHORT
                ).show()

            } else {

                val id =
                        databaseReference
                                .push()
                                .key

                val performance =
                        PerformanceModel(
                                name,
                                event,
                                score,
                                timing
                        )

                if (id != null) {

                    databaseReference
                            .child(id)
                            .setValue(performance)
                }

                Toast.makeText(
                        this,
                        "Performance Saved",
                        Toast.LENGTH_SHORT
                ).show()

                performanceName.setText("")

                performanceEvent.setText("")

                performanceScore.setText("")

                performanceTiming.setText("")
            }
        }
    }
}