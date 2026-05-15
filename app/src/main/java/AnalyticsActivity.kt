package com.example.kreedapreranascoutsports

import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.google.firebase.database.*

class AnalyticsActivity : AppCompatActivity() {

    private lateinit var barChart: BarChart

    private lateinit var databaseReference: DatabaseReference

    private val studentNames = ArrayList<String>()

    private val scoreEntries = ArrayList<BarEntry>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_analytics)

        barChart = findViewById(R.id.barChart)

        databaseReference =
            FirebaseDatabase.getInstance()
                .getReference("Performance")

        loadPerformanceData()
    }

    private fun loadPerformanceData() {

        databaseReference.addValueEventListener(
            object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    studentNames.clear()

                    scoreEntries.clear()

                    var index = 0f

                    for (dataSnapshot in snapshot.children) {

                        val performance =
                            dataSnapshot.getValue(
                                PerformanceModel::class.java
                            )

                        if (performance != null) {

                            val score =
                                performance.score.toFloatOrNull()

                            if (score != null) {

                                studentNames.add(performance.name)

                                scoreEntries.add(
                                    BarEntry(index, score)
                                )

                                index++
                            }
                        }
                    }

                    showGraph()
                }

                override fun onCancelled(error: DatabaseError) {

                    Toast.makeText(
                        this@AnalyticsActivity,
                        "Failed to Load Analytics",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        )
    }

    private fun showGraph() {

        val dataSet =
            BarDataSet(scoreEntries, "Student Performance")

        dataSet.color = Color.parseColor("#3F51B5")

        dataSet.valueTextSize = 14f

        val barData = BarData(dataSet)

        barChart.data = barData

        barChart.description.isEnabled = false

        barChart.setFitBars(true)

        barChart.animateY(1500)

        val xAxis = barChart.xAxis

        xAxis.valueFormatter =
            IndexAxisValueFormatter(studentNames)

        xAxis.position = XAxis.XAxisPosition.BOTTOM

        xAxis.granularity = 1f

        xAxis.setDrawGridLines(false)

        barChart.axisRight.isEnabled = false

        barChart.invalidate()
    }
}