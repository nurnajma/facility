package com.example.facilitybooking.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.facilitybooking.R;
import com.example.facilitybooking.models.Facility;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;
import java.util.List;

/**
 * Adapter for the User-side facility list.
 * Binds Facility model data to item_facility.xml.
 */
public class FacilityAdapter extends RecyclerView.Adapter<FacilityAdapter.FacilityViewHolder> {

    private List<Facility> facilityList;
    private OnFacilityClickListener listener;

    public interface OnFacilityClickListener {
        void onFacilityClick(Facility facility);
    }

    public FacilityAdapter(List<Facility> facilityList, OnFacilityClickListener listener) {
        this.facilityList = facilityList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public FacilityViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_facility, parent, false);
        return new FacilityViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FacilityViewHolder holder, int position) {
        Facility facility = facilityList.get(position);

        holder.tvName.setText(facility.getName());
        holder.tvLocation.setText(facility.getLocation());
        holder.tvCategory.setText(facility.getCategory());

        // Handle "View" button click to open booking form
        holder.btnView.setOnClickListener(v -> listener.onFacilityClick(facility));
    }

    @Override
    public int getItemCount() {
        return facilityList.size();
    }

    public static class FacilityViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvLocation, tvCategory;
        ShapeableImageView imgFacility;
        MaterialButton btnView;

        public FacilityViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvFacilityName);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            imgFacility = itemView.findViewById(R.id.imgFacility);
            btnView = itemView.findViewById(R.id.btnView);
        }
    }
}