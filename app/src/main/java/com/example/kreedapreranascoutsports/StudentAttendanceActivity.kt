package com.example.kreedapreranascoutsports

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class StudentAttendanceActivity : AppCompatActivity() {

    private lateinit var recyclerAttendance: RecyclerView
    private lateinit var database: DatabaseReference
    private val attendanceList = ArrayList<Attendance>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_attendance)

        recyclerAttendance = findViewById(R.id.recyclerAttendance)
        recyclerAttendance.layoutManager = LinearLayoutManager(this)

        database = FirebaseDatabase.getInstance().getReference("attendance")

        loadAttendance()
    }

    private fun loadAttendance() {
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                attendanceList.clear()
                for (data in snapshot.children) {
                    val attendance = data.getValue(Attendance::class.java)
                    if (attendance != null) {
                        attendanceList.add(attendance)
                    }
                }
                recyclerAttendance.adapter = StudentAttendanceAdapter(attendanceList)
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@StudentAttendanceActivity, error.message, Toast.LENGTH_SHORT).show()
            }
        })
    }
}