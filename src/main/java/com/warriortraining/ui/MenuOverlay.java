package com.warriortraining.ui;

import com.warriortraining.engine.GameState;
import com.warriortraining.engine.GameWorld;
import java.util.Locale;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public final class MenuOverlay extends VBox {

    private final Label titleLabel;
    private final Label subtitleLabel;
    private final Label promptLabel;

    public MenuOverlay() {
        getStyleClass().add("menu-overlay");
        setAlignment(Pos.CENTER);
        setSpacing(12.0);
        setMaxWidth(520.0);
        setMouseTransparent(true);

        titleLabel = new Label();
        titleLabel.getStyleClass().add("menu-title");

        subtitleLabel = new Label();
        subtitleLabel.getStyleClass().add("menu-subtitle");
        subtitleLabel.setWrapText(true);
        subtitleLabel.setMaxWidth(440.0);
        subtitleLabel.setAlignment(Pos.CENTER);

        promptLabel = new Label();
        promptLabel.getStyleClass().add("menu-prompt");

        getChildren().addAll(titleLabel, subtitleLabel, promptLabel);
    }

    public void refresh(GameState gameState, GameWorld gameWorld) {
        switch (gameState) {
            case MENU -> {
                setVisible(true);
                titleLabel.setText("Warrior Training");
                subtitleLabel.setText("Switch seamlessly between blade and firearm, alternate between sprint and stealth, and survive escalating raider waves inside the arena.");
                promptLabel.setText("Press Enter to deploy");
            }
            case PAUSED -> {
                setVisible(true);
                titleLabel.setText("Paused");
                subtitleLabel.setText("Tactical hold. Review your loadout, then press Esc to resume or Enter to restart the run.");
                promptLabel.setText("Esc to resume");
            }
            case GAME_OVER -> {
                setVisible(true);
                titleLabel.setText("Run Over");
                subtitleLabel.setText(
                    String.format(
                        Locale.US,
                        "You held through wave %d, defeated %d raiders, and survived for %.1f seconds.",
                        gameWorld.getWave(),
                        gameWorld.getEnemiesDefeated(),
                        gameWorld.getElapsedTimeSeconds()
                    )
                );
                promptLabel.setText("Press Enter to redeploy");
            }
            case PLAYING -> setVisible(false);
        }
    }
}