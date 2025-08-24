package com.example.utu_project;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.telephony.SmsManager;
import android.util.Log;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;

import java.util.List;

public class LocationManager {
    private Context context;
    private FusedLocationProviderClient fusedLocationClient;

    public LocationManager(Context context) {
        this.context = context;
        this.fusedLocationClient = LocationServices.getFusedLocationProviderClient(context);
    }

    public interface LocationCallback {
        void onLocationReceived(double latitude, double longitude);
        void onLocationError(String error);
    }

    public void getCurrentLocation(LocationCallback callback) {
        if (ActivityCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED 
            && ActivityCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            callback.onLocationError("Location permission not granted");
            return;
        }

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(new OnSuccessListener<Location>() {
                    @Override
                    public void onSuccess(Location location) {
                        if (location != null) {
                            callback.onLocationReceived(location.getLatitude(), location.getLongitude());
                        } else {
                            callback.onLocationError("Unable to get location");
                        }
                    }
                });
    }

    public void shareLocationWithContacts(List<EmergencyContact> contacts) {
        getCurrentLocation(new LocationCallback() {
            @Override
            public void onLocationReceived(double latitude, double longitude) {
                String locationMessage = "🚨 EMERGENCY ALERT 🚨\n" +
                        "I need help! My current location is:\n" +
                        "https://maps.google.com/?q=" + latitude + "," + longitude + "\n" +
                        "Please contact me immediately or call emergency services.\n" +
                        "- Sent from Women Safety App";

                sendSMSToContacts(contacts, locationMessage);
            }

            @Override
            public void onLocationError(String error) {
                String emergencyMessage = "🚨 EMERGENCY ALERT 🚨\n" +
                        "I need help! Unable to get my exact location.\n" +
                        "Please contact me immediately or call emergency services.\n" +
                        "- Sent from Women Safety App";

                sendSMSToContacts(contacts, emergencyMessage);
            }
        });
    }

    private void sendSMSToContacts(List<EmergencyContact> contacts, String message) {
        if (ActivityCompat.checkSelfPermission(context, Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(context, "SMS permission not granted", Toast.LENGTH_SHORT).show();
            return;
        }

        SmsManager smsManager = SmsManager.getDefault();
        int sentCount = 0;

        for (EmergencyContact contact : contacts) {
            try {
                // Skip default emergency numbers
                if (!contact.getPhoneNumber().equals("100") && 
                    !contact.getPhoneNumber().equals("108") && 
                    !contact.getPhoneNumber().equals("1091")) {
                    
                    smsManager.sendTextMessage(contact.getPhoneNumber(), null, message, null, null);
                    sentCount++;
                    Log.d("LocationManager", "SMS sent to: " + contact.getName());
                }
            } catch (Exception e) {
                Log.e("LocationManager", "Failed to send SMS to " + contact.getName() + ": " + e.getMessage());
            }
        }

        if (sentCount > 0) {
            Toast.makeText(context, "Emergency alert sent to " + sentCount + " contacts", Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(context, "No personal contacts found to send alerts", Toast.LENGTH_SHORT).show();
        }
    }

    public String getLocationLink(double latitude, double longitude) {
        return "https://maps.google.com/?q=" + latitude + "," + longitude;
    }
} 