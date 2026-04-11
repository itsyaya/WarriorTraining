package com.warriortraining.mobile.ui;

import android.os.Bundle;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;
import com.warriortraining.mobile.R;
import com.warriortraining.mobile.persistence.GamePreferences;

public final class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        GamePreferences preferences = new GamePreferences(this);

        Switch soundSwitch = findViewById(R.id.switchSound);
        Switch musicSwitch = findViewById(R.id.switchMusic);

        soundSwitch.setChecked(preferences.soundEnabled());
        musicSwitch.setChecked(preferences.musicEnabled());

        soundSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> preferences.setSoundEnabled(isChecked));
        musicSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> preferences.setMusicEnabled(isChecked));
    }
}