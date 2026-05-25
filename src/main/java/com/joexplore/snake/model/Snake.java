package com.joexplore.snake.model;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class Snake {

    private final Deque<Point> body          = new ArrayDeque<>();
    private Direction          currentDir    = Direction.RIGHT;
    private Direction          nextDir       = Direction.RIGHT;

    public Snake(int startX, int startY) {
        // Start with a 3-segment body, head at startX
        body.addFirst(new Point(startX,     startY));
        body.addFirst(new Point(startX + 1, startY));
        body.addFirst(new Point(startX + 2, startY));
    }

    /** Queue a direction change – opposite directions are ignored. */
    public void setNextDirection(Direction dir) {
        if (!currentDir.isOpposite(dir)) {
            nextDir = dir;
        }
    }

    /** Returns the queued direction without applying it. */
    public Direction peekNextDirection() {
        return nextDir;
    }

    public Direction getDirection() {
        return currentDir;
    }

    /**
     * Moves the head to {@code newHead} and removes the tail.
     * Returns the removed tail segment so the caller can decide
     * whether to put it back (= grow).
     */
    public Point moveTo(Point newHead) {
        currentDir = nextDir;
        body.addFirst(newHead);
        return body.removeLast();
    }

    /** Re-adds a tail segment (used when the snake eats food). */
    public void addTailSegment(Point p) {
        body.addLast(p);
    }

    public Point getHead() {
        return body.peekFirst();
    }

    /** Ordered head → tail. */
    public List<Point> getBody() {
        return List.copyOf(body);
    }

    public int getLength() {
        return body.size();
    }

    public boolean contains(Point p) {
        return body.contains(p);
    }
}

