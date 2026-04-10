package com.yourname.blooddonors; // KEEP YOUR PACKAGE NAME!

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class DonorAdapter extends RecyclerView.Adapter<DonorAdapter.DonorViewHolder> {

    private List<Donor> donorList;

    // Constructor gets the list of data
    public DonorAdapter(List<Donor> donorList) {
        this.donorList = donorList;
    }

    // Method to update the list when we search/filter
    public void setFilteredList(List<Donor> filteredList) {
        this.donorList = filteredList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public DonorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate (build) the item_donor.xml layout
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_donor, parent, false);
        return new DonorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DonorViewHolder holder, int position) {
        // Get a single donor from the list
        Donor currentDonor = donorList.get(position);

        // Put the donor's data into the text boxes
        holder.tvName.setText(currentDonor.getName());
        holder.tvBloodGroup.setText(currentDonor.getBloodGroup());
        holder.tvPhone.setText("Phone: " + currentDonor.getPhone());
        holder.tvAddress.setText("Location: " + currentDonor.getAddress());
    }

    @Override
    public int getItemCount() {
        return donorList.size(); // Tells the list how many items to draw
    }

    // This class holds the view items for one card
    public static class DonorViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvBloodGroup, tvPhone, tvAddress;

        public DonorViewHolder(@NonNull View itemView) {
            super(itemView);
            // Link variables to the IDs in item_donor.xml
            tvName = itemView.findViewById(R.id.tvItemName);
            tvBloodGroup = itemView.findViewById(R.id.tvItemBloodGroup);
            tvPhone = itemView.findViewById(R.id.tvItemPhone);
            tvAddress = itemView.findViewById(R.id.tvItemAddress);
        }
    }
}