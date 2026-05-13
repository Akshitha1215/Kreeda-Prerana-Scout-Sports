package com.example.kreedapreranascoutsports;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class PerformanceInputActivity
        extends AppCompatActivity {

    EditText performanceName;
    EditText performanceEvent;
    EditText performanceScore;
    EditText performanceTiming;

    Button savePerformanceBtn;

    DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.performance_input
        );

        performanceName =
                findViewById(R.id.performanceName);

        performanceEvent =
                findViewById(R.id.performanceEvent);

        performanceScore =
                findViewById(R.id.performanceScore);

        performanceTiming =
                findViewById(R.id.performanceTiming);

        savePerformanceBtn =
                findViewById(R.id.savePerformanceBtn);

        databaseReference =
                FirebaseDatabase.getInstance()
                        .getReference("Performance");

        savePerformanceBtn.setOnClickListener(v -> {

            String name =
                    performanceName.getText()
                            .toString();

            String event =
                    performanceEvent.getText()
                            .toString();

            String score =
                    performanceScore.getText()
                            .toString();

            String timing =
                    performanceTiming.getText()
                            .toString();

            if(name.isEmpty()
                    || event.isEmpty()
                    || score.isEmpty()
                    || timing.isEmpty()) {

                Toast.makeText(
                        this,
                        "Fill all fields",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                String id =
                        databaseReference.push()
                                .getKey();

                PerformanceModel performance =
                        new PerformanceModel(
                                name,
                                event,
                                score,
                                timing
                        );

                databaseReference
                        .child(id)
                        .setValue(performance);

                Toast.makeText(
                        this,
                        "Performance Saved",
                        Toast.LENGTH_SHORT
                ).show();

                performanceName.setText("");
                performanceEvent.setText("");
                performanceScore.setText("");
                performanceTiming.setText("");
            }
        });
    }
}