package com.example.kreedapreranascoutsports

import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.data.*

class AnalyticsFragment : Fragment(R.layout.fragment_analytics) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val barChart = view.findViewById<BarChart>(R.id.barChart)
        val lineChart = view.findViewById<LineChart>(R.id.lineChart)

        setupBarChart(barChart)
        setupLineChart(lineChart)
    }

    private fun setupBarChart(chart: BarChart) {

        val entries = ArrayList<BarEntry>()

        // Example student scores
        entries.add(BarEntry(1f, 80f)) // Student 1
        entries.add(BarEntry(2f, 65f)) // Student 2
        entries.add(BarEntry(3f, 90f)) // Student 3
        entries.add(BarEntry(4f, 70f)) // Student 4

        val dataSet = BarDataSet(entries, "Student Scores")
        dataSet.color = Color.GREEN
        dataSet.valueTextColor = Color.WHITE

        val data = BarData(dataSet)
        chart.data = data

        chart.xAxis.textColor = Color.WHITE
        chart.axisLeft.textColor = Color.WHITE
        chart.axisRight.isEnabled = false
        chart.legend.textColor = Color.WHITE

        chart.description.isEnabled = false
        chart.animateY(1500)
        chart.invalidate()
    }

    private fun setupLineChart(chart: LineChart) {

        val entries = ArrayList<Entry>()

        entries.add(Entry(1f, 50f))
        entries.add(Entry(2f, 60f))
        entries.add(Entry(3f, 75f))
        entries.add(Entry(4f, 90f))

        val dataSet = LineDataSet(entries, "Progress Trend")

        dataSet.color = Color.CYAN
        dataSet.valueTextColor = Color.WHITE
        dataSet.lineWidth = 3f

        val data = LineData(dataSet)
        chart.data = data

        chart.xAxis.textColor = Color.WHITE
        chart.axisLeft.textColor = Color.WHITE
        chart.axisRight.isEnabled = false
        chart.legend.textColor = Color.WHITE

        chart.description.isEnabled = false
        chart.animateX(1500)
        chart.invalidate()
    }
}