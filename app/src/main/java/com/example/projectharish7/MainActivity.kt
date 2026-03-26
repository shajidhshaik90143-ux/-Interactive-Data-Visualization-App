package com.example.projectharish7

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val barChart = findViewById<BarChart>(R.id.barChart)

        // DATA
        val entries = ArrayList<BarEntry>()
        entries.add(BarEntry(1f, 10f))
        entries.add(BarEntry(2f, 40f))
        entries.add(BarEntry(3f, 60f))
        entries.add(BarEntry(4f, 30f))
        entries.add(BarEntry(5f, 90f))

        val dataSet = BarDataSet(entries, "Weekly Sales")
        dataSet.color = Color.parseColor("#4CAF50")
        dataSet.valueTextSize = 12f

        val barData = BarData(dataSet)
        barChart.data = barData

        // Animation
        barChart.animateY(2000)

        // Remove description
        barChart.description.isEnabled = false

        // X Axis
        val xAxis = barChart.xAxis
        xAxis.setDrawGridLines(false)
        xAxis.position = XAxis.XAxisPosition.BOTTOM

        // Y Axis
        val leftAxis = barChart.axisLeft
        leftAxis.setDrawGridLines(true)
        leftAxis.axisMinimum = 0f

        // Interaction
        barChart.setTouchEnabled(true)
        barChart.isDragEnabled = true
        barChart.setScaleEnabled(true)

        barChart.invalidate()
    }
}