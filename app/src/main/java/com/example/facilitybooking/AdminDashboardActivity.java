package com.example.facilitybooking;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.facilitybooking.adapter.AdminBookingAdapter;
import com.example.facilitybooking.models.BookingRequest;
import java.util.ArrayList;
import java.util.List;

/**
 * Logic for the Admin Management screen.
 * Implements CRUD Update/Delete through the Adapter.
 */
public class AdminDashboardActivity extends AppCompatActivity implements AdminBookingAdapter.OnActionClickListener {

    private RecyclerView rvAdminBookings;
    private TextView tvCountPending, tvCountApproved;
    private List<BookingRequest> bookingList;
    private AdminBookingAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin); // Using your admin layout

        // 1. Initialize UI
        rvAdminBookings = findViewById(R.id.rvAdminBookings);
        // Note: Ensure these IDs match your activity_admin_dashboard.xml
        tvCountPending = findViewById(R.id.tvCountPending);
        tvCountApproved = findViewById(R.id.tvCountApproved);

        rvAdminBookings.setLayoutManager(new LinearLayoutManager(this));

        // 2. Load Data (Retrieve Requirement)
        loadBookingRequests();
    }

    private void loadBookingRequests() {
        bookingList = new ArrayList<>();
        // Sample data fetching
        bookingList.add(new BookingRequest("101", "Sarah Smith", "Tech-Hub Hall", "10:00 AM", "Pending"));
        bookingList.add(new BookingRequest("102", "John Doe", "Tennis Club", "02:00 PM", "Pending"));

        adapter = new AdminBookingAdapter(bookingList, this);
        rvAdminBookings.setAdapter(adapter);
    }

    @Override
    public void onApprove(String bookingId) {
        // Requirement: Update (Page 7)
        // In the final project, call PRESTige API to UPDATE status = 'Approved'
        Toast.makeText(this, "Booking " + bookingId + " Approved", Toast.LENGTH_SHORT).show();
        updateLocalStatus(bookingId, "Approved");
    }

    @Override
    public void onReject(String bookingId) {
        // Requirement: Delete/Update
        Toast.makeText(this, "Booking " + bookingId + " Rejected", Toast.LENGTH_SHORT).show();
        updateLocalStatus(bookingId, "Rejected");
    }

    private void updateLocalStatus(String id, String status) {
        // Find in list and refresh UI
        for (BookingRequest b : bookingList) {
            if (b.getId().equals(id)) {
                // You would typically re-fetch from DB here
                break;
            }
        }
    }
}