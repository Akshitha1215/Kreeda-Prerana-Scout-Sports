package com.example.kreedapreranascoutsports

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StudentAttendanceAdapter(
    private val attendanceList: List<Attendance>
) : RecyclerView.Adapter<StudentAttendanceAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvAttendance: TextView = itemView.findViewById(R.id.tvAttendance)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.student_attendance_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val attendance = attendanceList[position]
        holder.tvAttendance.text = "👤 ${attendance.studentName}\n📌 ${attendance.status}\n📅 ${attendance.date}"
    }

    override fun getItemCount(): Int = attendanceList.size
}