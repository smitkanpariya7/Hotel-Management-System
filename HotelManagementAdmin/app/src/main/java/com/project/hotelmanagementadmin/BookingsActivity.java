package com.project.hotelmanagementadmin;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class BookingsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private BookingAdapter adapter;
    private List<Booking> bookingList;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bookings);

        recyclerView = findViewById(R.id.recyclerViewBookings);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        bookingList = new ArrayList<>();
        adapter = new BookingAdapter(bookingList);
        recyclerView.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();

        loadBookings();
    }

    private void loadBookings() {
        db.collection("bookings")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    bookingList.clear();
                    for (QueryDocumentSnapshot document : queryDocumentSnapshots) {
                        try {
                            // Retrieve Firestore fields
                            String guestName = document.getString("firstName");
                            String checkInDate = document.getString("checkinDate");
                            String checkOutDate = document.getString("checkoutDate");
                            String roomType = document.getString("roomType");

                            // Convert guests safely from String to int
                            int guests = 1; // Default value in case of errors
                            if (document.contains("guests")) {
                                Object guestsField = document.get("guests");
                                if (guestsField instanceof Number) {
                                    guests = ((Number) guestsField).intValue(); // If it's a number
                                } else if (guestsField instanceof String) {
                                    guests = Integer.parseInt((String) guestsField); // Convert if it's a string
                                }
                            }

                            // Create and add booking to the list
                            Booking booking = new Booking(guestName, checkInDate, checkOutDate, guests, roomType);
                            bookingList.add(booking);
                        } catch (Exception e) {
                            Log.e("BookingsActivity", "Error parsing booking data", e);
                        }
                    }
                    adapter.notifyDataSetChanged();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed to load bookings", Toast.LENGTH_SHORT).show();
                    Log.e("BookingsActivity", "Error loading bookings", e);
                });
    }
}
