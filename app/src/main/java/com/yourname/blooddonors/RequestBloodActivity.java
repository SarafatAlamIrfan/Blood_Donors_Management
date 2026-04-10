package com.yourname.blooddonors; // KEEP YOUR PACKAGE NAME!

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RequestBloodActivity extends AppCompatActivity {

    EditText etPatientName, etNeededBloodGroup, etHospitalName, etHospitalCity, etContactPhone;
    Button btnSubmitRequest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_blood);

        // Map variables to XML
        etPatientName = findViewById(R.id.etPatientName);
        etNeededBloodGroup = findViewById(R.id.etNeededBloodGroup);
        etHospitalName = findViewById(R.id.etHospitalName);
        etHospitalCity = findViewById(R.id.etHospitalCity);
        etContactPhone = findViewById(R.id.etContactPhone);
        btnSubmitRequest = findViewById(R.id.btnSubmitRequest);

        btnSubmitRequest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get the text from the fields
                String name = etPatientName.getText().toString().trim();
                String bloodGroup = etNeededBloodGroup.getText().toString().trim();
                String hospital = etHospitalName.getText().toString().trim();
                String city = etHospitalCity.getText().toString().trim();
                String phone = etContactPhone.getText().toString().trim();

                // Validate that nothing is empty
                if(name.isEmpty() || bloodGroup.isEmpty() || hospital.isEmpty() || city.isEmpty() || phone.isEmpty()) {
                    Toast.makeText(RequestBloodActivity.this, "Please fill out all details so donors can find you!", Toast.LENGTH_LONG).show();
                } else {
                    // TODO: Later, we will push this data to Firebase here!

                    Toast.makeText(RequestBloodActivity.this, "Emergency Request Posted Successfully!", Toast.LENGTH_LONG).show();
                    finish(); // Close this screen and return to the Dashboard
                }
            }
        });
    }
}