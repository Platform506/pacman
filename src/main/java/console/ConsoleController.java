package console;

import java.io.IOException;

import org.jline.terminal.Attributes;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;
import org.jline.utils.NonBlockingReader;

import model.Direction;
import model.Game;

/**
 * Connects the keyboard, the game and the screen in the terminal.
 * Each turn of the loop: draw the game, read a key, tell the game what to do. Press q to quit.
 *
 * Arrow keys reach the program as three characters: ESC, '[' and a letter
 * (A up, B down, C right, D left). Some terminals send 'O' instead of '['.
 */
public class ConsoleController {

    private static final int ESC = 27;
    private static final int UP = 'A';
    private static final int DOWN = 'B';
    private static final int RIGHT = 'C';
    private static final int LEFT = 'D';

    /** How long to wait for the rest of an arrow sequence after ESC, in milliseconds. */
    private static final long SEQUENCE_TIMEOUT = 50;

    /** How long Pac-Man waits before taking the next step on his own, in milliseconds. */
    private static final long TICK_MILLIS = 500;

    private static final String MESSAGE = "Press an arrow key to move Pac-Man (q to quit)";

    private final Game game;

    public ConsoleController(Game game) {
        this.game = game;
    }

    public void run() throws IOException {
        try (Terminal terminal = TerminalBuilder.builder().system(true).build()) {
            ConsoleRenderer renderer = new ConsoleRenderer(terminal);
            // Raw mode: every key reaches us at once. Keep the old settings to restore them.
            Attributes original = terminal.enterRawMode();
            try {
                NonBlockingReader reader = terminal.reader();

                boolean running = true;
                while (running) {
                    renderer.render(MESSAGE, game.getBoard(), game.getActors());
                    // Wait for a key, but only up to TICK_MILLIS: the pause between steps.
                    int key = reader.read(TICK_MILLIS);
                    switch (key) {
                        case 'q', 'Q', NonBlockingReader.EOF -> running = false;
                        case ESC -> handleArrow(readArrow(reader));
                        // No key in time: Pac-Man keeps going the way he faces.
                        case NonBlockingReader.READ_EXPIRED -> game.movePacMan(game.getPacMan().getDirection());
                        default -> { }
                    }
                }
                renderer.show("Game Over!");
            } finally {
                terminal.setAttributes(original);
            }
        }
    }

    private void handleArrow(int arrow) {
        switch (arrow) {
            case UP -> game.movePacMan(Direction.UP);
            case DOWN -> game.movePacMan(Direction.DOWN);
            case RIGHT -> game.movePacMan(Direction.RIGHT);
            case LEFT -> game.movePacMan(Direction.LEFT);
            default -> { }
        }
    }

    /**
     * Reads the rest of a key sequence after ESC and returns its last character:
     * the letter for an arrow, something else for other keys, or -1 if nothing follows.
     *
     * Other special keys send longer sequences, such as ESC [ 2 ~ for Insert.
     * Digits and ';' in the middle are skipped, so the whole sequence is used up
     * and no leftover character is read as a new key.
     */
    private int readArrow(NonBlockingReader reader) throws IOException {
        int bracket = reader.read(SEQUENCE_TIMEOUT);
        if (bracket != '[' && bracket != 'O') {
            return -1;
        }
        int key = reader.read(SEQUENCE_TIMEOUT);
        while (key >= '0' && key <= '?') {
            key = reader.read(SEQUENCE_TIMEOUT);
        }
        return key;
    }
}
