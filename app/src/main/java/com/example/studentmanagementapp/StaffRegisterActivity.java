package com.example.studentmanagementapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class StaffRegisterActivity extends AppCompatActivity {

    EditText edtName, edtEmail, edtStaffCode, edtDepartment, edtPassword;
    Button btnRegisterStaff;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_staff_register);

        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtStaffCode = findViewById(R.id.edtStaffCode);
        edtDepartment = findViewById(R.id.edtDepartment);
        edtPassword = findViewById(R.id.edtPassword);
        btnRegisterStaff = findViewById(R.id.btnRegisterStaff);

        btnRegisterStaff.setOnClickListener(v -> registerStaff());
    }

    private void registerStaff() {

        String name = edtName.getText().toString();
        String email = edtEmail.getText().toString();
        String staffCode = edtStaffCode.getText().toString();
        String department = edtDepartment.getText().toString();
        String password = edtPassword.getText().toString();

        if (TextUtils.isEmpty(name) ||
                TextUtils.isEmpty(email) ||
                TextUtils.isEmpty(staffCode) ||
                TextUtils.isEmpty(department) ||
                TextUtils.isEmpty(password)) {

            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Staff Registered Successfully", Toast.LENGTH_SHORT).show();
    }
}