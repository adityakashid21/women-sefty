package com.example.utu_project;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SafetyTipsActivity extends AppCompatActivity {

    private ScrollView scrollView;
    private TextView tipsTextView;
    private ImageButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_safety_tips);

        try {
            // Initialize views
            scrollView = findViewById(R.id.scrollView);
            tipsTextView = findViewById(R.id.tipsTextView);
            backButton = findViewById(R.id.backButton);

            // Set up back button
            backButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });

            // Set safety tips content
            setSafetyTips();
        } catch (Exception e) {
            Toast.makeText(this, "Error initializing Safety Tips: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void setSafetyTips() {
        String tips = "🛡️ WOMEN SAFETY TIPS 🛡️\n\n" +
                "🚨 EMERGENCY SITUATIONS:\n" +
                "• Stay calm and assess the situation\n" +
                "• Use your SOS button immediately\n" +
                "• Call emergency numbers (100, 108, 1091)\n" +
                "• Make noise to attract attention\n" +
                "• Run to a crowded area if possible\n\n" +
                
                "🚶‍♀️ WALKING SAFETY:\n" +
                "• Stay alert and aware of surroundings\n" +
                "• Walk confidently with purpose\n" +
                "• Avoid isolated areas, especially at night\n" +
                "• Keep your phone charged and accessible\n" +
                "• Share your location with trusted contacts\n\n" +
                
                "🚗 TRANSPORTATION SAFETY:\n" +
                "• Use trusted taxi services or ride-sharing apps\n" +
                "• Share trip details with friends/family\n" +
                "• Sit in the back seat when possible\n" +
                "• Trust your instincts - if something feels wrong, leave\n" +
                "• Keep emergency contacts on speed dial\n\n" +
                
                "🏠 HOME SAFETY:\n" +
                "• Keep doors and windows locked\n" +
                "• Don't open doors to strangers\n" +
                "• Have emergency numbers posted\n" +
                "• Install security systems if possible\n" +
                "• Keep a phone in your bedroom\n\n" +
                
                "📱 DIGITAL SAFETY:\n" +
                "• Be careful with personal information online\n" +
                "• Don't share location on social media\n" +
                "• Use strong passwords\n" +
                "• Be cautious with dating apps\n" +
                "• Block and report harassment\n\n" +
                
                "💪 SELF-DEFENSE:\n" +
                "• Consider taking self-defense classes\n" +
                "• Carry a personal alarm or whistle\n" +
                "• Learn basic self-defense moves\n" +
                "• Trust your gut feelings\n" +
                "• Remember: Your safety comes first!\n\n" +
                
                "📞 IMPORTANT NUMBERS:\n" +
                "• Police: 100\n" +
                "• Ambulance: 108\n" +
                "• Women Helpline: 1091\n" +
                "• Domestic Violence: 181\n" +
                "• Child Helpline: 1098\n\n" +
                
                "Remember: You are strong, you are capable, and you deserve to feel safe! 💪✨";

        tipsTextView.setText(tips);
    }
} 