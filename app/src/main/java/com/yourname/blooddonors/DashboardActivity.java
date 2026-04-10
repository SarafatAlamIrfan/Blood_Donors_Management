package com.yourname.blooddonors; // KEEP YOUR PACKAGE NAME!

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    RecyclerView recyclerViewDonors;
    SearchView searchView;
    // 1. Added all the new buttons
    Button btnLogout, btnEditProfile, btnRequestBlood, btnViewRequests;
    DatabaseHelper myDb;
    DonorAdapter adapter;
    List<Donor> donorList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        myDb = new DatabaseHelper(this);
        donorList = new ArrayList<>();

        recyclerViewDonors = findViewById(R.id.recyclerViewDonors);
        searchView = findViewById(R.id.searchView);

        // 2. Map the new buttons
        btnLogout = findViewById(R.id.btnLogout);
        btnEditProfile = findViewById(R.id.btnEditProfile);
        btnRequestBlood = findViewById(R.id.btnRequestBlood);
        btnViewRequests = findViewById(R.id.btnViewRequests);

        recyclerViewDonors.setLayoutManager(new LinearLayoutManager(this));
        loadDonorsFromDatabase();
        adapter = new DonorAdapter(donorList);
        recyclerViewDonors.setAdapter(adapter);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterList(newText);
                return true;
            }
        });

        btnEditProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Travel from Dashboard to ProfileActivity
                android.content.Intent intent = new android.content.Intent(DashboardActivity.this, ProfileActivity.class);
                startActivity(intent);
            }
        });

        btnRequestBlood.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Travel from Dashboard to RequestBloodActivity
                Intent intent = new Intent(DashboardActivity.this, RequestBloodActivity.class);
                startActivity(intent);
            }
        });

        btnViewRequests.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, ViewRequestsActivity.class);
                startActivity(intent);
            }
        });

        // Existing Logout Logic
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences sharedPreferences = getSharedPreferences("BloodAppPrefs", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.clear();
                editor.apply();

                Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void loadDonorsFromDatabase() {
        Cursor cursor = myDb.getAllDonors();
        if (cursor.getCount() == 0) {
            Toast.makeText(this, "No Donors Found", Toast.LENGTH_SHORT).show();
            return;
        }
        while (cursor.moveToNext()) {
            String name = cursor.getString(1);
            String bloodGroup = cursor.getString(2);
            String phone = cursor.getString(3);
            String address = cursor.getString(4);
            donorList.add(new Donor(name, bloodGroup, phone, address));
        }
    }

    private void filterList(String text) {
        List<Donor> filteredList = new ArrayList<>();
        for (Donor donor : donorList) {
            if (donor.getBloodGroup().toLowerCase().contains(text.toLowerCase()) ||
                    donor.getAddress().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(donor);
            }
        }
        if (filteredList.isEmpty()) {
            Toast.makeText(this, "No data found", Toast.LENGTH_SHORT).show();
        } else {
            adapter.setFilteredList(filteredList);
        }
    }
}