package com.yourname.blooddonors; // KEEP YOUR PACKAGE NAME!

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ViewRequestsActivity extends AppCompatActivity {

    RecyclerView recyclerViewEmergencies;
    EmergencyAdapter adapter;
    List<Emergency> emergencyList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_requests);

        recyclerViewEmergencies = findViewById(R.id.recyclerViewEmergencies);
        recyclerViewEmergencies.setLayoutManager(new LinearLayoutManager(this));

        // 1. Create an EMPTY list
        emergencyList = new ArrayList<>();

        // 2. Attach the adapter to the empty list (so it doesn't crash)
        adapter = new EmergencyAdapter(emergencyList);
        recyclerViewEmergencies.setAdapter(adapter);

        // 3. Show a small message so we know it's working but empty
        if (emergencyList.isEmpty()) {
            Toast.makeText(this, "No emergencies right now. Waiting for Cloud Data!", Toast.LENGTH_LONG).show();
        }
    }

    // =======================================================
    // MINI-CLASSES
    // =======================================================

    // A simple blueprint for an Emergency
    class Emergency {
        String blood, name, hospital, phone;
        public Emergency(String b, String n, String h, String p) { blood=b; name=n; hospital=h; phone=p; }
    }

    // The Adapter to build the visual cards when real data arrives
    class EmergencyAdapter extends RecyclerView.Adapter<EmergencyAdapter.ViewHolder> {
        List<Emergency> emergencies;

        public EmergencyAdapter(List<Emergency> list) { this.emergencies = list; }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_emergency, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Emergency current = emergencies.get(position);
            holder.tvBlood.setText(current.blood);
            holder.tvName.setText(current.name);
            holder.tvHospital.setText("Hospital: " + current.hospital);
            holder.tvPhone.setText("Contact: " + current.phone);
        }

        @Override
        public int getItemCount() { return emergencies.size(); }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvBlood, tvName, tvHospital, tvPhone;
            public ViewHolder(@NonNull View itemView) {
                super(itemView);
                tvBlood = itemView.findViewById(R.id.tvUrgentBlood);
                tvName = itemView.findViewById(R.id.tvPatientName);
                tvHospital = itemView.findViewById(R.id.tvHospitalInfo);
                tvPhone = itemView.findViewById(R.id.tvEmergencyContact);
            }
        }
    }
}