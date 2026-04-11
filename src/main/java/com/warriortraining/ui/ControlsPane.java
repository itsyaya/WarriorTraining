package com.warriortraining.ui;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public final class ControlsPane extends VBox {

    private final Label controlsText;

    public ControlsPane() {
        getStyleClass().add("panel-card");
        setSpacing(8.0);
        setAlignment(Pos.TOP_LEFT);
        setMaxWidth(290.0);

        Label title = new Label("Field Manual");
        title.getStyleClass().add("panel-title");

        controlsText = new Label();
        controlsText.getStyleClass().add("panel-body");
        controlsText.setWrapText(true);

        getChildren().addAll(title, controlsText);
    }

    public void setControlsText(String text) {
        controlsText.setText(text);
    }
}