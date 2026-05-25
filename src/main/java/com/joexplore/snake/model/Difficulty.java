package com.joexplore.snake.model;

public enum Difficulty {

    EASY  ("Einfach", 200, false, 2),
    MEDIUM("Mittel",  130, true,  4),
    HARD  ("Schwer",   75, true,  7);

    private final String displayName;
    private final int    initialSpeedMs;
    private final boolean wallCollision;
    private final int    speedIncreasePerFood; // ms removed per eaten food (min 50)

    Difficulty(String displayName, int initialSpeedMs, boolean wallCollision, int speedIncreasePerFood) {
        this.displayName          = displayName;
        this.initialSpeedMs       = initialSpeedMs;
        this.wallCollision        = wallCollision;
        this.speedIncreasePerFood = speedIncreasePerFood;
    }

    public String  getDisplayName()          { return displayName; }
    public int     getInitialSpeedMs()        { return initialSpeedMs; }
    public boolean isWallCollision()          { return wallCollision; }
    public int     getSpeedIncreasePerFood()  { return speedIncreasePerFood; }
}

