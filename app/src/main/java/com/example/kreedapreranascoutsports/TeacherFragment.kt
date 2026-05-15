package com.example.kreedapreranascoutsports

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment

class TeacherFragment : Fragment(R.layout.fragment_teacher) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val nameInput = view.findViewById<EditText>(R.id.nameInput)
        val scoreInput = view.findViewById<EditText>(R.id.scoreInput)
        val addBtn = view.findViewById<Button>(R.id.addBtn)

        addBtn.setOnClickListener {

            val name = nameInput.text.toString()
            val scoreText = scoreInput.text.toString()

            if (name.isEmpty() || scoreText.isEmpty()) {
                Toast.makeText(requireContext(), "Enter all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val pdfBtn = view.findViewById<Button>(R.id.pdfBtn)

            pdfBtn.setOnClickListener {
                val students = StudentRepository.getStudents()

                PdfGenerator.createStudentReport(requireContext(), students)

                Toast.makeText(requireContext(), "PDF Generated", Toast.LENGTH_SHORT).show()
            }

            val score = scoreText.toInt()

            val student = Student(name, score)

            FirebaseRepository.addStudent(student)

            Toast.makeText(requireContext(), "Student Added", Toast.LENGTH_SHORT).show()

            nameInput.text.clear()
            scoreInput.text.clear()
        }
    }
}