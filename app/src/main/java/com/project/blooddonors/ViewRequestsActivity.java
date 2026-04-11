package com.project.blooddonors; // Keep your correct package name!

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

// === FIREBASE IMPORTS ===
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class ViewRequestsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    RequestAdapter adapter;
    List<BloodRequest> requestList;
    DatabaseReference databaseRequests;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_requests); // Assuming your XML is named this

        // PERFECT MATCH to your XML ID!
        recyclerView = findViewById(R.id.recyclerViewEmergencies);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        requestList = new ArrayList<>();
        adapter = new RequestAdapter(requestList);
        recyclerView.setAdapter(adapter);

        // Point Firebase to the "blood_requests" folder
        databaseRequests = FirebaseDatabase.getInstance().getReference("blood_requests");

        fetchEmergencyRequests();
    }

    private void fetchEmergencyRequests() {
        databaseRequests.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                requestList.clear();

                for (DataSnapshot requestSnapshot : snapshot.getChildren()) {
                    BloodRequest request = requestSnapshot.getValue(BloodRequest.class);
                    if (request != null) {
                        requestList.add(request);
                    }
                }

                adapter.notifyDataSetChanged();

                if(requestList.isEmpty()){
                    Toast.makeText(ViewRequestsActivity.this, "No active emergencies right now.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ViewRequestsActivity.this, "Cloud Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    // =========================================================================
    // THE ADAPTER
    // =========================================================================
    public class RequestAdapter extends RecyclerView.Adapter<RequestAdapter.RequestViewHolder> {

        private List<BloodRequest> requestList;

        public RequestAdapter(List<BloodRequest> requestList) {
            this.requestList = requestList;
        }

        @NonNull
        @Override
        public RequestViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            // This looks for a layout file named "item_blood_request.xml" to design the cards
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_blood_request, parent, false);
            return new RequestViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull RequestViewHolder holder, int position) {
            BloodRequest request = requestList.get(position);

            holder.tvPatientName.setText("Patient: " + request.getPatientName());
            holder.tvBloodGroup.setText("Needs: " + request.getBloodGroup());
            holder.tvLocation.setText("Location: " + request.getLocation());
            holder.tvContact.setText("Contact: " + request.getContactPhone());
        }

        @Override
        public int getItemCount() {
            return requestList.size();
        }

        public class RequestViewHolder extends RecyclerView.ViewHolder {
            TextView tvPatientName, tvBloodGroup, tvLocation, tvContact;

            public RequestViewHolder(@NonNull View itemView) {
                super(itemView);
                tvPatientName = itemView.findViewById(R.id.tvPatientName);
                tvBloodGroup = itemView.findViewById(R.id.tvBloodGroup);
                tvLocation = itemView.findViewById(R.id.tvLocation);
                tvContact = itemView.findViewById(R.id.tvContact);
            }
        }
    }
}