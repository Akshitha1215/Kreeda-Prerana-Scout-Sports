package com.example.kreedapreranascoutsports

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.DatabaseReference

class AttendanceAdapter(
    private val attendanceList: List<Attendance>,
    private val database: DatabaseReference
) : RecyclerView.Adapter<AttendanceAdapter.ViewHolder>() {

    class ViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val tvAttendance: TextView =
            itemView.findViewById(R.id.tvAttendance)

        val btnDelete: Button =
            itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.attendance_item,
                parent,
                false
            )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val attendance =
            attendanceList[position]

        holder.tvAttendance.text =
            "👤 " + attendance.studentName +
                    "\n📌 " + attendance.status +
                    "\n📅 " + attendance.date

        holder.btnDelete.setOnClickListener {

            AlertDialog.Builder(holder.itemView.context)
                .setTitle("Delete Attendance")
                .setMessage("Are you sure?")
                .setPositiveButton("Yes") { _, _ ->

                    if (attendance.id.isNotEmpty()) {

                        database.child(attendance.id)
                            .removeValue()
                    }

                    Toast.makeText(
                        holder.itemView.context,
                        "Deleted Successfully",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                .setNegativeButton("No", null)
                .show()
        }
    }

    override fun getItemCount(): Int {

        return attendanceList.size
    }
}