package com.example.kreedapreranascoutsports

import com.google.firebase.database.FirebaseDatabase

object FirebaseRepository {
    private val database = FirebaseDatabase.getInstance().getReference("students")

    fun addStudent(student: Student) {
        val id = database.push().key
        if (id != null) {
            database.child(id).setValue(student)
        }
    }
}
