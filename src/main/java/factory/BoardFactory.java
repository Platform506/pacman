package factory;

import java.util.List;

import model.Board;
import model.CellType;
import model.Position;

/**
 * Builds a board from a grid of cell types.
 * It does not read files: GameFactory reads the level and hands the cells over.
 */
public class BoardFactory {

    /** Builds a board of the given size; cells holds one list per row. */
    public Board create(int width, int height, List<List<CellType>> cells) {
        validate(width, height, cells);

        Board board = new Board(width, height);
        for (int y = 0; y < height; y++) {
            List<CellType> row = cells.get(y);
            for (int x = 0; x < width; x++) {
                board.setCellType(new Position(x, y), row.get(x));
            }
        }
        return board;
    }

    /** Checks that the grid matches the width and height and has no missing cells. */
    private void validate(int width, int height, List<List<CellType>> cells) {
        if (cells == null || cells.size() != height) {
            throw new IllegalStateException("Board must have " + height + " rows");
        }
        for (int y = 0; y < cells.size(); y++) {
            List<CellType> row = cells.get(y);
            if (row == null || row.size() != width) {
                throw new IllegalStateException("Board row " + y + " must have " + width + " cells");
            }
            if (row.contains(null)) {
                throw new IllegalStateException("Board row " + y + " has an empty cell");
            }
        }
    }
}
