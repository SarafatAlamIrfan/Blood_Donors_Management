package com.project.blooddonors;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

// === FIREBASE IMPORTS ===
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.messaging.FirebaseMessaging;

public class DashboardActivity extends AppCompatActivity {

    // UI Variables
    RecyclerView recyclerViewDonors;
    EditText etSearch;
    ImageView btnLogout;
    CardView cardProfile, cardNeedBlood, cardEmergencies;

    DonorAdapter adapter;
    List<Donor> donorList;

    // Firebase Reference
    DatabaseReference databaseDonors;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // 1. AUTOMATIC NOTIFICATION SETUP
        // This subscribes the user to the "all_donors" topic so they get push alerts
        FirebaseMessaging.getInstance().subscribeToTopic("all_donors")
                .addOnCompleteListener(task -> {
                    if (!task.isSuccessful()) {
                        // Silent fail or log error
                    }
                });

        // Initialize Firebase
        databaseDonors = FirebaseDatabase.getInstance().getReference("donors");
        donorList = new ArrayList<>();

        // Map UI elements
        recyclerViewDonors = findViewById(R.id.recyclerViewDonors);
        etSearch = findViewById(R.id.etSearch);
        btnLogout = findViewById(R.id.btnLogout);
        cardProfile = findViewById(R.id.cardProfile);
        cardNeedBlood = findViewById(R.id.cardNeedBlood);
        cardEmergencies = findViewById(R.id.cardEmergencies);

        // Setup RecyclerView
        recyclerViewDonors.setLayoutManager(new LinearLayoutManager(this));
        adapter = new DonorAdapter(donorList);
        recyclerViewDonors.setAdapter(adapter);

        // Fetch Donors
        fetchDonorsFromCloud();

        // ==========================================
        // SEARCH BAR LOGIC
        // ==========================================
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterList(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });

        // ==========================================
        // NAVIGATION (The 3 Cards)
        // ==========================================
        cardProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, ProfileActivity.class));
            }
        });

        cardNeedBlood.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, RequestBloodActivity.class));
            }
        });

        cardEmergencies.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, ViewRequestsActivity.class));
            }
        });

        // ==========================================
        // LOGOUT LOGIC
        // ==========================================
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences sharedPreferences = getSharedPreferences("BloodAppPrefs", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.clear();
                editor.apply();

                Toast.makeText(DashboardActivity.this, "Logged Out", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(DashboardActivity.this, MainActivity.class));
                finish();
            }
        });
    }

    private void fetchDonorsFromCloud() {
        databaseDonors.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                donorList.clear();
                if (snapshot.exists()) {
                    for (DataSnapshot data : snapshot.getChildren()) {
                        String name = data.child("name").getValue(String.class);
                        String bloodGroup = data.child("bloodGroup").getValue(String.class);
                        String phone = data.child("phone").getValue(String.class);
                        String address = data.child("address").getValue(String.class);

                        if (name != null) {
                            donorList.add(new Donor(name, bloodGroup, phone, address));
                        }
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(DashboardActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void filterList(String text) {
        List<Donor> filteredList = new ArrayList<>();
        for (Donor donor : donorList) {
            if (donor.getBloodGroup().toLowerCase().contains(text.toLowerCase()) ||
                    donor.getAddress().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(donor);
            }
        }
        if (adapter != null) {
            adapter.setFilteredList(filteredList);
        }
    }
}