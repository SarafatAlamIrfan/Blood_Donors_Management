package com.yourname.blooddonors; // KEEP YOUR PACKAGE NAME!

import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView tvProfileBloodGroup;
    EditText etProfileName, etProfilePhone, etProfileAddress;
    Button btnUpdateProfile;
    DatabaseHelper myDb;
    String loggedInUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        myDb = new DatabaseHelper(this);

        tvProfileBloodGroup = findViewById(R.id.tvProfileBloodGroup);
        etProfileName = findViewById(R.id.etProfileName);
        etProfilePhone = findViewById(R.id.etProfilePhone);
        etProfileAddress = findViewById(R.id.etProfileAddress);
        btnUpdateProfile = findViewById(R.id.btnUpdateProfile);

        // 1. Find out WHO is logged in using SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("BloodAppPrefs", MODE_PRIVATE);
        loggedInUsername = sharedPreferences.getString("loggedInUser", "");

        if (loggedInUsername.isEmpty()) {
            Toast.makeText(this, "Error finding user session", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // 2. Load their data from the database
        loadUserData();

        // 3. Handle the Update Button
        btnUpdateProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String newName = etProfileName.getText().toString().trim();
                String newPhone = etProfilePhone.getText().toString().trim();
                String newAddress = etProfileAddress.getText().toString().trim();

                if (newName.isEmpty() || newPhone.isEmpty() || newAddress.isEmpty()) {
                    Toast.makeText(ProfileActivity.this, "Fields cannot be empty", Toast.LENGTH_SHORT).show();
                } else {
                    boolean isUpdated = myDb.updateProfile(loggedInUsername, newName, newPhone, newAddress);
                    if (isUpdated) {
                        Toast.makeText(ProfileActivity.this, "Profile Updated Successfully!", Toast.LENGTH_LONG).show();
                        finish(); // Go back to Dashboard
                    } else {
                        Toast.makeText(ProfileActivity.this, "Update Failed", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }

    private void loadUserData() {
        Cursor cursor = myDb.getDonorProfile(loggedInUsername);

        // If we found the user
        if (cursor.moveToFirst()) {
            // Database Columns: 0=ID, 1=NAME, 2=BLOOD_GROUP, 3=PHONE, 4=ADDRESS
            String name = cursor.getString(1);
            String bloodGroup = cursor.getString(2);
            String phone = cursor.getString(3);
            String address = cursor.getString(4);

            // Populate the text boxes on the screen
            etProfileName.setText(name);
            tvProfileBloodGroup.setText(bloodGroup);
            etProfilePhone.setText(phone);
            etProfileAddress.setText(address);
        } else {
            Toast.makeText(this, "Could not load profile data", Toast.LENGTH_SHORT).show();
        }
        cursor.close();
    }
}