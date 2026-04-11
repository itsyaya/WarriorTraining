package com.warriortraining.ui;

import com.warriortraining.engine.GameState;
import com.warriortraining.engine.GameWorld;
import java.util.Locale;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;

public final class HudPane extends VBox {

    private final Label titleLabel;
    private final ProgressBar healthBar;
    private final Label healthLabel;
    private final Label modeLabel;
    private final Label progressLabel;
    private final Label stateLabel;

    public HudPane() {
        getStyleClass().add("panel-card");
        setSpacing(10.0);
        setAlignment(Pos.TOP_LEFT);
        setMaxWidth(280.0);

        titleLabel = new Label("Warrior Status");
        titleLabel.getStyleClass().add("panel-title");

        healthBar = new ProgressBar(1.0);
        healthBar.getStyleClass().add("health-bar");
        healthBar.setPrefWidth(240.0);

        healthLabel = createBodyLabel();
        modeLabel = createBodyLabel();
        progressLabel = createBodyLabel();
        stateLabel = createBodyLabel();

        getChildren().addAll(titleLabel, healthBar, healthLabel, modeLabel, progressLabel, stateLabel);
    }

    public void refresh(GameState gameState, GameWorld gameWorld) {
        healthBar.setProgress(gameWorld.getPlayer().getHealthRatio());
        healthLabel.setText(String.format(Locale.US, "Health  %.0f / %.0f", gameWorld.getPlayer().getHealth(), gameWorld.getPlayer().getMaxHealth()));
        modeLabel.setText(
            "Loadout  "
                + gameWorld.getPlayer().getAttackStrategy().displayName()
                + " / "
                + gameWorld.getPlayer().getMovementStrategy().displayName()
        );
        progressLabel.setText(
            String.format(
                Locale.US,
                "Wave %d   Defeated %d   Time %.1fs",
                gameWorld.getWave(),
                gameWorld.getEnemiesDefeated(),
                gameWorld.getElapsedTimeSeconds()
            )
        );
        stateLabel.setText(switch (gameState) {
            case MENU -> "State   Awaiting deployment";
            case PLAYING -> "State   Arena live";
            case PAUSED -> "State   Tactical pause";
            case GAME_OVER -> "State   Fallen in combat";
        });
    }

    private Label createBodyLabel() {
        Label label = new Label();
        label.getStyleClass().add("panel-body");
        return label;
    }
}