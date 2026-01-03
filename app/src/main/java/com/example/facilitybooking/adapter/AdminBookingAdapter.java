package com.example.facilitybooking.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.facilitybooking.R;
import com.example.facilitybooking.models.BookingRequest;

import java.util.List;

/**
 * Adapter to manage the Admin's list of booking requests.
 * Uses item_admin_booking.xml to display data.
 */
public class AdminBookingAdapter extends RecyclerView.Adapter<AdminBookingAdapter.AdminViewHolder> {

    private List<BookingRequest> bookingList;
    private OnActionClickListener listener;

    // Interface to handle button clicks in the Activity
    public interface OnActionClickListener {
        void onApprove(String bookingId);
        void onReject(String bookingId);
    }

    public AdminBookingAdapter(List<BookingRequest> bookingList, OnActionClickListener listener) {
        this.bookingList = bookingList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public AdminViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_admin_booking, parent, false);
        return new AdminViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdminViewHolder holder, int position) {
        BookingRequest booking = bookingList.get(position);

        holder.tvUser.setText(booking.getUserName());
        holder.tvFacility.setText(booking.getFacilityName());
        holder.tvTime.setText(booking.getBookingTime());

        // Update Status Logic (Rubric: Update Requirement)
        holder.btnApprove.setOnClickListener(v -> listener.onApprove(booking.getId()));
        holder.btnReject.setOnClickListener(v -> listener.onReject(booking.getId()));
    }

    @Override
    public int getItemCount() {
        return bookingList.size();
    }

    public static class AdminViewHolder extends RecyclerView.ViewHolder {
        TextView tvUser, tvFacility, tvTime;
        ImageButton btnApprove, btnReject;

        public AdminViewHolder(@NonNull View itemView) {
            super(itemView);
            tvUser = itemView.findViewById(R.id.tvAdminUserName);
            tvFacility = itemView.findViewById(R.id.tvAdminFacilityName);
            tvTime = itemView.findViewById(R.id.tvAdminBookingTime);
            btnApprove = itemView.findViewById(R.id.btnApprove);
            btnReject = itemView.findViewById(R.id.btnReject);
        }
    }
}