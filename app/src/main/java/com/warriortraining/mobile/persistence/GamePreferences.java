package com.warriortraining.mobile.persistence;

import android.content.Context;
import android.content.SharedPreferences;

public final class GamePreferences {

    private static final String PREFS = "warrior_training_prefs";
    private static final String KEY_BEST_SCORE = "best_score";
    private static final String KEY_SOUND = "sound_enabled";
    private static final String KEY_MUSIC = "music_enabled";

    private final SharedPreferences sharedPreferences;

    public GamePreferences(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public int bestScore() {
        return sharedPreferences.getInt(KEY_BEST_SCORE, 0);
    }

    public void updateBestScore(int newScore) {
        if (newScore > bestScore()) {
            sharedPreferences.edit().putInt(KEY_BEST_SCORE, newScore).apply();
        }
    }

    public boolean soundEnabled() {
        return sharedPreferences.getBoolean(KEY_SOUND, true);
    }

    public void setSoundEnabled(boolean enabled) {
        sharedPreferences.edit().putBoolean(KEY_SOUND, enabled).apply();
    }

    public boolean musicEnabled() {
        return sharedPreferences.getBoolean(KEY_MUSIC, true);
    }

    public void setMusicEnabled(boolean enabled) {
        sharedPreferences.edit().putBoolean(KEY_MUSIC, enabled).apply();
    }
}