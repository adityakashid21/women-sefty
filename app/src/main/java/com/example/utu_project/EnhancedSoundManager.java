package com.example.utu_project;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.ToneGenerator;
import android.util.Log;

public class EnhancedSoundManager {
    private ToneGenerator toneGenerator;
    private MediaPlayer mediaPlayer;
    private AudioManager audioManager;
    private Context context;

    public EnhancedSoundManager(Context context) {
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
            new Thread(() -> {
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
            }).start();
        }
    }

    public void playCustomSOSSound() {
        try {
            // Release previous media player if exists
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }

            // Create new media player
            mediaPlayer = new MediaPlayer();
            
            // Set audio stream type for maximum volume
            mediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
            
            // Set volume to maximum
            mediaPlayer.setVolume(1.0f, 1.0f);
            
            // Try to load custom SOS sound file
            // You can add your audio file to res/raw folder and name it 'sos_beep.mp3' or 'sos_beep.wav'
            try {
                // Check if the resource exists
                int resourceId = context.getResources().getIdentifier("sos_beep", "raw", context.getPackageName());
                if (resourceId != 0) {
                    android.content.res.AssetFileDescriptor afd = context.getResources().openRawResourceFd(resourceId);
                    if (afd != null) {
                        mediaPlayer.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getLength());
                        afd.close();
                    }
                    mediaPlayer.prepare();
                    mediaPlayer.start();
                    
                    // Play the sound 3 times for SOS pattern
                    mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                        private int playCount = 0;
                        @Override
                        public void onCompletion(MediaPlayer mp) {
                            playCount++;
                            if (playCount < 3) {
                                mp.start();
                            }
                        }
                    });
                } else {
                    throw new Exception("Resource not found");
                }
                
            } catch (Exception e) {
                Log.d("SoundManager", "Custom audio file not found or failed to load, using built-in beep");
                // If custom file not found, fall back to built-in beep
                playSOSBeep();
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            // Fall back to built-in beep
            playSOSBeep();
        }
    }

    public void playEmergencyBeep() {
        if (toneGenerator != null) {
            new Thread(() -> {
                try {
                    // Play continuous emergency beeps
                    for (int i = 0; i < 5; i++) {
                        toneGenerator.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 500);
                        Thread.sleep(600);
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();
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
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
} 