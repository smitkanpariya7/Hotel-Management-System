package com.project.hotelmanagementadmin;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class UploadRooms {
    private FirebaseFirestore db = FirebaseFirestore.getInstance();

    public void addRoomsToFirestore() {
        for (int i = 1; i <= 50; i++) {
            String roomId = "rooms" + i;

            Map<String, Object> room = new HashMap<>();
            room.put("roomNumber", String.valueOf(i));
            room.put("type", i % 2 == 0 ? "Luxury Suite" : "Deluxe Room"); // Alternate room types
            room.put("price", 2500 + (i * 50)); // Increasing price for each room
            room.put("status", i % 3 == 0 ? "Booked" : "Available"); // Random availability

            db.collection("rooms").document(roomId).set(room)
                    .addOnSuccessListener(aVoid -> System.out.println("Room " + roomId + " added successfully"))
                    .addOnFailureListener(e -> System.out.println("Error adding room: " + e.getMessage()));
        }
    }
}
