package com.project.hotelmanagementadmin;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class AddRoomActivity extends AppCompatActivity {
    private EditText roomNumber, roomPrice, roomType, roomDescription;
    private Spinner roomAvailability;
    private CheckBox amenityWifi, amenityAirConditioning, amenityLaundry, amenityTv, amenityFreeBreakfast;
    private Button saveRoomBtn;
    private ProgressBar progressBar;
    private FirebaseFirestore firestore;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_room);

        firestore = FirebaseFirestore.getInstance();

        roomNumber = findViewById(R.id.room_number);
        roomPrice = findViewById(R.id.room_price);
        roomType = findViewById(R.id.room_type);
        roomAvailability = findViewById(R.id.roomAvailability); // Spinner for Availability
        roomDescription = findViewById(R.id.room_description);
        amenityWifi = findViewById(R.id.amenity_wifi);
        amenityAirConditioning = findViewById(R.id.amenity_air_conditioning);
        amenityLaundry = findViewById(R.id.amenity_laundry);
        amenityTv = findViewById(R.id.amenity_tv);
        amenityFreeBreakfast = findViewById(R.id.amenity_free_breakfast);
        saveRoomBtn = findViewById(R.id.save_room_btn);
        progressBar = findViewById(R.id.progress_bar);

        progressBar.setVisibility(View.INVISIBLE);

        // Set up the spinner with room availability options
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.room_availability_options, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        roomAvailability.setAdapter(adapter);

        saveRoomBtn.setOnClickListener(v -> saveRoomToFirestore());
    }

    private void saveRoomToFirestore() {
        String number = roomNumber.getText().toString().trim();
        String price = roomPrice.getText().toString().trim();
        String type = roomType.getText().toString().trim();

        // Get selected availability from Spinner
        String availability = roomAvailability.getSelectedItem().toString().trim();

        String description = roomDescription.getText().toString().trim();

        if (TextUtils.isEmpty(number) || TextUtils.isEmpty(price) || TextUtils.isEmpty(type) ||
                TextUtils.isEmpty(availability) || TextUtils.isEmpty(description)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);

        Map<String, Object> roomData = new HashMap<>();
        roomData.put("roomNumber", number);
        roomData.put("price", Integer.parseInt(price));
        roomData.put("type", type);
        roomData.put("availability", availability);
        roomData.put("description", description);
        roomData.put("amenities", getSelectedAmenities());

        firestore.collection("Rooms").document(number).set(roomData)
                .addOnSuccessListener(aVoid -> {
                    progressBar.setVisibility(View.INVISIBLE);
                    Toast.makeText(this, "Room added successfully!", Toast.LENGTH_SHORT).show();
                    clearFields();
                })
                .addOnFailureListener(e -> {
                    progressBar.setVisibility(View.INVISIBLE);
                    Log.e("FirestoreError", "Failed to save room data: " + e.getMessage());
                    Toast.makeText(this, "Failed to save room data!", Toast.LENGTH_SHORT).show();
                });
    }

    private Map<String, Boolean> getSelectedAmenities() {
        Map<String, Boolean> amenities = new HashMap<>();
        amenities.put("WiFi", amenityWifi.isChecked());
        amenities.put("AirConditioning", amenityAirConditioning.isChecked());
        amenities.put("Laundry", amenityLaundry.isChecked());
        amenities.put("TV", amenityTv.isChecked());
        amenities.put("FreeBreakfast", amenityFreeBreakfast.isChecked());
        return amenities;
    }

    private void clearFields() {
        roomNumber.setText("");
        roomPrice.setText("");
        roomType.setText("");
        roomAvailability.setSelection(0); // Reset spinner to the first item (default value)
        roomDescription.setText("");
        amenityWifi.setChecked(false);
        amenityAirConditioning.setChecked(false);
        amenityLaundry.setChecked(false);
        amenityTv.setChecked(false);
        amenityFreeBreakfast.setChecked(false);
    }
}