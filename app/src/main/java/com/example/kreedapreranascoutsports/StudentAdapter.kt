package com.example.kreedapreranascoutsports

import android.app.Activity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class StudentAdapter(
        private val context: Activity,
        private val studentList: List<StudentModel>
) : ArrayAdapter<StudentModel>(
context,
R.layout.student_item,
studentList
) {

override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
): View {

    val inflater: LayoutInflater =
            context.layoutInflater

    val view: View =
            inflater.inflate(
                    R.layout.student_item,
                    null,
                    true
            )

    // FIND VIEWS

    val nameText: TextView =
            view.findViewById(R.id.nameText)

    val ageText: TextView =
            view.findViewById(R.id.ageText)

    val sportText: TextView =
            view.findViewById(R.id.sportText)

    val categoryText: TextView =
            view.findViewById(R.id.categoryText)

    val btnDelete: Button =
            view.findViewById(R.id.btnDelete)

    // GET CURRENT STUDENT

    val student =
            studentList[position]

    // SET DATA

    nameText.text =
            "Name : ${student.name}"

    ageText.text =
            "Age : ${student.age}"

    sportText.text =
            "Sport : ${student.sport}"

    categoryText.text =
            "Category : ${student.category}"

    // DELETE BUTTON CLICK

    btnDelete.setOnClickListener {

        val reference: DatabaseReference =
                FirebaseDatabase.getInstance()
                        .getReference("Students")

        student.id?.let {

            reference.child(it)
                    .removeValue()

            Toast.makeText(
                    context,
                    "Student Deleted",
                    Toast.LENGTH_SHORT
            ).show()
        }
    }

    return view
}
}