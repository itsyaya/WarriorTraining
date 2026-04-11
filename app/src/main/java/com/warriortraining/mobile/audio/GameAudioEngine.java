package com.warriortraining.mobile.audio;

import android.media.AudioManager;
import android.media.ToneGenerator;
import com.warriortraining.mobile.persistence.GamePreferences;
import java.util.concurrent.atomic.AtomicBoolean;

public final class GameAudioEngine {

    private final ToneGenerator toneGenerator = new ToneGenerator(AudioManager.STREAM_MUSIC, 70);
    private final AtomicBoolean musicPulseRunning = new AtomicBoolean(false);
    private Thread musicThread;
    private GamePreferences preferences;

    public void bindPreferences(GamePreferences preferences) {
        this.preferences = preferences;
    }

    public void playAttack() {
        if (preferences == null || !preferences.soundEnabled()) {
            return;
        }
        toneGenerator.startTone(ToneGenerator.TONE_PROP_BEEP2, 80);
    }

    public void playHit() {
        if (preferences == null || !preferences.soundEnabled()) {
            return;
        }
        toneGenerator.startTone(ToneGenerator.TONE_PROP_NACK, 70);
    }

    public void playUi() {
        if (preferences == null || !preferences.soundEnabled()) {
            return;
        }
        toneGenerator.startTone(ToneGenerator.TONE_PROP_ACK, 55);
    }

    public void resumeMusic() {
        if (preferences == null || !preferences.musicEnabled() || musicPulseRunning.get()) {
            return;
        }
        musicPulseRunning.set(true);
        musicThread = new Thread(() -> {
            while (musicPulseRunning.get()) {
                if (preferences.musicEnabled()) {
                    toneGenerator.startTone(ToneGenerator.TONE_DTMF_1, 110);
                }
                try {
                    Thread.sleep(2400L);
                } catch (InterruptedException ignored) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "music-pulse-thread");
        musicThread.start();
    }

    public void pauseMusic() {
        musicPulseRunning.set(false);
        if (musicThread != null) {
            musicThread.interrupt();
            musicThread = null;
        }
    }

    public void release() {
        pauseMusic();
        toneGenerator.release();
    }
}