package factory;

import java.util.List;

import model.CellType;
import model.Position;

/**
 * The content of a level file, exactly as it is stored.
 * cells holds one list per row, and each row holds one CellType per column.
 * pacmanStart is where Pac-Man appears when the game begins, and ghostStarts where each ghost does.
 */
public record GameData(String type, int width, int height, Position pacmanStart, GhostStarts ghostStarts,
        List<List<CellType>> cells) {
}
