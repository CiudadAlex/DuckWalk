package org.leviatanplatform.duckwalk.engine.domain;

public enum Direction {

    UP(-1, 0),
    DOWN(1, 0),
    LEFT(0, -1),
    RIGHT(0, 1);

    private int addToRow;
    private int addToCol;

    Direction(int addToRow, int addToCol) {
        this.addToRow = addToRow;
        this.addToCol = addToCol;
    }

    public int getAddToRow() {
        return addToRow;
    }

    public int getAddToCol() {
        return addToCol;
    }

    private Direction getTurnedDirection(Turn turn) {
        return switch (turn)  {
            case LEFT -> turnLeft();
            case RIGHT -> turnRight();
        };
    }

    private Direction turnLeft() {
        return switch (this)  {
            case UP -> LEFT;
            case DOWN -> RIGHT;
            case LEFT -> DOWN;
            case RIGHT -> UP;
        };
    }

    private Direction turnRight() {
        return switch (this)  {
            case UP -> RIGHT;
            case DOWN -> LEFT;
            case LEFT -> UP;
            case RIGHT -> DOWN;
        };
    }
}
