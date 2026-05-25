package com.joexplore.snake.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class GameOverController {

    @FXML
    private VBox root;

    @FXML
    private Label finalScoreLabel;

    @FXML
    private Label finalHighscoreLabel;

    private Runnable onRestart;
    private Runnable onMenu;

    public void setCallbacks(Runnable onRestart, Runnable onMenu) {
        this.onRestart = onRestart;
        this.onMenu = onMenu;
    }

    public void show(int score, int highscore) {
        finalScoreLabel.setText("Score : " + score);
        finalHighscoreLabel.setText("Best  : " + highscore);
        root.setVisible(true);
        root.setManaged(true);
    }

    public void hide() {
        root.setVisible(false);
        root.setManaged(false);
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

