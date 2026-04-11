package com.project.blooddonors;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

// === FIREBASE & VOLLEY IMPORTS ===
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import org.json.JSONObject;
import java.util.HashMap;
import java.util.Map;

public class RequestBloodActivity extends AppCompatActivity {

    // UI Elements
    EditText etPatientName, etNeededBloodGroup, etHospitalName, etHospitalCity, etContactPhone;
    Button btnSubmitRequest;

    DatabaseReference databaseRequests;
    String currentUsername;

    // TODO: Replace this with your actual Server Key from Firebase Console
    // Project Settings -> Cloud Messaging -> Cloud Messaging API (Legacy) -> Server Key
    private final String FCM_SERVER_KEY = "AIzaSyCywfVyXCJhY8quUQt1e-T0XbJ1Rfr5UkY";
    private final String FCM_API_URL = "https://fcm.googleapis.com/fcm/send";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_blood);

        SharedPreferences sharedPreferences = getSharedPreferences("BloodAppPrefs", MODE_PRIVATE);
        currentUsername = sharedPreferences.getString("loggedInUser", "UnknownUser");

        databaseRequests = FirebaseDatabase.getInstance().getReference("blood_requests");

        // UI Mapping
        etPatientName = findViewById(R.id.etPatientName);
        etNeededBloodGroup = findViewById(R.id.etNeededBloodGroup);
        etHospitalName = findViewById(R.id.etHospitalName);
        etHospitalCity = findViewById(R.id.etHospitalCity);
        etContactPhone = findViewById(R.id.etContactPhone);
        btnSubmitRequest = findViewById(R.id.btnSubmitRequest);

        btnSubmitRequest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveRequestToCloud();
            }
        });
    }

    private void saveRequestToCloud() {
        String patient = etPatientName.getText().toString().trim();
        String blood = etNeededBloodGroup.getText().toString().trim();
        String hospital = etHospitalName.getText().toString().trim();
        String city = etHospitalCity.getText().toString().trim();
        String contact = etContactPhone.getText().toString().trim();

        if (patient.isEmpty() || blood.isEmpty() || hospital.isEmpty() || city.isEmpty() || contact.isEmpty()) {
            Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String fullLocation = hospital + ", " + city;
        String uniqueRequestId = databaseRequests.push().getKey();

        // Create the request object (using your BloodRequest blueprint)
        BloodRequest newRequest = new BloodRequest(uniqueRequestId, currentUsername, patient, blood, fullLocation, contact, "");

        if (uniqueRequestId != null) {
            databaseRequests.child(uniqueRequestId).setValue(newRequest)
                    .addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            if (task.isSuccessful()) {
                                // SUCCESS: Now trigger the automatic notification!
                                sendAutomaticNotification(blood, fullLocation);

                                Toast.makeText(RequestBloodActivity.this, "Emergency Request Posted!", Toast.LENGTH_LONG).show();
                                finish();
                            } else {
                                Toast.makeText(RequestBloodActivity.this, "Failed: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                            }
                        }
                    });
        }
    }

    // ==========================================================
    // THE AUTOMATIC NOTIFICATION SENDER (FREE PLAN COMPATIBLE)
    // ==========================================================
    private void sendAutomaticNotification(String bloodGroup, String location) {
        RequestQueue queue = Volley.newRequestQueue(this);

        try {
            JSONObject jsonBody = new JSONObject();
            jsonBody.put("to", "/topics/all_donors"); // Send to everyone who opened the Dashboard

            JSONObject notification = new JSONObject();
            notification.put("title", "🚨 URGENT: " + bloodGroup + " Needed!");
            notification.put("body", "Emergency at " + location + ". Tap to view details.");
            notification.put("sound", "default");

            jsonBody.put("notification", notification);

            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, FCM_API_URL, jsonBody,
                    response -> { /* Notification Sent Successfully */ },
                    error -> { /* Notification Failed to send */ }) {
                @Override
                public Map<String, String> getHeaders() {
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Content-Type", "application/json");
                    headers.put("Authorization", "key=" + FCM_SERVER_KEY);
                    return headers;
                }
            };

            queue.add(jsonObjectRequest);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}