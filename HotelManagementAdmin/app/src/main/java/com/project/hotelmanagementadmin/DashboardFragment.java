package com.project.hotelmanagementadmin;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.FirebaseFirestore;

public class DashboardFragment extends Fragment {

    private TextView tvUsersCount, tvRoomsCount, tvServiceCount, tvBookingsCount, tvReviewsCount;
    private FirebaseFirestore firestore;
    private CardView cardUsers, cardRooms,  cardBookings, cardReviews;
    private FloatingActionButton actionButton;

    private static final String PREFS_NAME = "AdminPrefs";
    private static final String KEY_IS_ADMIN_LOGGED_IN = "isAdminLoggedIn";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        // Check if admin is logged in, if not redirect to login
        if (!isAdminLoggedIn()) {
            redirectToLogin();
            return view; // Prevent further execution
        }

        // Initialize Firebase Firestore
        firestore = FirebaseFirestore.getInstance();

        // Reference UI Elements
        actionButton = view.findViewById(R.id.fabAddRoom);
        tvUsersCount = view.findViewById(R.id.tvUsersCount);
        tvRoomsCount = view.findViewById(R.id.tvRoomsCount);
      //  tvServiceCount = view.findViewById(R.id.tvServiceCount);
        tvBookingsCount = view.findViewById(R.id.tvBookingsCount);
        tvReviewsCount = view.findViewById(R.id.tvReviewsCount);

        // Reference CardViews
        cardUsers = view.findViewById(R.id.cardUsers);
        cardRooms = view.findViewById(R.id.cardRooms);
        cardBookings = view.findViewById(R.id.cardBookings);
        cardReviews = view.findViewById(R.id.cardReviews);

        // Fetch Firestore Data
        fetchCounts();

        // Set Click Listeners for Navigation
        cardUsers.setOnClickListener(v -> openActivity(UsersActivity.class));
        cardRooms.setOnClickListener(v -> openActivity(RoomsActivity.class));
       // cardServices.setOnClickListener(v -> openActivity(ServicesActivity.class));
        cardBookings.setOnClickListener(v -> openActivity(BookingsActivity.class));
        cardReviews.setOnClickListener(v -> openActivity(ReviewsActivity.class));

        actionButton.setOnClickListener(v -> openActivity(AddRoomActivity.class));

        return view;
    }

    private void fetchCounts() {
        fetchCollectionCount("users", tvUsersCount, "users");
        fetchCollectionCount("Rooms", tvRoomsCount, "rooms");
        fetchCollectionCount("bookings", tvBookingsCount, "bookings");
        fetchCollectionCount("reviews", tvReviewsCount, "reviews");
    }

    private void fetchCollectionCount(String collectionName, TextView textView, String logTag) {
        firestore.collection(collectionName).get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    int count = queryDocumentSnapshots.size();
                    textView.setText(String.valueOf(count));
                })
                .addOnFailureListener(e -> {
                    Log.e("FirestoreError", "Failed to fetch " + logTag + " count: " + e.getMessage());
                    Toast.makeText(getContext(), "Error fetching " + logTag, Toast.LENGTH_SHORT).show();
                });
    }

    private void openActivity(Class<?> activityClass) {
        startActivity(new Intent(getContext(), activityClass));
    }

    private boolean isAdminLoggedIn() {
        SharedPreferences preferences = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return preferences.getBoolean(KEY_IS_ADMIN_LOGGED_IN, false);
    }

    private void redirectToLogin() {
        Toast.makeText(getContext(), "Session expired. Please log in again.", Toast.LENGTH_LONG).show();
        Intent intent = new Intent(getContext(), LoginAdmin.class);
        startActivity(intent);
        requireActivity().finish();
    }
}
