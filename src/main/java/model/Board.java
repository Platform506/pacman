package model;

/**
 * The maze: a grid of cells with a fixed width (columns) and height (rows).
 * Cells are stored as cells[y][x], that is, cells[row][column].
 */
public class Board {
    /** Size of the classic arcade maze. */
    public static final int DEFAULT_WIDTH = 28;
    public static final int DEFAULT_HEIGHT = 31;

    private final int width;
    private final int height;
    private final Cell[][] cells;

    /** Creates a board with the classic dimensions. */
    public Board() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }

    /** Creates a board of the given size, with every cell empty. */
    public Board(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Board size must be positive: " + width + "x" + height);
        }
        this.width = width;
        this.height = height;
        this.cells = new Cell[height][width];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                cells[y][x] = new Cell(new Position(x, y), CellType.EMPTY);
            }
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    /** Returns the type of the cell at the given position. */
    public CellType getCellType(Position position) {
        return cellAt(position).getType();
    }

    /** Sets the type of the cell at the given position. */
    public void setCellType(Position position, CellType type) {
        cellAt(position).setType(type);
    }

    /** True if the position is inside the board and its cell can be walked on. */
    public boolean isWalkable(Position position) {
        if(contains(position)){
            return contains(position) && cellAt(position).isWalkable();
        }
        return isWalkableAfterTeletranportation(position);
    }

    public boolean isTeletransportable(Position position){
        return !contains(position) && isWalkableAfterTeletranportation(position);
    }

    public boolean isWalkableAfterTeletranportation(Position position){
        Position afterTele =  calculatePositionAfterTeletransportation(position);
        return cellAt(afterTele).isWalkable();
    }

    public Position calculatePositionAfterTeletransportation(Position position){
        int x = position.x(), y = position.y();
        if(x >= width){
            x = 0;
        }
        else if(x <= 0){
            x = width-1;
        }

        if(y >= height){
            y = 0;
        }
        else if(y <= 0){
            y = height-1;
        }

        return new Position(x,y);
    }

    /** True if the position lies inside the board. */
    public boolean contains(Position position) {
        return position.x() >= 0 && position.x() < width
            && position.y() >= 0 && position.y() < height;
    }

    private Cell cellAt(Position position) {
        if (!contains(position)) {
            throw new IndexOutOfBoundsException("Cell out of board: " + position);
        }
        return cells[position.y()][position.x()];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                sb.append(cells[y][x].getType().toString());
            }
        }
        return sb.toString();
    }
}
