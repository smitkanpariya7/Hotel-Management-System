package com.project.hotelmanagementadmin;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class SignupAdmin extends AppCompatActivity {


    private EditText edtEmail, edtPassword, edtConfirmPassword;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db; // Firestore instance

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup_admin);

        // Initialize Firebase Auth and Firestore
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Initialize UI components
        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);
        edtConfirmPassword = findViewById(R.id.edtConfirmPassword);

        // Set up the Sign Up button click listener
        findViewById(R.id.btnRegister).setOnClickListener(view -> signUpUser());
    }

    private void signUpUser() {
        String email = edtEmail.getText().toString().trim();
        String password = edtPassword.getText().toString().trim();
        String confirmPassword = edtConfirmPassword.getText().toString().trim();

        // Validate inputs
        if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(SignupAdmin.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validate email format
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(SignupAdmin.this, "Please enter a valid email address", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validate password length
        if (password.length() < 6) {
            Toast.makeText(SignupAdmin.this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validate password match
        if (!password.equals(confirmPassword)) {
            Toast.makeText(SignupAdmin.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }

        // Register the user in Firebase Authentication
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        FirebaseUser user = mAuth.getCurrentUser();
                        if (user != null) {
                            saveUserToFirestore(user.getUid(), email);  // ✅ Save user to Firestore
                        }
                    } else {
                        Toast.makeText(SignupAdmin.this, "Sign Up Failed: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

    // ✅ Ensure Firestore writes are happening correctly
    private void saveUserToFirestore(String userId, String email) {
        // User data
        Map<String, Object> user = new HashMap<>();
        user.put("userId", userId);
        user.put("email", email);
        user.put("createdAt", System.currentTimeMillis()); // ✅ Timestamp for tracking

        // Store in Firestore
        db.collection("users").document(userId)
                .set(user)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(SignupAdmin.this, "User registered successfully!", Toast.LENGTH_SHORT).show();
                    android.util.Log.d("FirestoreSuccess", "User data saved for: " + userId);

                    // Redirect to login
                    startActivity(new Intent(SignupAdmin.this, LoginAdmin.class));
                    finish();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(SignupAdmin.this, "Error saving user: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    android.util.Log.e("FirestoreError", "Error saving user: " + e.getMessage());
                });
    }


}