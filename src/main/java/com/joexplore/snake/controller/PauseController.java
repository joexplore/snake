package com.joexplore.snake.controller;

import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class PauseController {

    @FXML
    private VBox root;

    private Runnable onResume;
    private Runnable onRestart;
    private Runnable onMenu;

    public void setCallbacks(Runnable onResume, Runnable onRestart, Runnable onMenu) {
        this.onResume = onResume;
        this.onRestart = onRestart;
        this.onMenu = onMenu;
    }

    public void show() {
        root.setVisible(true);
        root.setManaged(true);
    }

    public void hide() {
        root.setVisible(false);
        root.setManaged(false);
    }

    @FXML
    private void onResumeClicked() {
        if (onResume != null) {
            onResume.run();
        }
    }

    @FXML
    private void onRestartClicked() {
        if (onRestart != null) {
            onRestart.run();
        }
    }

    @FXML
    private void onMenuClicked() {
        if (onMenu != null) {
            onMenu.run();
        }
    }
}

