package com.project.blooddonors; // Keep your correct package name!

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

// === FIREBASE IMPORTS ===
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.HashMap;

public class ProfileActivity extends AppCompatActivity {

    TextView tvProfileBloodGroup;
    EditText etProfileName, etProfilePhone, etProfileAddress;
    Button btnUpdateProfile;

    // 1. Replace DatabaseHelper with Firebase Reference
    DatabaseReference databaseDonors;
    String loggedInUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // 2. Initialize Firebase and point to the "donors" folder
        databaseDonors = FirebaseDatabase.getInstance().getReference("donors");

        tvProfileBloodGroup = findViewById(R.id.tvProfileBloodGroup);
        etProfileName = findViewById(R.id.etProfileName);
        etProfilePhone = findViewById(R.id.etProfilePhone);
        etProfileAddress = findViewById(R.id.etProfileAddress);
        btnUpdateProfile = findViewById(R.id.btnUpdateProfile);

        // 3. Find out WHO is logged in using SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("BloodAppPrefs", MODE_PRIVATE);
        loggedInUsername = sharedPreferences.getString("loggedInUser", "");

        if (loggedInUsername.isEmpty()) {
            Toast.makeText(this, "Error finding user session", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // 4. Fetch their data from the cloud
        loadUserDataFromCloud();

        // 5. Handle the Update Button
        btnUpdateProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String newName = etProfileName.getText().toString().trim();
                String newPhone = etProfilePhone.getText().toString().trim();
                String newAddress = etProfileAddress.getText().toString().trim();

                if (newName.isEmpty() || newPhone.isEmpty() || newAddress.isEmpty()) {
                    Toast.makeText(ProfileActivity.this, "Fields cannot be empty", Toast.LENGTH_SHORT).show();
                } else {
                    // Update the data in the cloud
                    updateProfileInCloud(newName, newPhone, newAddress);
                }
            }
        });
    }

    private void loadUserDataFromCloud() {
        // Go straight to this specific user's file in the cloud
        databaseDonors.child(loggedInUsername).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    // Extract the data from the cloud
                    String name = snapshot.child("name").getValue(String.class);
                    String bloodGroup = snapshot.child("bloodGroup").getValue(String.class);
                    String phone = snapshot.child("phone").getValue(String.class);
                    String address = snapshot.child("address").getValue(String.class);

                    // Put the data into the text boxes on the screen
                    if (name != null) etProfileName.setText(name);
                    if (bloodGroup != null) tvProfileBloodGroup.setText(bloodGroup);
                    if (phone != null) etProfilePhone.setText(phone);
                    if (address != null) etProfileAddress.setText(address);
                } else {
                    Toast.makeText(ProfileActivity.this, "Profile not found in cloud", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ProfileActivity.this, "Database Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateProfileInCloud(String newName, String newPhone, String newAddress) {
        // Package the specific pieces of data we want to change
        HashMap<String, Object> updates = new HashMap<>();
        updates.put("name", newName);
        updates.put("phone", newPhone);
        updates.put("address", newAddress);

        // Tell Firebase to update only these fields (so we don't accidentally erase their password!)
        databaseDonors.child(loggedInUsername).updateChildren(updates)
                .addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        if (task.isSuccessful()) {
                            Toast.makeText(ProfileActivity.this, "Profile Updated in Cloud!", Toast.LENGTH_LONG).show();
                            finish(); // Go back to Dashboard
                        } else {
                            Toast.makeText(ProfileActivity.this, "Update Failed: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }
}