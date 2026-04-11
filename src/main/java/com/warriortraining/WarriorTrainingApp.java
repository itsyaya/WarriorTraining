package com.warriortraining;

import com.warriortraining.ui.GameView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public final class WarriorTrainingApp extends Application {

    private GameView gameView;

    @Override
    public void start(Stage stage) {
        gameView = new GameView();
        Scene scene = gameView.createScene();

        stage.setTitle("Warrior Training");
        stage.setMinWidth(1024);
        stage.setMinHeight(640);
        stage.setScene(scene);
        stage.show();

        gameView.start();
    }

    @Override
    public void stop() {
        if (gameView != null) {
            gameView.stop();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}