package com.example.utu_project;

import android.content.Intent;
import android.media.MediaPlayer;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class FakeCallActivity extends AppCompatActivity {

    private MediaPlayer ringtonePlayer;
    private TextView callerNameTextView;
    private TextView callerNumberTextView;
    private ImageButton acceptButton;
    private ImageButton declineButton;
    private Handler handler;
    private Runnable stopRingtone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Make this activity appear like a real incoming call
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED |
                WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD |
                WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON |
                WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON);
        
        setContentView(R.layout.activity_fake_call);

        initializeViews();
        setupFakeCall();
        playRingtone();
        setupAutoStop();
    }

    private void initializeViews() {
        callerNameTextView = findViewById(R.id.callerNameTextView);
        callerNumberTextView = findViewById(R.id.callerNumberTextView);
        acceptButton = findViewById(R.id.acceptButton);
        declineButton = findViewById(R.id.declineButton);

        acceptButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                acceptCall();
            }
        });

        declineButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                declineCall();
            }
        });
    }

    private void setupFakeCall() {
        // Get caller info from intent or use default
        String callerName = getIntent().getStringExtra("caller_name");
        String callerNumber = getIntent().getStringExtra("caller_number");

        if (callerName == null) callerName = "Mom";
        if (callerNumber == null) callerNumber = "+91 98765 43210";

        callerNameTextView.setText(callerName);
        callerNumberTextView.setText(callerNumber);
    }

    private void playRingtone() {
        try {
            Uri ringtoneUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_RINGTONE);
            ringtonePlayer = MediaPlayer.create(this, ringtoneUri);
            ringtonePlayer.setLooping(true);
            ringtonePlayer.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setupAutoStop() {
        handler = new Handler();
        stopRingtone = new Runnable() {
            @Override
            public void run() {
                // Auto stop ringtone after 30 seconds
                declineCall();
            }
        };
        handler.postDelayed(stopRingtone, 30000); // 30 seconds
    }

    private void acceptCall() {
        stopRingtoneAndFinish();
        // Start fake conversation activity
        Intent intent = new Intent(this, FakeConversationActivity.class);
        startActivity(intent);
    }

    private void declineCall() {
        stopRingtoneAndFinish();
    }

    private void stopRingtoneAndFinish() {
        if (ringtonePlayer != null) {
            ringtonePlayer.stop();
            ringtonePlayer.release();
            ringtonePlayer = null;
        }
        if (handler != null && stopRingtone != null) {
            handler.removeCallbacks(stopRingtone);
        }
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopRingtoneAndFinish();
    }

    @Override
    public void onBackPressed() {
        // Prevent back button from closing fake call
        // This makes it more realistic
    }
} 