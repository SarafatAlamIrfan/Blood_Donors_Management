package com.yourname.blooddonors; // KEEP YOUR PACKAGE NAME!

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    EditText etResetUsername, etResetPhone, etNewPassword;
    Button btnResetPassword;
    DatabaseHelper myDb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        myDb = new DatabaseHelper(this);

        etResetUsername = findViewById(R.id.etResetUsername);
        etResetPhone = findViewById(R.id.etResetPhone);
        etNewPassword = findViewById(R.id.etNewPassword);
        btnResetPassword = findViewById(R.id.btnResetPassword);

        btnResetPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etResetUsername.getText().toString().trim();
                String phone = etResetPhone.getText().toString().trim();
                String newPassword = etNewPassword.getText().toString().trim();

                if (username.isEmpty() || phone.isEmpty() || newPassword.isEmpty()) {
                    Toast.makeText(ForgotPasswordActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    // 1. Verify identity
                    boolean isVerified = myDb.checkUserVerification(username, phone);

                    if (isVerified) {
                        // 2. Identity confirmed, update password
                        boolean isUpdated = myDb.updatePassword(username, newPassword);
                        if (isUpdated) {
                            Toast.makeText(ForgotPasswordActivity.this, "Password Updated Successfully!", Toast.LENGTH_LONG).show();
                            finish(); // Go back to login
                        } else {
                            Toast.makeText(ForgotPasswordActivity.this, "Error updating password", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(ForgotPasswordActivity.this, "Verification Failed: Username and Phone do not match", Toast.LENGTH_LONG).show();
                    }
                }
            }
        });
    }
}