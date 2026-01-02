package com.example.facilitybooking;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.facilitybooking.models.Facility;
import java.util.ArrayList;
import java.util.List;

/**
 * MainActivity handles the User Dashboard.
 * Requirement: Retrieve/Read data from database (Page 5).
 */
public class MainActivity extends AppCompatActivity {

    private RecyclerView rvFacilities;
    private TextView tvWelcome;
    private List<Facility> facilityList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Initialize UI Elements
        tvWelcome = findViewById(R.id.tvWelcome);
        rvFacilities = findViewById(R.id.rvFacilities);

        // 2. Set up RecyclerView
        rvFacilities.setLayoutManager(new LinearLayoutManager(this));

        // 3. Fetch Data (Retrieve Requirement)
        fetchFacilitiesFromDatabase();

        // 4. Update UI with User Info (Simulated from Login)
        String username = getIntent().getStringExtra("USERNAME");
        if (username != null) {
            tvWelcome.setText("Hello, " + username + "!");
        }
    }

    /**
     * This method simulates retrieving data from your MySQL database.
     * In the final project, replace this with a Volley/Retrofit call.
     */
    private void fetchFacilitiesFromDatabase() {
        facilityList = new ArrayList<>();

        // Adding dummy data to test the layout
        facilityList.add(new Facility("1", "Tech-Hub Conference Hall", "Building A, Level 4", "Meeting", ""));
        facilityList.add(new Facility("2", "Rooftop Tennis Club", "North Block Roof", "Sports", ""));
        facilityList.add(new Facility("3", "Creative Studio", "Main Library, Level 2", "Study", ""));

        // Link the list to the UI using an Adapter
        // Note: You will need to create FacilityAdapter.java similar to AdminBookingAdapter
        setupAdapter();
    }

    private void setupAdapter() {
        // This is where you would initialize your FacilityAdapter
        // Example: FacilityAdapter adapter = new FacilityAdapter(facilityList);
        // rvFacilities.setAdapter(adapter);

        Toast.makeText(this, "Retrieved " + facilityList.size() + " facilities", Toast.LENGTH_SHORT).show();
    }
}