package com.example.utu_project;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.os.Build;

public class SoundManager {
    private ToneGenerator toneGenerator;
    private AudioManager audioManager;
    private Context context;

    public SoundManager(Context context) {
        this.context = context;
        this.audioManager = (AudioManager) context.getSystemService(Context.AUDIO_SERVICE);
        initializeToneGenerator();
    }

    private void initializeToneGenerator() {
        try {
            // Set maximum volume for emergency
            int maxVolume = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC);
            audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, maxVolume, 0);
            
            // Create tone generator with maximum volume
            toneGenerator = new ToneGenerator(AudioManager.STREAM_MUSIC, 100);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void playSOSBeep() {
        if (toneGenerator != null) {
            try {
                // Play a sequence of beeps to create SOS pattern
                // S = short beep, O = long beep
                // SOS pattern: ... --- ...
                
                // First S (3 short beeps)
                toneGenerator.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 200);
                Thread.sleep(250);
                toneGenerator.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 200);
                Thread.sleep(250);
                toneGenerator.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 200);
                Thread.sleep(300);
                
                // O (3 long beeps)
                toneGenerator.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 600);
                Thread.sleep(650);
                toneGenerator.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 600);
                Thread.sleep(650);
                toneGenerator.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 600);
                Thread.sleep(300);
                
                // Second S (3 short beeps)
                toneGenerator.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 200);
                Thread.sleep(250);
                toneGenerator.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 200);
                Thread.sleep(250);
                toneGenerator.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 200);
                
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void playEmergencyBeep() {
        if (toneGenerator != null) {
            try {
                // Play continuous emergency beeps
                for (int i = 0; i < 5; i++) {
                    toneGenerator.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 500);
                    Thread.sleep(600);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void setMaxVolume() {
        try {
            // Set all audio streams to maximum volume for emergency
            int maxMusicVolume = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC);
            int maxAlarmVolume = audioManager.getStreamMaxVolume(AudioManager.STREAM_ALARM);
            int maxNotificationVolume = audioManager.getStreamMaxVolume(AudioManager.STREAM_NOTIFICATION);
            
            audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, maxMusicVolume, 0);
            audioManager.setStreamVolume(AudioManager.STREAM_ALARM, maxAlarmVolume, 0);
            audioManager.setStreamVolume(AudioManager.STREAM_NOTIFICATION, maxNotificationVolume, 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void release() {
        if (toneGenerator != null) {
            toneGenerator.release();
            toneGenerator = null;
        }
    }
} 