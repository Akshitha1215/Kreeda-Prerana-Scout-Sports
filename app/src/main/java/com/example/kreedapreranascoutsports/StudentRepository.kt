package com.example.kreedapreranascoutsports

object StudentRepository {

    fun getStudents(): List<Student> {
        return listOf(
            Student("Akshitha", 95),
            Student("Rahul", 80),
            Student("Priya", 88),
            Student("John", 70),
            Student("Vikram", 92),
            Student("Ananya", 85)
        )
    }
}