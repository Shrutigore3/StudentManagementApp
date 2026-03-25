package com.example.studentmanagementapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegistrationActivity extends AppCompatActivity {

    RadioGroup rgUserType;
    RadioButton rbStudent, rbStaff;
    EditText edtEmail, edtUserId, edtEnrollNo, edtStaffCode, edtPassword;
    Button btnRegister;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        rgUserType = findViewById(R.id.rgUserType);
        rbStudent = findViewById(R.id.rbStudent);
        rbStaff = findViewById(R.id.rbStaff);

        edtEmail = findViewById(R.id.edtEmail);
        edtUserId = findViewById(R.id.edtUserId);
        edtEnrollNo = findViewById(R.id.edtEnrollNo);
        edtStaffCode = findViewById(R.id.edtStaffCode);
        edtPassword = findViewById(R.id.edtPassword);

        btnRegister = findViewById(R.id.btnRegister);
        dbHelper = new DBHelper(this);

        // Hide fields initially
        edtEmail.setVisibility(View.GONE);
        edtUserId.setVisibility(View.GONE);
        edtEnrollNo.setVisibility(View.GONE);
        edtStaffCode.setVisibility(View.GONE);

        rgUserType.setOnCheckedChangeListener((group, checkedId) -> {

            if (checkedId == R.id.rbStudent) {
                edtEmail.setVisibility(View.VISIBLE);
                edtUserId.setVisibility(View.VISIBLE);
                edtEnrollNo.setVisibility(View.VISIBLE);
                edtStaffCode.setVisibility(View.GONE);
            }

            if (checkedId == R.id.rbStaff) {
                edtEmail.setVisibility(View.GONE);
                edtUserId.setVisibility(View.GONE);
                edtEnrollNo.setVisibility(View.GONE);
                edtStaffCode.setVisibility(View.VISIBLE);
            }
        });

        btnRegister.setOnClickListener(v -> {

            String password = edtPassword.getText().toString().trim();

            if (rbStudent.isChecked()) {

                String email = edtEmail.getText().toString().trim();
                String userId = edtUserId.getText().toString().trim();
                String enrollNo = edtEnrollNo.getText().toString().trim();

                if (email.isEmpty() || userId.isEmpty() || enrollNo.isEmpty() || password.isEmpty()) {
                    Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean inserted = dbHelper.addStudent(email, password, "Student", userId, enrollNo);

                if (inserted) {
                    Toast.makeText(this, "Student Registered Successfully", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(RegistrationActivity.this, StudentProfileActivity.class);
                    intent.putExtra("userId", userId);
                    startActivity(intent);

                    finish();
                } else {
                    Toast.makeText(this, "Registration Failed", Toast.LENGTH_SHORT).show();
                }

            } else if (rbStaff.isChecked()) {

                String staffCode = edtStaffCode.getText().toString().trim();

                if (staffCode.isEmpty() || password.isEmpty()) {
                    Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean inserted = dbHelper.addStaff(staffCode, password);

                if (inserted) {
                    Toast.makeText(this, "Staff Registered", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "Registration Failed", Toast.LENGTH_SHORT).show();
                }

            } else {
                Toast.makeText(this, "Select user type", Toast.LENGTH_SHORT).show();
            }
        });
    }
}