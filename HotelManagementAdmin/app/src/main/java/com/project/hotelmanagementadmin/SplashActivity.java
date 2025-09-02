package com.project.hotelmanagementadmin;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SplashActivity extends AppCompatActivity {
    final int SPLASH_DELAY = 2000;
    ImageView splashImage;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_splash);
        splashImage = findViewById(R.id.splashImage);
        Animation fadeScaleAnimation = AnimationUtils.loadAnimation(this, R.anim.fade_scale);
        splashImage.startAnimation(fadeScaleAnimation);
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, LoginAdmin.class);
            startActivity(intent);
            finish(); // Prevent user from going back to splash screen
        }, SPLASH_DELAY);


    }
}