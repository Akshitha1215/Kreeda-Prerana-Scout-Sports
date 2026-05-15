package com.example.kreedapreranascoutsports

import android.net.Uri
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class AddStudentActivity : AppCompatActivity() {

    private lateinit var studentName: EditText
    private lateinit var studentAge: EditText
    private lateinit var studentSport: EditText

    private lateinit var categorySpinner: Spinner

    private lateinit var saveBtn: Button
    private lateinit var uploadBtn: Button

    private lateinit var studentImage: ImageView

    private var imageUri: Uri? = null

    private lateinit var databaseReference: DatabaseReference

    private val imagePicker =
            registerForActivityResult(ActivityResultContracts.GetContent()) { result ->

        if (result != null) {

            imageUri = result

            studentImage.setImageURI(result)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.add_student)

        studentName = findViewById(R.id.studentName)

        studentAge = findViewById(R.id.studentAge)

        studentSport = findViewById(R.id.studentSport)

        categorySpinner = findViewById(R.id.categorySpinner)

        saveBtn = findViewById(R.id.saveBtn)

        uploadBtn = findViewById(R.id.uploadBtn)

        studentImage = findViewById(R.id.studentImage)

        // SPORTS CATEGORIES

        val categories = arrayOf(

                "Select Category",

                "Sprints",

                "Middle Distance",

                "Long Distance",

                "Jumps",

                "Throws",

                "Football",

                "Cricket",

                "Kabaddi",

                "Basketball",

                "Volleyball"
        )

        val adapter = ArrayAdapter(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                categories
        )

        categorySpinner.adapter = adapter

        // FIREBASE

        databaseReference =
                FirebaseDatabase.getInstance()
                        .getReference("Students")

        // IMAGE PICKER

        uploadBtn.setOnClickListener {

            imagePicker.launch("image/*")
        }

        // SAVE BUTTON

        saveBtn.setOnClickListener {

            val name =
                    studentName.text
                            .toString()

            val age =
                    studentAge.text
                            .toString()

            val sport =
                    studentSport.text
                            .toString()

            val category =
                    categorySpinner.selectedItem
                            .toString()

            if (name.isEmpty()
                    || age.isEmpty()
                    || sport.isEmpty()
                    || category == "Select Category"
            ) {

                Toast.makeText(
                        this,
                        "Fill all fields",
                        Toast.LENGTH_SHORT
                ).show()

            } else {

                val id =
                        databaseReference
                                .push()
                                .key

                val student = StudentModel(
                        name,
                        age,
                        sport,
                        category
                )

                if (id != null) {

                    databaseReference
                            .child(id)
                            .setValue(student)
                }

                Toast.makeText(
                        this,
                        "Student Added",
                        Toast.LENGTH_SHORT
                ).show()

                studentName.setText("")

                studentAge.setText("")

                studentSport.setText("")

                categorySpinner.setSelection(0)

                studentImage.setImageResource(
                        android.R.drawable.ic_menu_gallery
                )
            }
        }
    }
}