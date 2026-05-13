package com.example.kreedapreranascoutsports;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class ViewStudentsActivity
        extends AppCompatActivity {

    ListView listView;

    EditText searchStudent;

    ArrayList<StudentModel> studentList;

    ArrayList<StudentModel> filteredList;

    DatabaseReference databaseReference;

    StudentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_view_students
        );

        // FIND VIEWS

        listView =
                findViewById(R.id.listView);

        searchStudent =
                findViewById(R.id.searchStudent);

        // ARRAY LISTS

        studentList = new ArrayList<>();

        filteredList = new ArrayList<>();

        // FIREBASE DATABASE

        databaseReference =
                FirebaseDatabase.getInstance()
                        .getReference("Students");

        // LOAD STUDENTS

        loadStudents();

        // SEARCH FUNCTION

        searchStudent.addTextChangedListener(
                new TextWatcher() {

                    @Override
                    public void beforeTextChanged(
                            CharSequence s,
                            int start,
                            int count,
                            int after) {

                    }

                    @Override
                    public void onTextChanged(
                            CharSequence s,
                            int start,
                            int before,
                            int count) {

                        filterStudents(
                                s.toString()
                        );
                    }

                    @Override
                    public void afterTextChanged(
                            Editable s) {

                    }
                }
        );
    }

    // LOAD STUDENTS FROM FIREBASE

    private void loadStudents() {

        databaseReference.addValueEventListener(
                new ValueEventListener() {

                    @Override
                    public void onDataChange(
                            @NonNull DataSnapshot snapshot) {

                        // CLEAR OLD DATA

                        studentList.clear();

                        // GET FIREBASE DATA

                        for (DataSnapshot dataSnapshot
                                : snapshot.getChildren()) {

                            StudentModel student =
                                    dataSnapshot.getValue(
                                            StudentModel.class
                                    );

                            // NULL CHECK

                            if (student != null) {

                                // SAVE FIREBASE ID
                                student.setId(
                                        dataSnapshot.getKey()
                                );

                                // ADD TO LIST
                                studentList.add(student);
                            }
                        }

                        // COPY TO FILTER LIST

                        filteredList.clear();

                        filteredList.addAll(studentList);

                        // SET ADAPTER

                        adapter =
                                new StudentAdapter(
                                        ViewStudentsActivity.this,
                                        filteredList
                                );

                        listView.setAdapter(adapter);
                    }

                    @Override
                    public void onCancelled(
                            @NonNull DatabaseError error) {

                        Toast.makeText(
                                ViewStudentsActivity.this,
                                "Failed to Load Students",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                }
        );
    }

    // FILTER METHOD

    private void filterStudents(String text) {

        filteredList.clear();

        for (StudentModel student
                : studentList) {

            if (student.getName()
                    .toLowerCase()
                    .contains(
                            text.toLowerCase()
                    )) {

                filteredList.add(student);
            }
        }

        // REFRESH LIST

        adapter.notifyDataSetChanged();
    }
}