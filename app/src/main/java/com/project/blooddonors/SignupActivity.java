package com.project.blooddonors;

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
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class SignupActivity extends AppCompatActivity {

    EditText etFullName, etUsernameReg, etBloodGroup, etPhone, etAddress, etRegPassword;
    Button btnSignup;
    TextView tvGoToLogin;

    // 1. Declare the Firebase Reference
    DatabaseReference databaseDonors;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // 2. Initialize Firebase and point it to a folder called "donors"
        databaseDonors = FirebaseDatabase.getInstance().getReference("donors");

        etFullName = findViewById(R.id.etFullName);
        etUsernameReg = findViewById(R.id.etUsernameReg);
        etBloodGroup = findViewById(R.id.etBloodGroup);
        etPhone = findViewById(R.id.etPhone);
        etAddress = findViewById(R.id.etAddress);
        etRegPassword = findViewById(R.id.etRegPassword);
        btnSignup = findViewById(R.id.btnSignup);
        tvGoToLogin = findViewById(R.id.tvGoToLogin);

        btnSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etFullName.getText().toString().trim();
                String username = etUsernameReg.getText().toString().trim();
                String blood = etBloodGroup.getText().toString().trim();
                String phone = etPhone.getText().toString().trim();
                String address = etAddress.getText().toString().trim();
                String password = etRegPassword.getText().toString().trim();

                if(name.isEmpty() || username.isEmpty() || blood.isEmpty() || phone.isEmpty() || address.isEmpty() || password.isEmpty()) {
                    Toast.makeText(SignupActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {

                    // 3. Package the data using the Blueprint we just made
                    Donor newDonor = new Donor(name, username, blood, phone, address, password);

                    // 4. Save to Firebase! We use the 'username' as their unique ID key.
                    databaseDonors.child(username).setValue(newDonor)
                            .addOnCompleteListener(new OnCompleteListener<Void>() {
                                @Override
                                public void onComplete(@NonNull Task<Void> task) {
                                    if (task.isSuccessful()) {
                                        Toast.makeText(SignupActivity.this, "Registered to Cloud Successfully!", Toast.LENGTH_LONG).show();
                                        finish(); // Send them back to Login screen
                                    } else {
                                        Toast.makeText(SignupActivity.this, "Cloud Error: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                                    }
                                }
                            });
                }
            }
        });

        tvGoToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}