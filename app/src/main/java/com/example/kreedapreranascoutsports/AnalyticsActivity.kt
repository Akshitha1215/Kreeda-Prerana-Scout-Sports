package com.example.kreedapreranascoutsports

import android.graphics.Color
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.utils.ColorTemplate
import com.google.firebase.database.*

class AnalyticsActivity : AppCompatActivity() {

    private lateinit var tvTotalStudents: TextView
    private lateinit var tvTopPerformer: TextView
    private lateinit var tvHighestScore: TextView
    private lateinit var tvAverageScore: TextView

    private lateinit var barChart: BarChart

    private lateinit var database: DatabaseReference

    private val studentList =
        ArrayList<Student>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_analytics)

        tvTotalStudents =
            findViewById(R.id.tvTotalStudents)

        tvTopPerformer =
            findViewById(R.id.tvTopPerformer)

        tvHighestScore =
            findViewById(R.id.tvHighestScore)

        tvAverageScore =
            findViewById(R.id.tvAverageScore)

        barChart =
            findViewById(R.id.barChart)

        database = FirebaseDatabase
            .getInstance()
            .getReference("leaderboard")

        loadAnalytics()
    }

    private fun loadAnalytics() {

        database.addValueEventListener(
            object : ValueEventListener {

                override fun onDataChange(
                    snapshot: DataSnapshot
                ) {

                    studentList.clear()

                    for (data in snapshot.children) {

                        val student =
                            data.getValue(
                                Student::class.java
                            )

                        if (student != null) {

                            studentList.add(student)
                        }
                    }

                    updateAnalytics()
                }

                override fun onCancelled(
                    error: DatabaseError
                ) {

                }
            }
        )
    }

    private fun updateAnalytics() {

        if (studentList.isEmpty()) {

            return
        }

        val totalStudents =
            studentList.size

        val topStudent =
            studentList.maxByOrNull {
                it.score
            }

        val highestScore =
            topStudent?.score ?: 0

        val averageScore =
            studentList.map {
                it.score
            }.average()

        tvTotalStudents.text =
            "👥 Total Students : $totalStudents"

        tvTopPerformer.text =
            "🏆 Top Performer : ${topStudent?.name}"

        tvHighestScore.text =
            "🔥 Highest Score : $highestScore"

        tvAverageScore.text =
            "📊 Average Score : %.2f"
                .format(averageScore)

        loadChart()
    }

    private fun loadChart() {

        val entries =
            ArrayList<BarEntry>()

        for (i in studentList.indices) {

            entries.add(
                BarEntry(
                    i.toFloat(),
                    studentList[i].score.toFloat()
                )
            )
        }

        val dataSet =
            BarDataSet(
                entries,
                "Student Performance"
            )

        dataSet.colors =
            ColorTemplate.MATERIAL_COLORS.toList()

        dataSet.valueTextColor =
            Color.BLACK

        dataSet.valueTextSize =
            14f

        val barData =
            BarData(dataSet)

        barChart.data = barData

        barChart.description.isEnabled =
            false

        barChart.animateY(1500)

        barChart.invalidate()
    }
}