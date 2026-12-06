package model;

public class Cell {
    private final Position position;
    private CellType type;

    public Cell(Position position, CellType type) {
        this.position = position;
        this.type = type;
    }

    public Position getPosition() {
        return position;
    }

    public CellType getType() {
        return type;
    }

    /**
     * True if Pac-Man can step on this cell right now.
     * Walls and the ghost door block movement; the answer changes if the cell's type changes.
     */
    public boolean isWalkable() {
        return type != CellType.WALL && type != CellType.GHOST_DOOR;
    }

    /** Changes what this cell holds, for example PELLET to EMPTY when Pac-Man eats it. */
    public void setType(CellType type) {
        this.type = type;
    }
}
