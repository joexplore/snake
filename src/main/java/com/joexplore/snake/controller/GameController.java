package com.joexplore.snake.controller;

import com.joexplore.snake.Main;
import com.joexplore.snake.model.Difficulty;
import com.joexplore.snake.model.Direction;
import com.joexplore.snake.model.GameModel;
import com.joexplore.snake.model.GameState;
import com.joexplore.snake.util.HighscoreManager;
import com.joexplore.snake.util.SoundManager;
import com.joexplore.snake.view.GameRenderer;
import com.joexplore.snake.view.ScoreBoard;
import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;

public class GameController {

    // ── FXML Bindings ─────────────────────────────────────────────────────
    @FXML private Canvas gameCanvas;

    // HUD
    @FXML private Label scoreLabel;
    @FXML private Label highscoreLabel;
    @FXML private Label difficultyLabel;
    @FXML private Label speedLabel;
    @FXML private Label lengthLabel;

    // Overlays
    @FXML private PauseController pauseOverlayController;
    @FXML private GameOverController gameOverOverlayController;

    // ── Internal State ────────────────────────────────────────────────────
    private GameModel    gameModel;
    private GameRenderer renderer;
    private Difficulty   difficulty;
    private ScoreBoard   scoreBoard;

    // ── Game Loop ─────────────────────────────────────────────────────────
    private final AnimationTimer gameLoop = new AnimationTimer() {
        private long lastTickNs = 0;

        @Override
        public void handle(long now) {
            if (lastTickNs == 0) { lastTickNs = now; return; }

            long elapsedMs = (now - lastTickNs) / 1_000_000L;
            if (elapsedMs >= gameModel.getCurrentSpeedMs()) {
                lastTickNs = now;
                processGameTick();
            }
        }

        @Override
        public void start() {
            lastTickNs = 0;   // reset so first tick doesn't fire immediately
            super.start();
        }
    };

    // ── Lifecycle ─────────────────────────────────────────────────────────

    @FXML
    public void initialize() {
        scoreBoard = new ScoreBoard(scoreLabel, highscoreLabel, difficultyLabel, speedLabel, lengthLabel);
        pauseOverlayController.setCallbacks(this::onResume, this::onRestart, this::onMenu);
        gameOverOverlayController.setCallbacks(this::onRestart, this::onMenu);

        // Wire keyboard input as soon as this node is part of a scene
        gameCanvas.sceneProperty().addListener((obs, oldScene, newScene) -> {
            if (newScene != null) {
                newScene.setOnKeyPressed(e -> handleKey(e.getCode()));
            }
        });
    }

    /**
     * Called by {@link Main#showGame(Difficulty)} after the scene has been set.
     */
    public void startGame(Difficulty diff) {
        this.difficulty = diff;
        this.gameModel  = new GameModel(diff);
        this.renderer   = new GameRenderer(gameCanvas);

        pauseOverlayController.hide();
        gameOverOverlayController.hide();

        renderer.render(gameModel);
        updateHUD();
        gameLoop.start();
    }

    // ── Game Tick ─────────────────────────────────────────────────────────

    private void processGameTick() {
        GameModel.GameEvent event = gameModel.tick();
        renderer.render(gameModel);
        updateHUD();

        if (event == GameModel.GameEvent.COLLISION) {
            gameLoop.stop();
            HighscoreManager.saveIfHigher(difficulty, gameModel.getScore());
            SoundManager.playCollision();
            showGameOver();
        } else if (event == GameModel.GameEvent.FOOD_EATEN) {
            SoundManager.playEat();
        }
    }

    private void updateHUD() {
        scoreBoard.update(
                gameModel.getScore(),
                HighscoreManager.getHighscore(difficulty),
                difficulty.getDisplayName(),
                gameModel.getSpeedLevel(),
                gameModel.getSnake().getLength()
        );
    }

    private void showGameOver() {
        gameOverOverlayController.show(gameModel.getScore(), HighscoreManager.getHighscore(difficulty));
    }

    // ── Keyboard Handling ─────────────────────────────────────────────────

    private void handleKey(KeyCode code) {
        if (gameModel == null) {
            return;
        }
        switch (code) {
            case UP,    W -> gameModel.changeDirection(Direction.UP);
            case DOWN,  S -> gameModel.changeDirection(Direction.DOWN);
            case LEFT,  A -> gameModel.changeDirection(Direction.LEFT);
            case RIGHT, D -> gameModel.changeDirection(Direction.RIGHT);
            case P, ESCAPE -> togglePause();
        }
    }

    private void togglePause() {
        if (gameModel.getState() == GameState.RUNNING) {
            gameModel.setState(GameState.PAUSED);
            gameLoop.stop();
            pauseOverlayController.show();
        } else if (gameModel.getState() == GameState.PAUSED) {
            pauseOverlayController.hide();
            gameModel.setState(GameState.RUNNING);
            gameLoop.start();
        }
    }

    // ── Overlay Button Handlers ───────────────────────────────────────────

    @FXML
    private void onResume() {
        SoundManager.playClick();
        togglePause();
    }

    @FXML
    private void onRestart() {
        SoundManager.playClick();
        gameLoop.stop();
        pauseOverlayController.hide();
        gameOverOverlayController.hide();
        gameModel.reset();
        updateHUD();
        renderer.render(gameModel);
        gameLoop.start();
    }

    @FXML
    private void onMenu() {
        SoundManager.playClick();
        gameLoop.stop();
        try {
            Main.showMenu();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

