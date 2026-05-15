package com.example.kreedapreranascoutsports;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class TeacherLoginActivity extends AppCompatActivity {

    EditText emailEditText, passwordEditText;
    Button loginBtn;

    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.teacher_login);

        auth = FirebaseAuth.getInstance();

        emailEditText =
                findViewById(R.id.teacherEmail);

        passwordEditText =
                findViewById(R.id.teacherPassword);

        loginBtn =
                findViewById(R.id.teacherLoginBtn);

        TextView registerText =
                findViewById(R.id.teacherRegisterText);

        registerText.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            TeacherLoginActivity.this,
                            TeacherRegisterActivity.class
                    );

            startActivity(intent);

        });

        loginBtn.setOnClickListener(v -> {

            String email =
                    emailEditText.getText()
                            .toString()
                            .trim();

            String password =
                    passwordEditText.getText()
                            .toString()
                            .trim();

            if(email.isEmpty() || password.isEmpty()) {

                Toast.makeText(
                        TeacherLoginActivity.this,
                        "Enter all fields",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                auth.signInWithEmailAndPassword(email, password)
                        .addOnCompleteListener(task -> {

                            if(task.isSuccessful()) {

                                Toast.makeText(
                                        TeacherLoginActivity.this,
                                        "Teacher Login Successful",
                                        Toast.LENGTH_SHORT
                                ).show();

                                Intent intent =
                                        new Intent(
                                                TeacherLoginActivity.this,
                                                TeacherDashboardActivity.class
                                        );

                                startActivity(intent);

                            } else {

                                Toast.makeText(
                                        TeacherLoginActivity.this,
                                        "Invalid Teacher Login",
                                        Toast.LENGTH_SHORT
                                ).show();

                            }

                        });

            }

        });

    }
}