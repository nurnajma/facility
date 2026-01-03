package com.example.facilitybooking.adapter;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.facilitybooking.R;
import com.example.facilitybooking.models.Facility;

import java.util.List;

/**
 * FacilityAdapter manages the list of facilities in the RecyclerView.
 * This includes logic for handling context menus (Delete/Details) as per the Lab PDF.
 */
public class FacilityAdapter extends RecyclerView.Adapter<FacilityAdapter.FacilityViewHolder> {

    private List<Facility> facilityList;
    private int position;

    public FacilityAdapter(List<Facility> facilityList) {
        this.facilityList = facilityList;
    }

    @NonNull
    @Override
    public FacilityViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Ensure the layout name 'item_facility.xml' matches your layout file name
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_facility, parent, false);
        return new FacilityViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FacilityViewHolder holder, int position) {
        Facility facility = facilityList.get(position);

        // Ensure these IDs (tvFacilityName, tvFacilityLocation) exist in item_facility.xml
        holder.tvName.setText(facility.getName());
        holder.tvLocation.setText(facility.getLocation());

        // Standard long-click listener to track which item is selected for the context menu
        holder.itemView.setOnLongClickListener(v -> {
            setPosition(holder.getAdapterPosition());
            return false;
        });
    }

    @Override
    public int getItemCount() {
        return facilityList != null ? facilityList.size() : 0;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    /**
     * Used by the Activity to get the object that was long-pressed
     */
    public Facility getSelectedItem() {
        if (position >= 0 && position < facilityList.size()) {
            return facilityList.get(position);
        }
        return null;
    }

    public static class FacilityViewHolder extends RecyclerView.ViewHolder
            implements View.OnCreateContextMenuListener {

        TextView tvName, tvLocation;

        public FacilityViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvFacilityName);
            tvLocation = itemView.findViewById(R.id.tvFacilityLocation);

            // Enable context menu on the item
            itemView.setOnCreateContextMenuListener(this);
        }

        @Override
        public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
            // IDs should match your context_menu.xml or be defined in strings/ids
            menu.setHeaderTitle("Select Action");
            menu.add(0, R.id.menu_details, 0, "Details");
            menu.add(0, R.id.menu_delete, 1, "Delete");
        }
    }
}