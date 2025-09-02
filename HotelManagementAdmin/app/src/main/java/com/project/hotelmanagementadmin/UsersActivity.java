package com.project.hotelmanagementadmin;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class UsersActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private UserAdapter userAdapter;
    private TextView totalUsersText;
    private FirebaseFirestore db = FirebaseFirestore.getInstance();
    private CollectionReference usersRef = db.collection("users"); // Firestore collection

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_users);

        recyclerView = findViewById(R.id.users_recycler_view);
        totalUsersText = findViewById(R.id.total_users_text);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Fetch users from Firestore
        fetchUsersFromFirebase();
    }

    private void fetchUsersFromFirebase() {
        usersRef.get().addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                List<User> firebaseUsers = new ArrayList<>();
                for (QueryDocumentSnapshot document : task.getResult()) {
                    String name = document.getString("name");
                    String email = document.getString("email");
                    String phoneNumber = document.getString("phone");

                    firebaseUsers.add(new User(name, email, phoneNumber));
                }

                // Update RecyclerView with Firestore data
                updateRecyclerView(firebaseUsers);

            } else {
                Log.e("Firebase", "Error getting documents: ", task.getException());
            }
        });
    }

    private void updateRecyclerView(List<User> users) {
        userAdapter = new UserAdapter(users);
        recyclerView.setAdapter(userAdapter);

        // Update total user count
        totalUsersText.setText("Total Users: " + users.size());
    }
}
