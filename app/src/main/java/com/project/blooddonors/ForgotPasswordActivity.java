package com.project.blooddonors; // We are officially using the new name!

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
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

public class ForgotPasswordActivity extends AppCompatActivity {

    // IMPORTANT: Make sure these ID names match your activity_forgot_password.xml!
    EditText etUsername, etPhone, etNewPassword;
    Button btnResetPassword;

    // 1. Declare Firebase Reference
    DatabaseReference databaseDonors;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        // 2. Initialize Firebase
        databaseDonors = FirebaseDatabase.getInstance().getReference("donors");

        // Map the UI elements (Double check your XML IDs if these turn red!)
        etUsername = findViewById(R.id.etUsername);
        etPhone = findViewById(R.id.etPhone);
        etNewPassword = findViewById(R.id.etNewPassword); // Or whatever your new password field is called
        btnResetPassword = findViewById(R.id.btnResetPassword); // Or whatever your update button is called

        btnResetPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUsername.getText().toString().trim();
                String phone = etPhone.getText().toString().trim();
                String newPassword = etNewPassword.getText().toString().trim();

                if (username.isEmpty() || phone.isEmpty() || newPassword.isEmpty()) {
                    Toast.makeText(ForgotPasswordActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                // 3. Ask Firebase to find this username
                databaseDonors.child(username).addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if (snapshot.exists()) {
                            // Extract the phone number saved in the cloud
                            String cloudPhone = snapshot.child("phone").getValue(String.class);

                            // Identity Verification: Does the typed phone match the cloud phone?
                            if (cloudPhone != null && cloudPhone.equals(phone)) {

                                // Phone matches! Update the password in Firebase
                                snapshot.getRef().child("password").setValue(newPassword)
                                        .addOnCompleteListener(new OnCompleteListener<Void>() {
                                            @Override
                                            public void onComplete(@NonNull Task<Void> task) {
                                                if (task.isSuccessful()) {
                                                    Toast.makeText(ForgotPasswordActivity.this, "Password Reset Successfully!", Toast.LENGTH_LONG).show();
                                                    finish(); // Send them back to Login screen
                                                } else {
                                                    Toast.makeText(ForgotPasswordActivity.this, "Update Failed: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                                                }
                                            }
                                        });

                            } else {
                                Toast.makeText(ForgotPasswordActivity.this, "Phone number does not match our records", Toast.LENGTH_LONG).show();
                            }
                        } else {
                            Toast.makeText(ForgotPasswordActivity.this, "Username not found", Toast.LENGTH_LONG).show();
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(ForgotPasswordActivity.this, "Database Error", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }
}