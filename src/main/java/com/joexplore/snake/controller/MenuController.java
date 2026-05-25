package com.joexplore.snake.controller;

import com.joexplore.snake.Main;
import com.joexplore.snake.model.Difficulty;
import com.joexplore.snake.util.HighscoreManager;
import com.joexplore.snake.util.SoundManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;

import java.util.List;

public class MenuController {

    @FXML private ToggleButton easyBtn;
    @FXML private ToggleButton mediumBtn;
    @FXML private ToggleButton hardBtn;
    @FXML private ToggleGroup  difficultyGroup;

    // Highscore panel
    @FXML private VBox  highscorePanel;
    @FXML private Label easyScoreLabel;
    @FXML private Label mediumScoreLabel;
    @FXML private Label hardScoreLabel;

    @FXML
    public void initialize() {
        mediumBtn.setSelected(true);
    }

    // ---------------------------------------------------------------- actions

    @FXML
    private void onPlay() {
        SoundManager.playClick();
        Difficulty diff = selectedDifficulty();
        try {
            Main.showGame(diff);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void onHighscores() {
        SoundManager.playClick();
        easyScoreLabel.setText("Einfach : " + formatTopFive(Difficulty.EASY));
        mediumScoreLabel.setText("Mittel  : " + formatTopFive(Difficulty.MEDIUM));
        hardScoreLabel.setText("Schwer  : " + formatTopFive(Difficulty.HARD));
        highscorePanel.setVisible(true);
        highscorePanel.setManaged(true);
    }

    @FXML
    private void onHighscoresBack() {
        SoundManager.playClick();
        highscorePanel.setVisible(false);
        highscorePanel.setManaged(false);
    }

    @FXML
    private void onExit() {
        SoundManager.playClick();
        javafx.application.Platform.exit();
    }

    // --------------------------------------------------------------- helpers

    private Difficulty selectedDifficulty() {
        if (easyBtn.isSelected()) return Difficulty.EASY;
        if (hardBtn.isSelected()) return Difficulty.HARD;
        return Difficulty.MEDIUM;
    }

    private String formatTopFive(Difficulty difficulty) {
        List<Integer> scores = HighscoreManager.getTopScores(difficulty);
        if (scores.isEmpty()) {
            return "keine Eintraege";
        }
        return scores.stream().map(String::valueOf).reduce((a, b) -> a + ", " + b).orElse("0");
    }
}

