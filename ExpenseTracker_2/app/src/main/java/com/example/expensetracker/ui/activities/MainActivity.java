package com.example.expensetracker.ui.activities;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;

import com.example.expensetracker.R;
import com.example.expensetracker.viewmodel.UserViewModel;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private UserViewModel userViewModel;
    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize ViewModel immediately
        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);

        // 1. Check Login Status first
        userViewModel.getCurrentUser().observe(this, user -> {
            if (user == null || !user.isLoggedIn) {
                // If not logged in, redirect and exit this Activity
                startActivity(new Intent(MainActivity.this, LoginActivity.class));
                finish();
            } else {
                // User is logged in, set up the UI (only runs once upon login success)
                setupNavigationUI();
            }
        });
    }

    /**
     * Sets up the main UI components, including EdgeToEdge and Navigation Component.
     * This method is called only after the login check passes.
     */
    private void setupNavigationUI() {
        // Prevent re-running if the UI is already set up (e.g., during orientation change)
        if (bottomNavigation != null) {
            return;
        }

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bottomNavigation = findViewById(R.id.bottom_navigation);

        // 1. Get the NavController from the NavHostFragment
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);

        if (navHostFragment != null) {
            NavController navController = navHostFragment.getNavController();

            // 2. Use NavigationUI to connect the BottomNavigationView to the NavController
            // This single line replaces all the manual setOnItemSelectedListener logic.
            NavigationUI.setupWithNavController(bottomNavigation, navController);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                if (checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)
                        != PackageManager.PERMISSION_GRANTED) {
                    requestPermissions(new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, 1001);
                }
            }



        }

    }
}