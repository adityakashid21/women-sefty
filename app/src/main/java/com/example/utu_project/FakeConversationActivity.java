package com.example.utu_project;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class FakeConversationActivity extends AppCompatActivity {

    private TextView callerNameTextView;
    private TextView callDurationTextView;
    private ImageButton endCallButton;
    private ImageButton muteButton;
    private ImageButton speakerButton;
    private Handler handler;
    private Runnable updateDuration;
    private long callStartTime;
    private boolean isMuted = false;
    private boolean isSpeakerOn = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Keep screen on during fake call
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        
        setContentView(R.layout.activity_fake_conversation);

        initializeViews();
        setupFakeConversation();
        startCallTimer();
    }

    private void initializeViews() {
        callerNameTextView = findViewById(R.id.callerNameTextView);
        callDurationTextView = findViewById(R.id.callDurationTextView);
        endCallButton = findViewById(R.id.endCallButton);
        muteButton = findViewById(R.id.muteButton);
        speakerButton = findViewById(R.id.speakerButton);

        endCallButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                endCall();
            }
        });

        muteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleMute();
            }
        });

        speakerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleSpeaker();
            }
        });
    }

    private void setupFakeConversation() {
        callerNameTextView.setText("Mom");
        callStartTime = System.currentTimeMillis();
    }

    private void startCallTimer() {
        handler = new Handler();
        updateDuration = new Runnable() {
            @Override
            public void run() {
                updateCallDuration();
                handler.postDelayed(this, 1000); // Update every second
            }
        };
        handler.post(updateDuration);
    }

    private void updateCallDuration() {
        long duration = System.currentTimeMillis() - callStartTime;
        int seconds = (int) (duration / 1000) % 60;
        int minutes = (int) (duration / (1000 * 60)) % 60;
        
        String formattedTime = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);
        callDurationTextView.setText(formattedTime);
    }

    private void toggleMute() {
        isMuted = !isMuted;
        if (isMuted) {
            muteButton.setImageResource(R.drawable.ic_mic_off);
        } else {
            muteButton.setImageResource(R.drawable.ic_mic_on);
        }
    }

    private void toggleSpeaker() {
        isSpeakerOn = !isSpeakerOn;
        if (isSpeakerOn) {
            speakerButton.setImageResource(R.drawable.ic_speaker_on);
        } else {
            speakerButton.setImageResource(R.drawable.ic_speaker_off);
        }
    }

    private void endCall() {
        if (handler != null && updateDuration != null) {
            handler.removeCallbacks(updateDuration);
        }
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (handler != null && updateDuration != null) {
            handler.removeCallbacks(updateDuration);
        }
    }

    @Override
    public void onBackPressed() {
        // Don't allow back button during fake call
        // Makes it more realistic
    }
} 