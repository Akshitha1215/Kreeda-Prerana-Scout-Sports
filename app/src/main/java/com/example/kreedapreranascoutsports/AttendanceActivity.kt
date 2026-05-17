package com.example.kreedapreranascoutsports

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class AttendanceActivity : AppCompatActivity() {

    private lateinit var etStudentName: EditText
    private lateinit var spinnerStatus: Spinner
    private lateinit var btnSaveAttendance: Button
    private lateinit var recyclerAttendance: RecyclerView

    private lateinit var database: DatabaseReference

    private val attendanceList =
        ArrayList<Attendance>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_attendance)

        etStudentName =
            findViewById(R.id.etStudentName)

        spinnerStatus =
            findViewById(R.id.spinnerStatus)

        btnSaveAttendance =
            findViewById(R.id.btnSaveAttendance)

        recyclerAttendance =
            findViewById(R.id.recyclerAttendance)

        recyclerAttendance.layoutManager =
            LinearLayoutManager(this)

        val statusOptions = arrayOf(
            "Present",
            "Absent"
        )

        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            statusOptions
        )

        spinnerStatus.adapter = spinnerAdapter

        database = FirebaseDatabase
            .getInstance()
            .getReference("attendance")

        btnSaveAttendance.setOnClickListener {

            saveAttendance()
        }

        loadAttendance()
    }

    private fun saveAttendance() {

        val studentName =
            etStudentName.text.toString().trim()

        val status =
            spinnerStatus.selectedItem.toString()

        if (studentName.isEmpty()) {

            Toast.makeText(
                this,
                "Enter Student Name",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val attendanceId =
            database.push().key

        if (attendanceId == null) {

            Toast.makeText(
                this,
                "Failed to Generate ID",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val attendance = Attendance(
            id = attendanceId,
            studentName = studentName,
            status = status,
            date = "Today"
        )

        database.child(attendanceId)
            .setValue(attendance)
            .addOnSuccessListener {

                Toast.makeText(
                    this,
                    "Attendance Saved Successfully",
                    Toast.LENGTH_SHORT
                ).show()

                etStudentName.text.clear()
            }
            .addOnFailureListener {

                Toast.makeText(
                    this,
                    "Failed to Save Attendance",
                    Toast.LENGTH_SHORT
                ).show()
            }
    }

    private fun loadAttendance() {

        database.addValueEventListener(
            object : ValueEventListener {

                override fun onDataChange(
                    snapshot: DataSnapshot
                ) {

                    attendanceList.clear()

                    for (data in snapshot.children) {

                        val attendance =
                            data.getValue(
                                Attendance::class.java
                            )

                        if (attendance != null) {

                            attendanceList.add(attendance)
                        }
                    }

                    recyclerAttendance.adapter =
                        AttendanceAdapter(
                            attendanceList,
                            database
                        )
                }

                override fun onCancelled(
                    error: DatabaseError
                ) {

                    Toast.makeText(
                        this@AttendanceActivity,
                        error.message,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        )
    }
}