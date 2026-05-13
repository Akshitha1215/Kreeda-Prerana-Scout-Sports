package com.example.kreedapreranascoutsports;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class StudentRegisterActivity extends AppCompatActivity {

    EditText emailEditText, passwordEditText;
    Button registerBtn;

    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_register);

        auth = FirebaseAuth.getInstance();

        emailEditText = findViewById(R.id.etEmail);
        passwordEditText = findViewById(R.id.etPassword);
        registerBtn = findViewById(R.id.btnRegister);

        registerBtn.setOnClickListener(v -> {

            String email = emailEditText.getText().toString().trim();
            String password = passwordEditText.getText().toString().trim();

            if(email.isEmpty() || password.isEmpty()) {

                Toast.makeText(
                        StudentRegisterActivity.this,
                        "Enter all fields",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                auth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener(task -> {

                            if(task.isSuccessful()) {

                                Toast.makeText(
                                        StudentRegisterActivity.this,
                                        "Registration Successful",
                                        Toast.LENGTH_SHORT
                                ).show();

                                finish();

                            } else {

                                Toast.makeText(
                                        StudentRegisterActivity.this,
                                        task.getException().getMessage(),
                                        Toast.LENGTH_SHORT
                                ).show();
                            }

                        });
            }

        });
    }
}