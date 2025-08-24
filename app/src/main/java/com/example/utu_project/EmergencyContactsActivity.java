package com.example.utu_project;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.List;

public class EmergencyContactsActivity extends AppCompatActivity {

    private EditText nameEditText;
    private EditText phoneEditText;
    private Button addContactButton;
    private ListView contactsListView;
    private List<EmergencyContact> contactsList;
    private EmergencyContactsAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency_contacts);

        try {
            // Initialize views
            nameEditText = findViewById(R.id.nameEditText);
            phoneEditText = findViewById(R.id.phoneEditText);
            addContactButton = findViewById(R.id.addContactButton);
            contactsListView = findViewById(R.id.contactsListView);
            
            // Set up back button
            ImageButton backButton = findViewById(R.id.backButton);
            backButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });

            // Initialize contacts list
            contactsList = new ArrayList<>();
            adapter = new EmergencyContactsAdapter(this, contactsList);
            contactsListView.setAdapter(adapter);

            // Add some default contacts
            addDefaultContacts();

            // Set click listeners
            addContactButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    addContact();
                }
            });

            // Request permissions
            requestPermissions();
        } catch (Exception e) {
            Toast.makeText(this, "Error initializing Emergency Contacts: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void addDefaultContacts() {
        contactsList.add(new EmergencyContact("Police", "100"));
        contactsList.add(new EmergencyContact("Ambulance", "108"));
        contactsList.add(new EmergencyContact("Women Helpline", "1091"));
        adapter.notifyDataSetChanged();
    }

    private void addContact() {
        String name = nameEditText.getText().toString().trim();
        String phone = phoneEditText.getText().toString().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Please enter both name and phone number", Toast.LENGTH_SHORT).show();
            return;
        }

        EmergencyContact contact = new EmergencyContact(name, phone);
        contactsList.add(contact);
        adapter.notifyDataSetChanged();

        // Clear input fields
        nameEditText.setText("");
        phoneEditText.setText("");

        Toast.makeText(this, "Contact added successfully", Toast.LENGTH_SHORT).show();
    }

    private void requestPermissions() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, 
                new String[]{Manifest.permission.CALL_PHONE}, 
                123);
        }
    }

    public void callContact(String phoneNumber) {
        Intent callIntent = new Intent(Intent.ACTION_CALL);
        callIntent.setData(Uri.parse("tel:" + phoneNumber));
        
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) == PackageManager.PERMISSION_GRANTED) {
            startActivity(callIntent);
        } else {
            Toast.makeText(this, "Permission needed to make calls", Toast.LENGTH_SHORT).show();
        }
    }

    public void removeContact(int position) {
        contactsList.remove(position);
        adapter.notifyDataSetChanged();
        Toast.makeText(this, "Contact removed", Toast.LENGTH_SHORT).show();
    }
} 