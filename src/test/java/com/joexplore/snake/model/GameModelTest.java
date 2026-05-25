package com.joexplore.snake.model;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameModelTest {

    @Test
    void moveWithoutFoodKeepsLength() {
        GameModel model = new GameModel(Difficulty.MEDIUM);
        int initialLength = model.getSnake().getLength();

        model.tick();

        assertEquals(initialLength, model.getSnake().getLength());
    }

    @Test
    void eatingFoodIncreasesLengthAndScore() throws Exception {
        GameModel model = new GameModel(Difficulty.MEDIUM);
        Point head = model.getSnake().getHead();
        Point foodAhead = head.translate(Direction.RIGHT);

        setFood(model, foodAhead);
        int scoreBefore = model.getScore();
        int lengthBefore = model.getSnake().getLength();

        GameModel.GameEvent event = model.tick();

        assertEquals(GameModel.GameEvent.FOOD_EATEN, event);
        assertTrue(model.getScore() > scoreBefore);
        assertEquals(lengthBefore + 1, model.getSnake().getLength());
    }

    @Test
    void easyDifficultyWrapsAtBorders() throws Exception {
        GameModel model = new GameModel(Difficulty.EASY);
        setSnake(model, new Snake(GameModel.COLS - 3, 5));

        model.changeDirection(Direction.RIGHT);
        model.tick();
        model.tick();
        model.tick();

        assertTrue(model.getSnake().getHead().x() >= 0);
        assertEquals(GameState.RUNNING, model.getState());
    }

    private static void setFood(GameModel model, Point food) throws Exception {
        Field field = GameModel.class.getDeclaredField("food");
        field.setAccessible(true);
        field.set(model, food);
    }

    private static void setSnake(GameModel model, Snake snake) throws Exception {
        Field field = GameModel.class.getDeclaredField("snake");
        field.setAccessible(true);
        field.set(model, snake);
    }
}

