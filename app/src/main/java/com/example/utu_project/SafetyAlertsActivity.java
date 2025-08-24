package com.example.utu_project;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class SafetyAlertsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_safety_alerts);

        ImageButton backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());

        findViewById(R.id.callPoliceButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                callPolice();
            }
        });

        findViewById(R.id.openMapsButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openNearbyPoliceOnMaps();
            }
        });

        findViewById(R.id.quickTipsButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openSafetyTips();
            }
        });
    }

    private void callPolice() {
        Intent callIntent = new Intent(Intent.ACTION_CALL);
        callIntent.setData(Uri.parse("tel:100"));
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) == PackageManager.PERMISSION_GRANTED) {
            startActivity(callIntent);
        } else {
            Toast.makeText(this, "Phone permission required to call 100", Toast.LENGTH_SHORT).show();
        }
    }

    private void openNearbyPoliceOnMaps() {
        try {
            Uri gmmIntentUri = Uri.parse("geo:0,0?q=police+station");
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");
            startActivity(mapIntent);
        } catch (Exception e) {
            // fallback to generic map search if Google Maps not installed
            Uri webUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=police+station");
            startActivity(new Intent(Intent.ACTION_VIEW, webUri));
        }
    }

    private void openSafetyTips() {
        startActivity(new Intent(this, SafetyTipsActivity.class));
    }
}
