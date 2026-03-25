package com.example.studentmanagementapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterChoiceActivity extends AppCompatActivity {

    Button btnStudent, btnStaff;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_choice);

        btnStudent = findViewById(R.id.btnStudent);
        btnStaff = findViewById(R.id.btnStaff);

        btnStudent.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterChoiceActivity.this, StudentRegisterActivity.class);
            startActivity(intent);
        });

        btnStaff.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterChoiceActivity.this, StaffRegisterActivity.class);
            startActivity(intent);
        });
    }
}