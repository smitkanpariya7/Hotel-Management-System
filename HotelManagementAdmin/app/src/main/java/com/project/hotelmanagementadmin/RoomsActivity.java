package com.project.hotelmanagementadmin;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.firestore.*;
import java.util.ArrayList;
import java.util.List;

public class RoomsActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private RoomAdapter roomAdapter;
    private List<RoomModel> roomList = new ArrayList<>();
    private FirebaseFirestore db;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rooms);

        recyclerView = findViewById(R.id.recyclerViewRooms);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = FirebaseFirestore.getInstance();
        fetchRoomsFromFirestore();
    }

    private void fetchRoomsFromFirestore() {
        db.collection("Rooms").get().addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                roomList.clear();
                for (QueryDocumentSnapshot document : task.getResult()) {
                    try {
                        long roomNumber = 0;
                        Object roomNumberObj = document.get("roomNumber");
                        if (roomNumberObj instanceof Long) {
                            roomNumber = (Long) roomNumberObj;
                        } else if (roomNumberObj instanceof String) {
                            try {
                                roomNumber = Long.parseLong((String) roomNumberObj);
                            } catch (NumberFormatException e) {
                                Log.e("RoomsActivity", "Invalid roomNumber format in document: " + document.getId(), e);
                                continue;
                            }
                        }

                        double roomPrice = 0.0;
                        Object roomPriceObj = document.get("price");
                        if (roomPriceObj instanceof Double) {
                            roomPrice = (Double) roomPriceObj;
                        } else if (roomPriceObj instanceof Long) {
                            roomPrice = ((Long) roomPriceObj).doubleValue(); // Convert long to double
                        } else if (roomPriceObj instanceof String) {
                            try {
                                roomPrice = Double.parseDouble((String) roomPriceObj);
                            } catch (NumberFormatException e) {
                                Log.e("RoomsActivity", "Invalid roomPrice format in document: " + document.getId(), e);
                                continue;
                            }
                        }

                        RoomModel room = new RoomModel(
                                document.getId(),
                                document.getString("type"),
                                document.getString("availability"),
                                roomNumber,
                                roomPrice
                        );

                        roomList.add(room);
                    } catch (Exception e) {
                        Log.e("RoomsActivity", "Error parsing document: " + document.getId(), e);
                    }
                }
                updateUI();
            } else {
                Log.e("RoomsActivity", "Error fetching rooms: ", task.getException());
                Toast.makeText(RoomsActivity.this, "Error fetching data", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateUI() {
        if (roomAdapter == null) {
            roomAdapter = new RoomAdapter(this, roomList);
            recyclerView.setAdapter(roomAdapter);
        } else {
            roomAdapter.notifyDataSetChanged();
        }
    }
}
