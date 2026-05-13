package com.example.kreedapreranascoutsports;

import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class AddStudentActivity
        extends AppCompatActivity {

    EditText studentName;
    EditText studentAge;
    EditText studentSport;

    Spinner categorySpinner;

    Button saveBtn, uploadBtn;

    ImageView studentImage;

    Uri imageUri;

    DatabaseReference databaseReference;

    ActivityResultLauncher<String> imagePicker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.add_student);

        studentName =
                findViewById(R.id.studentName);

        studentAge =
                findViewById(R.id.studentAge);

        studentSport =
                findViewById(R.id.studentSport);

        categorySpinner =
                findViewById(R.id.categorySpinner);

        saveBtn =
                findViewById(R.id.saveBtn);

        uploadBtn =
                findViewById(R.id.uploadBtn);

        studentImage =
                findViewById(R.id.studentImage);

        // SPORTS CATEGORIES

        String[] categories = {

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

        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout
                                .simple_spinner_dropdown_item,
                        categories
                );

        categorySpinner.setAdapter(adapter);

        // FIREBASE

        databaseReference =
                FirebaseDatabase.getInstance()
                        .getReference("Students");

        // IMAGE PICKER

        imagePicker =
                registerForActivityResult(
                        new ActivityResultContracts.GetContent(),
                        result -> {

                            if(result != null) {

                                imageUri = result;

                                studentImage
                                        .setImageURI(result);
                            }
                        }
                );

        uploadBtn.setOnClickListener(v -> {

            imagePicker.launch("image/*");
        });

        // SAVE BUTTON

        saveBtn.setOnClickListener(v -> {

            String name =
                    studentName.getText()
                            .toString();

            String age =
                    studentAge.getText()
                            .toString();

            String sport =
                    studentSport.getText()
                            .toString();

            String category =
                    categorySpinner
                            .getSelectedItem()
                            .toString();

            if(name.isEmpty()
                    || age.isEmpty()
                    || sport.isEmpty()
                    || category.equals("Select Category")) {

                Toast.makeText(
                        this,
                        "Fill all fields",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                String id =
                        databaseReference
                                .push()
                                .getKey();

                StudentModel student =
                        new StudentModel(
                                name,
                                age,
                                sport,
                                category
                        );

                databaseReference
                        .child(id)
                        .setValue(student);

                Toast.makeText(
                        this,
                        "Student Added",
                        Toast.LENGTH_SHORT
                ).show();

                studentName.setText("");
                studentAge.setText("");
                studentSport.setText("");

                categorySpinner.setSelection(0);

                studentImage.setImageResource(
                        android.R.drawable
                                .ic_menu_gallery
                );
            }
        });
    }
}