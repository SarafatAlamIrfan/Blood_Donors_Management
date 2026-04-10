package com.yourname.blooddonors; // Keep your package name!

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SignupActivity extends AppCompatActivity {

    // 1. Added etUsernameReg here
    EditText etFullName, etUsernameReg, etBloodGroup, etPhone, etAddress, etRegPassword;
    Button btnSignup;
    TextView tvGoToLogin;

    DatabaseHelper myDb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        myDb = new DatabaseHelper(this);

        etFullName = findViewById(R.id.etFullName);
        // 2. Mapped the new field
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
                // 3. Extracted the username string
                String username = etUsernameReg.getText().toString().trim();
                String blood = etBloodGroup.getText().toString().trim();
                String phone = etPhone.getText().toString().trim();
                String address = etAddress.getText().toString().trim();
                String password = etRegPassword.getText().toString().trim();

                // 4. Added username check
                if(name.isEmpty() || username.isEmpty() || blood.isEmpty() || phone.isEmpty() || address.isEmpty() || password.isEmpty()) {
                    Toast.makeText(SignupActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {

                    // 5. Passed the username to the database!
                    boolean isInserted = myDb.insertDonor(name, blood, phone, address, password, username);

                    if (isInserted) {
                        Toast.makeText(SignupActivity.this, "Registered Successfully!", Toast.LENGTH_LONG).show();
                        finish();
                    } else {
                        Toast.makeText(SignupActivity.this, "Registration Failed", Toast.LENGTH_LONG).show();
                    }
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