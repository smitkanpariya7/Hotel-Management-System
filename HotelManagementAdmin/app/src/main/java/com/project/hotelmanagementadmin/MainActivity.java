package com.project.hotelmanagementadmin;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bottom Navigation
       // BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        // Set default fragment (DashboardFragment) on app launch
//        if (savedInstanceState == null) {
//            loadFragment(new DashboardFragment()); // Load the Dashboard fragment initially
//            bottomNavigationView.setSelectedItemId(R.id.nav_dashboard);
//        }

        // Handle fragment changes on bottom navigation item click
//        bottomNavigationView.setOnItemSelectedListener(item -> {
//            Fragment selectedFragment = null;
//
//            switch (item.getItemId()) {
//                case R.id.nav_dashboard:
//                    selectedFragment = new DashboardFragment();
//                    break;
//                case R.id.nav_profile:
//                    selectedFragment = new ProfileFragment();
//                    break;
//                case R.id.nav_bookings:
//                    selectedFragment = new BookingsFragment();
//                    break;
//            }
//
//            if (selectedFragment != null) {
//                loadFragment(selectedFragment);
//            }
//
//            return true;
//        });
        if (savedInstanceState == null) {
          loadFragment(new DashboardFragment());
        }
    }

    // Helper method to replace fragments
    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .setTransition(FragmentTransaction.TRANSIT_FRAGMENT_FADE)
                .commit();
    }
}
