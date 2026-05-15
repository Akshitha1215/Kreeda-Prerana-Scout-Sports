package com.example.kreedapreranascoutsports;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class TeacherRegisterActivity extends AppCompatActivity {

    EditText emailEditText, passwordEditText;
    Button registerBtn;

    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_register);

        auth = FirebaseAuth.getInstance();

        emailEditText = findViewById(R.id.teacherEmail);
        passwordEditText = findViewById(R.id.teacherPassword);
        registerBtn = findViewById(R.id.teacherRegisterBtn);

        registerBtn.setOnClickListener(v -> {

            String email = emailEditText.getText()
                    .toString()
                    .trim();

            String password = passwordEditText.getText()
                    .toString()
                    .trim();

            if(email.isEmpty() || password.isEmpty()) {

                Toast.makeText(
                        TeacherRegisterActivity.this,
                        "Enter all fields",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                auth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener(task -> {

                            if(task.isSuccessful()) {

                                Toast.makeText(
                                        TeacherRegisterActivity.this,
                                        "Teacher Registered Successfully",
                                        Toast.LENGTH_SHORT
                                ).show();

                                finish();

                            } else {

                                Toast.makeText(
                                        TeacherRegisterActivity.this,
                                        task.getException().getMessage(),
                                        Toast.LENGTH_SHORT
                                ).show();
                            }

                        });
            }

        });
    }
}