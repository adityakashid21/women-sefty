package com.example.utu_project;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class SettingsActivity extends AppCompatActivity {

    private EditText userNameEditText;
    private EditText emergencyMessageEditText;
    private Switch darkModeSwitch;
    private Switch shakeDetectionSwitch;
    private Switch autoLocationSwitch;
    private Button saveButton;
    private ImageButton backButton;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        initializeViews();
        setupPreferences();
        loadSettings();
        setupClickListeners();
    }

    private void initializeViews() {
        userNameEditText = findViewById(R.id.userNameEditText);
        emergencyMessageEditText = findViewById(R.id.emergencyMessageEditText);
        darkModeSwitch = findViewById(R.id.darkModeSwitch);
        shakeDetectionSwitch = findViewById(R.id.shakeDetectionSwitch);
        autoLocationSwitch = findViewById(R.id.autoLocationSwitch);
        saveButton = findViewById(R.id.saveButton);
        backButton = findViewById(R.id.backButton);
    }

    private void setupPreferences() {
        preferences = getSharedPreferences("WomenSafetySettings", MODE_PRIVATE);
    }

    private void loadSettings() {
        userNameEditText.setText(preferences.getString("user_name", ""));
        emergencyMessageEditText.setText(preferences.getString("emergency_message", 
            "🚨 EMERGENCY ALERT 🚨\\nI need help! Please contact me immediately or call emergency services."));
        darkModeSwitch.setChecked(preferences.getBoolean("dark_mode", false));
        shakeDetectionSwitch.setChecked(preferences.getBoolean("shake_detection", true));
        autoLocationSwitch.setChecked(preferences.getBoolean("auto_location", true));
    }

    private void setupClickListeners() {
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveSettings();
            }
        });

        darkModeSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
        });
    }

    private void saveSettings() {
        SharedPreferences.Editor editor = preferences.edit();
        
        editor.putString("user_name", userNameEditText.getText().toString().trim());
        editor.putString("emergency_message", emergencyMessageEditText.getText().toString().trim());
        editor.putBoolean("dark_mode", darkModeSwitch.isChecked());
        editor.putBoolean("shake_detection", shakeDetectionSwitch.isChecked());
        editor.putBoolean("auto_location", autoLocationSwitch.isChecked());
        
        editor.apply();
        
        Toast.makeText(this, "Settings saved successfully", Toast.LENGTH_SHORT).show();
    }
} 