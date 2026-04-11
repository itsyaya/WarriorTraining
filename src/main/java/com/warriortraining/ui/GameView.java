package com.warriortraining.ui;

import com.warriortraining.engine.GameController;
import com.warriortraining.input.InputConfig;
import com.warriortraining.input.InputState;
import java.util.Objects;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public final class GameView {

    private static final double INITIAL_WIDTH = 1280.0;
    private static final double INITIAL_HEIGHT = 720.0;

    private GameController gameController;

    public Scene createScene() {
        Canvas canvas = new Canvas(INITIAL_WIDTH, INITIAL_HEIGHT);
        HudPane hudPane = new HudPane();
        ControlsPane controlsPane = new ControlsPane();
        MenuOverlay menuOverlay = new MenuOverlay();
        InputConfig inputConfig = InputConfig.defaultConfig();
        InputState inputState = new InputState(inputConfig);

        StackPane root = new StackPane();
        root.getStyleClass().add("root-pane");

        BorderPane chromeLayer = new BorderPane();
        chromeLayer.setPadding(new Insets(18.0));
        chromeLayer.setMouseTransparent(true);

        HBox topBar = new HBox(hudPane);
        topBar.setAlignment(Pos.TOP_LEFT);
        HBox bottomBar = new HBox(controlsPane);
        bottomBar.setAlignment(Pos.BOTTOM_RIGHT);

        chromeLayer.setTop(topBar);
        chromeLayer.setBottom(bottomBar);

        root.getChildren().addAll(canvas, chromeLayer, menuOverlay);
        StackPane.setAlignment(menuOverlay, Pos.CENTER);

        canvas.widthProperty().bind(root.widthProperty());
        canvas.heightProperty().bind(root.heightProperty());

        Scene scene = new Scene(root, INITIAL_WIDTH, INITIAL_HEIGHT);
        scene.getStylesheets().add(
            Objects.requireNonNull(getClass().getResource("/assets/styles/game.css"), "Missing game stylesheet").toExternalForm()
        );

        scene.setOnKeyPressed(event -> inputState.handlePressed(event.getCode()));
        scene.setOnKeyReleased(event -> inputState.handleReleased(event.getCode()));

        gameController = new GameController(canvas, inputState, inputConfig, hudPane, controlsPane, menuOverlay);
        return scene;
    }

    public void start() {
        if (gameController != null) {
            gameController.start();
        }
    }

    public void stop() {
        if (gameController != null) {
            gameController.stop();
        }
    }
}