package com.example.kreedapreranascoutsports

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class ViewStudentsActivity : AppCompatActivity() {

    private lateinit var listView: ListView

    private lateinit var searchStudent: EditText

    private lateinit var studentList: ArrayList<StudentModel>

    private lateinit var filteredList: ArrayList<StudentModel>

    private lateinit var databaseReference: DatabaseReference

    private lateinit var adapter: StudentViewAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
                R.layout.activity_view_students
        )

        // FIND VIEWS

        listView =
                findViewById(R.id.listView)

        searchStudent =
                findViewById(R.id.searchStudent)

        // ARRAY LISTS

        studentList = ArrayList()

        filteredList = ArrayList()

        // FIREBASE DATABASE

        databaseReference =
                FirebaseDatabase.getInstance()
                        .getReference("Students")

        // LOAD STUDENTS

        loadStudents()

        // SEARCH FUNCTION

        searchStudent.addTextChangedListener(
                object : TextWatcher {

            override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
            }

            override fun onTextChanged(
                    s: CharSequence?,
                    start: Int,
                    before: Int,
                    count: Int
                ) {

                filterStudents(
                        s.toString()
                )
            }

            override fun afterTextChanged(
                    s: Editable?
                ) {
            }
        }
        )
    }

    // LOAD STUDENTS FROM FIREBASE

    private fun loadStudents() {

        databaseReference.addValueEventListener(
                object : ValueEventListener {

            override fun onDataChange(
                    snapshot: DataSnapshot
                ) {

                // CLEAR OLD DATA

                studentList.clear()

                // GET FIREBASE DATA

                for (dataSnapshot in snapshot.children) {

                    val student =
                            dataSnapshot.getValue(
                                    StudentModel::class.java
                            )

                    // NULL CHECK

                    if (student != null) {

                        // SAVE FIREBASE ID

                        student.id =
                                dataSnapshot.key

                        // ADD TO LIST

                        studentList.add(student)
                    }
                }

                // COPY TO FILTER LIST

                filteredList.clear()

                filteredList.addAll(studentList)

                // SET ADAPTER

                adapter =
                        StudentViewAdapter(
                                this@ViewStudentsActivity,
                filteredList
                        )

                listView.adapter = adapter
            }

            override fun onCancelled(
                    error: DatabaseError
                ) {

                Toast.makeText(
                        this@ViewStudentsActivity,
                "Failed to Load Students",
                        Toast.LENGTH_SHORT
                    ).show()
            }
        }
        )
    }

    // FILTER METHOD

    private fun filterStudents(text: String) {

        filteredList.clear()

        for (student in studentList) {

            if (
                    student.name
                            .lowercase()
                            .contains(
                                    text.lowercase()
                            )
            ) {

                filteredList.add(student)
            }
        }

        // REFRESH LIST

        adapter.notifyDataSetChanged()
    }
}