package factory;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

import model.BlueGhost;
import model.Board;
import model.Game;
import model.Ghost;
import model.GreenGhost;
import model.PacMan;
import model.RedGhost;
import model.YellowGhost;

/**
 * Builds a whole level from one JSON file in resources/maps: the board and its characters.
 * Adding a level means adding a JSON file; this class does not change.
 */
public class GameFactory {

    private static final String MAPS_FOLDER = "/maps/";

    private final ObjectMapper mapper = new ObjectMapper();
    private final BoardFactory boardFactory = new BoardFactory();

    /** Builds the level stored in maps/{levelName}.json, for example create("classic"). */
    public Game create(String levelName) {
        GameData data = read(MAPS_FOLDER + levelName + ".json");

        Board board = boardFactory.create(data.width(), data.height(), data.cells());
        if (data.pacmanStart() == null) {
            throw new IllegalStateException("Level '" + levelName + "' has no pacmanStart");
        }
        PacMan pacMan = new PacMan(data.pacmanStart());
        List<Ghost> ghosts = createGhosts(data.ghostStarts(), levelName);

        return new Game(board, pacMan, ghosts);
    }

    private List<Ghost> createGhosts(GhostStarts starts, String levelName) {
        if (starts == null
                || starts.blue() == null || starts.green() == null
                || starts.yellow() == null || starts.red() == null) {
            throw new IllegalStateException("Level '" + levelName + "' needs ghostStarts for blue, green, yellow and red");
        }
        return List.of(
                new BlueGhost(starts.blue()),
                new GreenGhost(starts.green()),
                new YellowGhost(starts.yellow()),
                new RedGhost(starts.red()));
    }

    private GameData read(String path) {
        try (InputStream in = GameFactory.class.getResourceAsStream(path)) {
            if (in == null) {
                throw new IllegalArgumentException("Level not found: " + path);
            }
            return mapper.readValue(in, GameData.class);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read level: " + path, e);
        }
    }
}
