package com.example.utu_project;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private static final int PERMISSION_REQUEST_CODE = 123;
    private Button sosButton;
    private Button emergencyContactsButton;
    private Button safetyTipsButton;
    private Button locationButton;
    private Button fakeCallButton;
    private Button safetyAlertsButton;
    private Button shakeEmergencyButton;
    private android.widget.ImageButton settingsButton;
    private EnhancedSoundManager soundManager;
    private LocationManager locationManager;
    private SensorManager sensorManager;
    private Sensor accelerometer;
    private ShakeDetector shakeDetector;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize buttons
        sosButton = findViewById(R.id.sosButton);
        emergencyContactsButton = findViewById(R.id.emergencyContactsButton);
        safetyTipsButton = findViewById(R.id.safetyTipsButton);
        locationButton = findViewById(R.id.locationButton);
        fakeCallButton = findViewById(R.id.fakeCallButton);
        safetyAlertsButton = findViewById(R.id.safetyAlertsButton);
        shakeEmergencyButton = findViewById(R.id.shakeEmergencyButton);
        settingsButton = findViewById(R.id.settingsButton);

        // Set click listeners
        sosButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleSOS();
            }
        });

        emergencyContactsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openEmergencyContacts();
            }
        });

        safetyTipsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showSafetyTips();
            }
        });

        locationButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareLocation();
            }
        });

        fakeCallButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startFakeCall();
            }
        });

        safetyAlertsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openSafetyAlerts();
            }
        });

        shakeEmergencyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleShakeEmergency();
            }
        });

        settingsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openSettings();
            }
        });

        // Initialize managers
        soundManager = new EnhancedSoundManager(this);
        locationManager = new LocationManager(this);
        
        // Initialize shake detection
        setupShakeDetection();
        
        // Request permissions
        requestPermissions();
    }

    private void requestPermissions() {
        boolean needCall = ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED;
        boolean needFine = ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED;
        boolean needCoarse = ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED;
        boolean needSms = ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED;

        if (needCall || needFine || needCoarse || needSms) {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.CALL_PHONE,
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION,
                            Manifest.permission.SEND_SMS
                    },
                    PERMISSION_REQUEST_CODE
            );
        }
    }

    private void handleSOS() {
        // Play SOS beep sound at maximum volume
        if (soundManager != null) {
            soundManager.setMaxVolume();
            soundManager.playCustomSOSSound(); // This will try custom audio first, then fall back to built-in
        }
        
        // Call emergency number (100 for India)
        String emergencyNumber = "100";
        Intent callIntent = new Intent(Intent.ACTION_CALL);
        callIntent.setData(Uri.parse("tel:" + emergencyNumber));
        
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) == PackageManager.PERMISSION_GRANTED) {
            startActivity(callIntent);
        } else {
            Toast.makeText(this, "Permission needed to make calls", Toast.LENGTH_SHORT).show();
        }
    }

    private void openEmergencyContacts() {
        try {
            Log.d("MainActivity", "Opening Emergency Contacts Activity");
            Intent intent = new Intent(MainActivity.this, EmergencyContactsActivity.class);
            startActivity(intent);
            Log.d("MainActivity", "Emergency Contacts Activity started successfully");
        } catch (Exception e) {
            Log.e("MainActivity", "Error opening Emergency Contacts: " + e.getMessage(), e);
            Toast.makeText(this, "Error opening Emergency Contacts: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void showSafetyTips() {
        try {
            Log.d("MainActivity", "Opening Safety Tips Activity");
            Intent intent = new Intent(MainActivity.this, SafetyTipsActivity.class);
            startActivity(intent);
            Log.d("MainActivity", "Safety Tips Activity started successfully");
        } catch (Exception e) {
            Log.e("MainActivity", "Error opening Safety Tips: " + e.getMessage(), e);
            Toast.makeText(this, "Error opening Safety Tips: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void shareLocation() {
        // Share current location via chooser intent (and optionally via SMS if permissions exist)
        locationManager.getCurrentLocation(new LocationManager.LocationCallback() {
            @Override
            public void onLocationReceived(double latitude, double longitude) {
                String link = locationManager.getLocationLink(latitude, longitude);
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_SUBJECT, "My current location");
                shareIntent.putExtra(Intent.EXTRA_TEXT, "I'm here: " + link + "\nSent from Women Safety App");
                startActivity(Intent.createChooser(shareIntent, "Share location via"));

                // Also send to saved contacts (demo) if SMS permission is granted
                java.util.List<EmergencyContact> contacts = new java.util.ArrayList<>();
                contacts.add(new EmergencyContact("Emergency Contact 1", "1234567890"));
                contacts.add(new EmergencyContact("Emergency Contact 2", "0987654321"));
                locationManager.shareLocationWithContacts(contacts);
            }

            @Override
            public void onLocationError(String error) {
                Toast.makeText(MainActivity.this, "" + error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void openSafetyAlerts() {
        Intent intent = new Intent(MainActivity.this, SafetyAlertsActivity.class);
        startActivity(intent);
    }

    private void startFakeCall() {
        Intent intent = new Intent(MainActivity.this, FakeCallActivity.class);
        intent.putExtra("caller_name", "Mom");
        intent.putExtra("caller_number", "+91 98765 43210");
        startActivity(intent);
    }

    private void openSettings() {
        try {
            Log.d("MainActivity", "Opening Settings Activity");
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
            Log.d("MainActivity", "Settings Activity started successfully");
        } catch (Exception e) {
            Log.e("MainActivity", "Error opening Settings: " + e.getMessage(), e);
            Toast.makeText(this, "Error opening Settings: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void setupShakeDetection() {
        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        shakeDetector = new ShakeDetector();
        
        shakeDetector.setOnShakeListener(new ShakeDetector.OnShakeListener() {
            @Override
            public void onShake(int count) {
                if (count >= 3) {
                    // Trigger emergency after 3 shakes
                    handleShakeEmergency();
                }
            }
        });
    }

    private void handleShakeEmergency() {
        Toast.makeText(this, "Emergency triggered by shake detection!", Toast.LENGTH_SHORT).show();
        
        // Play emergency sound
        if (soundManager != null) {
            soundManager.setMaxVolume();
            soundManager.playEmergencyBeep();
        }
        
        // Share location
        shareLocation();
        
        // Show emergency dialog
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle("Emergency Activated")
                .setMessage("Emergency has been triggered by shake detection. Location shared with contacts.")
                .setPositiveButton("Call Emergency", (dialog, which) -> handleSOS())
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE) {
            boolean anyDenied = false;
            for (int result : grantResults) {
                if (result != PackageManager.PERMISSION_GRANTED) {
                    anyDenied = true;
                    break;
                }
            }
            if (anyDenied) {
                Toast.makeText(this, "Some permissions denied - certain features may not work (Calls, SMS, Location)", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "All permissions granted", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (sensorManager != null && accelerometer != null && shakeDetector != null) {
            sensorManager.registerListener(shakeDetector, accelerometer, SensorManager.SENSOR_DELAY_UI);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (sensorManager != null && shakeDetector != null) {
            sensorManager.unregisterListener(shakeDetector);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (soundManager != null) {
            soundManager.release();
        }
        if (sensorManager != null && shakeDetector != null) {
            sensorManager.unregisterListener(shakeDetector);
        }
    }
}
