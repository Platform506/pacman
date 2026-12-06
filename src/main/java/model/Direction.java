package model;

/**
 * The four ways an actor can move, one cell at a time.
 * Rows grow downward, so UP is dy = -1.
 */
public enum Direction {
    UP(0, -1),
    DOWN(0, 1),
    LEFT(-1, 0),
    RIGHT(1, 0);

    private final int dx;
    private final int dy;

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /** How many columns one step moves: -1, 0 or 1. */
    public int getDx() {
        return dx;
    }

    /** How many rows one step moves: -1, 0 or 1. */
    public int getDy() {
        return dy;
    }

    /** The way back. Ghosts use it, since they are not allowed to turn around. */
    public Direction opposite() {
        return switch (this) {
            case UP -> DOWN;
            case DOWN -> UP;
            case LEFT -> RIGHT;
            case RIGHT -> LEFT;
        };
    }
}
