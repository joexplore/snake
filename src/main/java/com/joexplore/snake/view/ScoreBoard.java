package com.joexplore.snake.view;

import javafx.scene.control.Label;

/**
 * Small helper to keep HUD updates in one place.
 */
public class ScoreBoard {

    private final Label scoreLabel;
    private final Label highscoreLabel;
    private final Label difficultyLabel;
    private final Label speedLabel;
    private final Label lengthLabel;

    public ScoreBoard(Label scoreLabel,
                      Label highscoreLabel,
                      Label difficultyLabel,
                      Label speedLabel,
                      Label lengthLabel) {
        this.scoreLabel = scoreLabel;
        this.highscoreLabel = highscoreLabel;
        this.difficultyLabel = difficultyLabel;
        this.speedLabel = speedLabel;
        this.lengthLabel = lengthLabel;
    }

    public void update(int score, int highscore, String difficulty, int speedLevel, int length) {
        scoreLabel.setText(String.valueOf(score));
        highscoreLabel.setText(String.valueOf(highscore));
        difficultyLabel.setText(difficulty);
        speedLabel.setText(String.valueOf(speedLevel));
        lengthLabel.setText(String.valueOf(length));
    }
}

