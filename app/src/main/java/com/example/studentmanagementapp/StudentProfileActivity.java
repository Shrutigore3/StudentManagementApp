package com.example.studentmanagementapp;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.provider.MediaStore;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class StudentProfileActivity extends AppCompatActivity {

    ImageView imgProfile;
    EditText edtName, edtStudentId, edtEmail, edtPhone, edtCourse, edtYear;
    Button btnYear1, btnYear2, btnYear3, btnSaveProfile, btnLogout;

    static final int CAMERA_REQUEST = 100;
    static final int CAMERA_PERMISSION_CODE = 101;

    int currentUploadType = 0;

    Bitmap profileImage, year1Image, year2Image, year3Image;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_profile);

        imgProfile = findViewById(R.id.imgProfile);

        edtName = findViewById(R.id.edtName);
        edtStudentId = findViewById(R.id.edtStudentId);
        edtEmail = findViewById(R.id.edtEmail);
        edtPhone = findViewById(R.id.edtPhone);
        edtCourse = findViewById(R.id.edtCourse);
        edtYear = findViewById(R.id.edtYear);

        btnYear1 = findViewById(R.id.btnYear1);
        btnYear2 = findViewById(R.id.btnYear2);
        btnYear3 = findViewById(R.id.btnYear3);
        btnSaveProfile = findViewById(R.id.btnSaveProfile);
        btnLogout = findViewById(R.id.btnLogout);

        imgProfile.setOnClickListener(v -> {
            currentUploadType = 0;
            checkCameraPermission();
        });

        btnYear1.setOnClickListener(v -> {
            currentUploadType = 1;
            checkCameraPermission();
        });

        btnYear2.setOnClickListener(v -> {
            currentUploadType = 2;
            checkCameraPermission();
        });

        btnYear3.setOnClickListener(v -> {
            currentUploadType = 3;
            checkCameraPermission();
        });

        btnSaveProfile.setOnClickListener(v -> saveProfile());

        btnLogout.setOnClickListener(v -> {
            Intent i = new Intent(StudentProfileActivity.this, LoginActivity.class);
            startActivity(i);
            finish();
        });
    }

    private void checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA},
                    CAMERA_PERMISSION_CODE);

        } else {
            openCamera();
        }
    }

    private void openCamera() {
        Intent camera = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        startActivityForResult(camera, CAMERA_REQUEST);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == CAMERA_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCamera();
            } else {
                Toast.makeText(this, "Camera Permission Denied", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == CAMERA_REQUEST && resultCode == RESULT_OK) {

            Bitmap photo = (Bitmap) data.getExtras().get("data");

            if (currentUploadType == 0) {
                profileImage = photo;
                imgProfile.setImageBitmap(photo);
                Toast.makeText(this, "Profile Photo Added", Toast.LENGTH_SHORT).show();
            }

            if (currentUploadType == 1) {
                year1Image = photo;
                Toast.makeText(this, "Year 1 Marksheet Uploaded", Toast.LENGTH_SHORT).show();
            }

            if (currentUploadType == 2) {
                year2Image = photo;
                Toast.makeText(this, "Year 2 Marksheet Uploaded", Toast.LENGTH_SHORT).show();
            }

            if (currentUploadType == 3) {
                year3Image = photo;
                Toast.makeText(this, "Year 3 Marksheet Uploaded", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void saveProfile() {

        String name = edtName.getText().toString();
        String id = edtStudentId.getText().toString();
        String email = edtEmail.getText().toString();
        String phone = edtPhone.getText().toString();
        String course = edtCourse.getText().toString();
        String year = edtYear.getText().toString();

        if (name.isEmpty() || id.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Fill required details", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Profile Saved Successfully", Toast.LENGTH_LONG).show();
    }
}