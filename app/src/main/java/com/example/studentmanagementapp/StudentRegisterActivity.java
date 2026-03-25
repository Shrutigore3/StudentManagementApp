package com.example.studentmanagementapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class StudentRegisterActivity extends AppCompatActivity {

    EditText edtName, edtEmail, edtEnroll, edtCourse, edtPassword;
    Button btnRegisterStudent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_register);

        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtEnroll = findViewById(R.id.edtEnroll);
        edtCourse = findViewById(R.id.edtCourse);
        edtPassword = findViewById(R.id.edtPassword);
        btnRegisterStudent = findViewById(R.id.btnRegisterStudent);

        btnRegisterStudent.setOnClickListener(v -> registerStudent());
    }

    private void registerStudent() {

        String name = edtName.getText().toString();
        String email = edtEmail.getText().toString();
        String enroll = edtEnroll.getText().toString();
        String course = edtCourse.getText().toString();
        String password = edtPassword.getText().toString();

        if (TextUtils.isEmpty(name) ||
                TextUtils.isEmpty(email) ||
                TextUtils.isEmpty(enroll) ||
                TextUtils.isEmpty(course) ||
                TextUtils.isEmpty(password)) {

            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Student Registered Successfully", Toast.LENGTH_SHORT).show();
    }
}