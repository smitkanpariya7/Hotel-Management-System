package com.project.hotelmanagementadmin;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import java.util.ArrayList;
import java.util.List;

public class ReviewsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ReviewAdapter reviewAdapter;
    private List<ReviewModel> reviewList;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reviews);

        // Initialize UI components
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize Firebase
        db = FirebaseFirestore.getInstance();

        // Initialize list & adapter
        reviewList = new ArrayList<>();
        reviewAdapter = new ReviewAdapter(reviewList);
        recyclerView.setAdapter(reviewAdapter);

        // Load reviews from Firestore
        loadReviews();
    }

    private void loadReviews() {
        db.collection("reviews")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        reviewList.clear();
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            String bookingId = document.getString("bookingId");
                            float rating = document.getDouble("rating").floatValue();
                            String reviewText = document.getString("reviewText");

                            reviewList.add(new ReviewModel(bookingId, rating, reviewText));
                        }
                        reviewAdapter.notifyDataSetChanged();
                    } else {
                        Toast.makeText(this, "Failed to load reviews", Toast.LENGTH_SHORT).show();
                        Log.e("ReviewsActivity", "Error getting reviews", task.getException());
                    }
                });
    }
}
