package com.warriortraining.mobile.ui;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import com.warriortraining.mobile.R;
import com.warriortraining.mobile.game.GameSurfaceView;
import com.warriortraining.mobile.persistence.GamePreferences;

public final class GameActivity extends AppCompatActivity {

    private GameSurfaceView gameView;
    private GamePreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        preferences = new GamePreferences(this);
        gameView = findViewById(R.id.gameView);
        gameView.initialize(preferences);

        ImageButton pauseButton = findViewById(R.id.buttonPause);
        pauseButton.setOnClickListener(v -> openPauseDialog());
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (gameView != null) {
            gameView.pauseGame();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (gameView != null) {
            gameView.resumeGame();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (gameView != null) {
            gameView.releaseAudio();
        }
    }

    private void openPauseDialog() {
        if (gameView == null) {
            return;
        }
        gameView.pauseGame();
        new AlertDialog.Builder(this)
            .setTitle(R.string.pause_title)
            .setMessage(getString(R.string.pause_message, gameView.currentKills(), preferences.bestScore()))
            .setPositiveButton(R.string.resume, (dialog, which) -> gameView.resumeGame())
            .setNeutralButton(R.string.restart_run, (dialog, which) -> {
                gameView.restartGame();
                gameView.resumeGame();
            })
            .setNegativeButton(R.string.main_menu, (dialog, which) -> {
                startActivity(new Intent(this, MainMenuActivity.class));
                finish();
            })
            .setOnCancelListener(dialog -> gameView.resumeGame())
            .show();
    }
}