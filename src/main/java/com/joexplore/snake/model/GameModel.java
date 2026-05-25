package com.joexplore.snake.model;

import java.util.List;
import java.util.Random;

public class GameModel {

    public static final int COLS      = 30;
    public static final int ROWS      = 24;

    public enum GameEvent { TICK, FOOD_EATEN, COLLISION }

    private Snake      snake;
    private Point      food;
    private int        score;
    private long       currentSpeedMs;
    private GameState  state;
    private final Difficulty difficulty;
    private final Random     random = new Random();

    public GameModel(Difficulty difficulty) {
        this.difficulty = difficulty;
        reset();
    }

    // ------------------------------------------------------------------ reset

    public void reset() {
        snake          = new Snake(COLS / 2, ROWS / 2);
        score          = 0;
        currentSpeedMs = difficulty.getInitialSpeedMs();
        state          = GameState.RUNNING;
        spawnFood();
    }

    // ------------------------------------------------------------------- tick

    public GameEvent tick() {
        if (state != GameState.RUNNING) return GameEvent.TICK;

        // Compute tentative next head position
        Point tentative = snake.getHead().translate(snake.peekNextDirection());
        Point newHead;

        if (difficulty.isWallCollision()) {
            if (tentative.x() < 0 || tentative.x() >= COLS
                    || tentative.y() < 0 || tentative.y() >= ROWS) {
                state = GameState.GAME_OVER;
                return GameEvent.COLLISION;
            }
            newHead = tentative;
        } else {
            // Wrap around
            newHead = new Point(
                    ((tentative.x() % COLS) + COLS) % COLS,
                    ((tentative.y() % ROWS) + ROWS) % ROWS
            );
        }

        // Self-collision check: compare against all segments except the tail
        // (tail will move away). Body is ordered head → tail.
        List<Point> body = snake.getBody();
        for (int i = 0; i < body.size() - 1; i++) {
            if (body.get(i).equals(newHead)) {
                state = GameState.GAME_OVER;
                return GameEvent.COLLISION;
            }
        }

        boolean eatsFood = newHead.equals(food);

        // Move: add new head, remove old tail
        Point removed = snake.moveTo(newHead);

        if (eatsFood) {
            // Re-add tail so the snake grows by one segment
            snake.addTailSegment(removed);
            score         += 10 * speedBonus();
            currentSpeedMs = Math.max(50, currentSpeedMs - difficulty.getSpeedIncreasePerFood());
            spawnFood();
            return GameEvent.FOOD_EATEN;
        }

        return GameEvent.TICK;
    }

    // ---------------------------------------------------------- helper methods

    private int speedBonus() {
        // More points the faster the snake goes
        long diff = difficulty.getInitialSpeedMs() - currentSpeedMs;
        return 1 + (int)(diff / 20);
    }

    private void spawnFood() {
        Point p;
        do {
            p = new Point(random.nextInt(COLS), random.nextInt(ROWS));
        } while (snake.contains(p));
        food = p;
    }

    // ------------------------------------------------------------ direction / pause

    public void changeDirection(Direction dir) {
        snake.setNextDirection(dir);
    }

    // ----------------------------------------------------------------- getters

    public Snake      getSnake()           { return snake; }
    public Point      getFood()            { return food; }
    public int        getScore()           { return score; }
    public long       getCurrentSpeedMs()  { return currentSpeedMs; }
    public GameState  getState()           { return state; }
    public Difficulty getDifficulty()      { return difficulty; }

    public void setState(GameState state) {
        this.state = state;
    }

    public int getSpeedLevel() {
        long diff = difficulty.getInitialSpeedMs() - currentSpeedMs;
        return Math.max(1, (int)(diff / difficulty.getSpeedIncreasePerFood()) + 1);
    }
}

