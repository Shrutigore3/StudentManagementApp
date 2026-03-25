package com.example.studentmanagementapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText edtUserId, edtPassword;
    Button btnLogin, btnRegister;
    DBHelper dbHelper; // SQLite helper

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtUserId = findViewById(R.id.edtUserId);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);

        dbHelper = new DBHelper(this);

        // Login button click
        btnLogin.setOnClickListener(v -> {
            String userId = edtUserId.getText().toString().trim();
            String password = edtPassword.getText().toString().trim();

            if (userId.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter credentials", Toast.LENGTH_SHORT).show();
                return;
            }

            // Check if user exists in Student or Staff table
            if (dbHelper.checkStudent(userId, password)) {
                Toast.makeText(this, "Student Login Successful", Toast.LENGTH_SHORT).show();

                // Redirect to MainActivity and pass user info
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                intent.putExtra("userId", userId);
                intent.putExtra("userType", "Student");
                startActivity(intent);
                finish();

            } else if (dbHelper.checkStaff(userId, password)) {
                Toast.makeText(this, "Staff Login Successful", Toast.LENGTH_SHORT).show();

                // Redirect to MainActivity and pass user info
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                intent.putExtra("userId", userId);
                intent.putExtra("userType", "Staff");
                startActivity(intent);
                finish();

            } else {
                Toast.makeText(this, "Invalid Credentials", Toast.LENGTH_SHORT).show();
            }
        });

        // Register button click
        btnRegister.setOnClickListener(v -> {
            Intent i = new Intent(LoginActivity.this, RegistrationActivity.class);
            startActivity(i);
        });
    }
}