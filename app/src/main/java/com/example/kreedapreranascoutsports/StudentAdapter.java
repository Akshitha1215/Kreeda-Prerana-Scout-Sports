package com.example.kreedapreranascoutsports;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;


import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.List;



public class StudentAdapter
        extends ArrayAdapter<StudentModel> {

    Activity context;

    List<StudentModel> studentList;

    public StudentAdapter(Activity context,
                          List<StudentModel> studentList) {

        super(context,
                R.layout.student_item,
                studentList);

        this.context = context;

        this.studentList = studentList;
    }

    @NonNull
    @Override
    public View getView(int position,
                        @Nullable View convertView,
                        @NonNull ViewGroup parent) {

        LayoutInflater inflater =
                context.getLayoutInflater();

        View view =
                inflater.inflate(
                        R.layout.student_item,
                        null,
                        true
                );

        // FIND VIEWS

        TextView nameText =
                view.findViewById(R.id.nameText);

        TextView ageText =
                view.findViewById(R.id.ageText);

        TextView sportText =
                view.findViewById(R.id.sportText);

        TextView categoryText =
                view.findViewById(R.id.categoryText);

        Button btnDelete =
                view.findViewById(R.id.btnDelete);

        // GET CURRENT STUDENT

        StudentModel student =
                studentList.get(position);

        // SET DATA

        nameText.setText(
                "Name : "
                        + student.getName()
        );

        ageText.setText(
                "Age : "
                        + student.getAge()
        );

        sportText.setText(
                "Sport : "
                        + student.getSport()
        );

        categoryText.setText(
                "Category : "
                        + student.getCategory()
        );

        // DELETE BUTTON CLICK

        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                DatabaseReference reference =
                        FirebaseDatabase.getInstance()
                                .getReference("Students");

                reference.child(student.getId())
                        .removeValue();

                Toast.makeText(
                        context,
                        "Student Deleted",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        return view;
    }
}
