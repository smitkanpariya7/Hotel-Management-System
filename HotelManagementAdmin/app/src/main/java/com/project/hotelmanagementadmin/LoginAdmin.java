package com.project.hotelmanagementadmin;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.util.Log;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

public class LoginAdmin extends AppCompatActivity {

    private Button btnContinue;
    private EditText edtEmail, edtPassword;
    private FirebaseAuth mAuth;
    private FirebaseFirestore firestore;
    private ProgressDialog progressDialog;

    private static final String PREFS_NAME = "AdminPrefs";
    private static final String KEY_IS_ADMIN_LOGGED_IN = "isAdminLoggedIn";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // Check if user is already logged in
        if (mAuth.getCurrentUser() != null && isAdminLoggedIn()) {
            navigateToMainActivity();
            return;
        }

        setContentView(R.layout.activity_login_admin);

        // Initialize Firestore
        firestore = FirebaseFirestore.getInstance();

        // Reference UI elements
        btnContinue = findViewById(R.id.btnContinue);
        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);

        // Initialize progress dialog
        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Logging in...");
        progressDialog.setCancelable(false);

        // Set click listener for login button
        btnContinue.setOnClickListener(view -> loginAdmin());
    }

    private void loginAdmin() {
        String email = edtEmail.getText().toString().trim();
        String password = edtPassword.getText().toString().trim();

        // Validate input fields
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(LoginAdmin.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(LoginAdmin.this, "Please enter a valid email", Toast.LENGTH_SHORT).show();
            return;
        }

        // Check internet connection
        if (!isNetworkAvailable()) {
            Toast.makeText(LoginAdmin.this, "No internet connection!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Show loading dialog
        progressDialog.show();
        Log.d("LoginAdmin", "Attempting to log in...");

        // Firebase Authentication Login
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        FirebaseUser user = mAuth.getCurrentUser();
                        if (user != null) {
                            Log.d("LoginAdmin", "Firebase Auth Success: " + user.getUid());
                            checkIfAdmin(user.getUid());
                        } else {
                            progressDialog.dismiss();
                            Toast.makeText(LoginAdmin.this, "User not found!", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        progressDialog.dismiss();
                        String errorMessage = (task.getException() != null) ? task.getException().getMessage() : "Authentication failed.";
                        Toast.makeText(LoginAdmin.this, "Login Failed: " + errorMessage, Toast.LENGTH_SHORT).show();
                        Log.e("LoginError", errorMessage);
                    }
                });
    }

    private void checkIfAdmin(String uid) {
        Log.d("AdminCheck", "Checking if user is admin...");

        firestore.collection("admin").document(uid)
                .get()
                .addOnSuccessListener(documentSnapshot -> {
                    progressDialog.dismiss();
                    if (documentSnapshot.exists()) {
                        String role = documentSnapshot.getString("role");
                        Log.d("AdminCheck", "User role: " + role);
                        if ("admin".equals(role)) {
                            Log.d("LoginDebug", "Admin login successful, saving login status...");
                            saveAdminLoginStatus(true);
                            Toast.makeText(LoginAdmin.this, "Admin Login Successful!", Toast.LENGTH_SHORT).show();
                            navigateToMainActivity();
                        } else {
                            Toast.makeText(LoginAdmin.this, "Access Denied! Not an Admin.", Toast.LENGTH_SHORT).show();
                            mAuth.signOut();
                        }
                    } else {
                        Toast.makeText(LoginAdmin.this, "Admin data not found!", Toast.LENGTH_SHORT).show();
                        Log.d("AdminCheck", "No admin data for user: " + uid);
                        mAuth.signOut();
                    }
                })
                .addOnFailureListener(e -> {
                    progressDialog.dismiss();
                    Toast.makeText(LoginAdmin.this, "Error checking admin: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    Log.e("AdminCheckError", e.getMessage());
                });
    }

    private boolean isNetworkAvailable() {
        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        return activeNetwork != null && activeNetwork.isConnected();
    }

    private void saveAdminLoginStatus(boolean isLoggedIn) {
        SharedPreferences preferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putBoolean(KEY_IS_ADMIN_LOGGED_IN, isLoggedIn);
        editor.apply();
    }

    private boolean isAdminLoggedIn() {
        SharedPreferences preferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return preferences.getBoolean(KEY_IS_ADMIN_LOGGED_IN, false);
    }

    private void navigateToMainActivity() {
        Intent intent = new Intent(LoginAdmin.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}
