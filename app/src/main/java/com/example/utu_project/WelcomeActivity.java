package com.example.utu_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    private Button getStartedButton;
    private Button learnMoreButton;
    private TextView welcomeTitle;
    private TextView welcomeSubtitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        // Initialize views
        getStartedButton = findViewById(R.id.getStartedButton);
        learnMoreButton = findViewById(R.id.learnMoreButton);
        welcomeTitle = findViewById(R.id.welcomeTitle);
        welcomeSubtitle = findViewById(R.id.welcomeSubtitle);

        // Set click listeners
        getStartedButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Go to main activity
                Intent intent = new Intent(WelcomeActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });

        learnMoreButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Show app features
                showAppFeatures();
            }
        });
    }

    private void showAppFeatures() {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle("App Features")
                .setMessage("🚨 SOS Emergency Call\n" +
                        "📞 Emergency Contacts\n" +
                        "📍 Location Sharing\n" +
                        "💡 Safety Tips\n" +
                        "⚠️ Safety Alerts\n" +
                        "🛡️ Quick Access to Help")
                .setPositiveButton("Get Started", (dialog, which) -> {
                    Intent intent = new Intent(WelcomeActivity.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("Close", null)
                .show();
    }
} 