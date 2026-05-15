package com.example.kreedapreranascoutsports

import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter

class AnalyticsFragment : Fragment(R.layout.fragment_analytics) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val barChart = view.findViewById<BarChart>(R.id.barChart)

        val students = StudentRepository.getStudents()
            .sortedByDescending { it.score } // ⭐ IMPORTANT: ranking

        val entries = ArrayList<BarEntry>()
        val names = ArrayList<String>()
        val colors = ArrayList<Int>()

        for (i in students.indices) {

            entries.add(BarEntry(i.toFloat(), students[i].score.toFloat()))
            names.add(students[i].name)

            // 🥇 TOP 3 COLORS
            when (i) {
                0 -> colors.add(Color.parseColor("#4CAF50")) // Gold (Green)
                1 -> colors.add(Color.parseColor("#2196F3")) // Silver (Blue)
                2 -> colors.add(Color.parseColor("#F44336")) // Bronze (Red)
                else -> colors.add(Color.parseColor("#9E9E9E")) // Grey
            }
        }

        val dataSet = BarDataSet(entries, "Student Performance")
        dataSet.colors = colors
        dataSet.valueTextColor = Color.WHITE
        dataSet.valueTextSize = 12f

        val data = BarData(dataSet)
        barChart.data = data

        // X Axis (Names)
        val xAxis = barChart.xAxis
        xAxis.valueFormatter = IndexAxisValueFormatter(names)
        xAxis.position = XAxis.XAxisPosition.BOTTOM
        xAxis.granularity = 1f
        xAxis.textColor = Color.WHITE
        xAxis.labelRotationAngle = -25f

        // Y Axis
        barChart.axisLeft.textColor = Color.WHITE
        barChart.axisRight.isEnabled = false

        // Chart styling
        barChart.setBackgroundColor(Color.BLACK)
        barChart.description.isEnabled = false
        barChart.legend.textColor = Color.WHITE

        barChart.animateY(1200)
        barChart.invalidate()
    }
}