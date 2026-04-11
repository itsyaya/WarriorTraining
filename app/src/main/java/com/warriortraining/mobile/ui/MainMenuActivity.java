package com.warriortraining.mobile.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;
import com.warriortraining.mobile.R;
import com.warriortraining.mobile.persistence.GamePreferences;

public final class MainMenuActivity extends AppCompatActivity {

    private GamePreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen.installSplashScreen(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_menu);

        preferences = new GamePreferences(this);
        TextView bestScore = findViewById(R.id.textBestScore);
        bestScore.setText(getString(R.string.best_score, preferences.bestScore()));

        Button playButton = findViewById(R.id.buttonPlay);
        Button settingsButton = findViewById(R.id.buttonSettings);
        Button exitButton = findViewById(R.id.buttonExit);

        playButton.setOnClickListener(view -> startActivity(new Intent(this, GameActivity.class)));
        settingsButton.setOnClickListener(view -> startActivity(new Intent(this, SettingsActivity.class)));
        exitButton.setOnClickListener(view -> finishAffinity());
    }

    @Override
    protected void onResume() {
        super.onResume();
        TextView bestScore = findViewById(R.id.textBestScore);
        bestScore.setText(getString(R.string.best_score, preferences.bestScore()));
    }
}