package com.example.kreedapreranascoutsports;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.TextView;
import com.google.firebase.auth.FirebaseAuth;

import androidx.appcompat.app.AppCompatActivity;

public class StudentLoginActivity extends AppCompatActivity {

    EditText emailEditText;
    EditText passwordEditText;

    Button loginBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.student_login);

        emailEditText =
                findViewById(R.id.studentEmail);

        passwordEditText =
                findViewById(R.id.studentPassword);

        loginBtn =
                findViewById(R.id.studentLoginBtn);

        TextView registerText =
                findViewById(R.id.txtRegister);

        registerText.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            StudentLoginActivity.this,
                            StudentRegisterActivity.class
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

            Log.d("LOGIN", email + password);

            FirebaseAuth auth = FirebaseAuth.getInstance();

            auth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {

                        if (task.isSuccessful()) {

                            Toast.makeText(
                                    StudentLoginActivity.this,
                                    "Login Successful",
                                    Toast.LENGTH_SHORT
                            ).show();

                            Intent intent =
                                    new Intent(
                                            StudentLoginActivity.this,
                                            StudentDashboardActivity.class
                                    );

                            startActivity(intent);

                        } else {

                            Toast.makeText(
                                    StudentLoginActivity.this,
                                    "Invalid Login",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }

                    });
        });
    }
}