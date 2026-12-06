package console;

import java.io.PrintWriter;
import java.util.List;

import org.jline.terminal.Terminal;
import org.jline.utils.InfoCmp.Capability;

import model.Actor;
import model.ActorType;
import model.Board;
import model.CellType;
import model.Position;

/**
 * Draws a board and the actors on it as text in the terminal.
 * This is the only place that knows which character stands for each cell type and actor type.
 *
 * It writes through the JLine terminal, not System.out, so clearing the screen
 * uses whatever code this terminal understands (Windows consoles included).
 */
public class ConsoleRenderer {

    /** ANSI codes: move the cursor to the top-left corner, then clear the screen. */
    private static final String ANSI_CLEAR_SCREEN = "\033[H\033[2J";

    private final Terminal terminal;
    private final PrintWriter out;

    public ConsoleRenderer(Terminal terminal) {
        this.terminal = terminal;
        this.out = terminal.writer();
    }

    /**
     * Clears the terminal once, then draws the message, the board, and the actors on top of their cells.
     * The board itself is not changed: an actor only hides the cell under it on screen.
     */
    public void render(String message, Board board, List<Actor> actors) {
        char[][] grid = new char[board.getHeight()][board.getWidth()];
        for (int y = 0; y < board.getHeight(); y++) {
            for (int x = 0; x < board.getWidth(); x++) {
                grid[y][x] = symbolOf(board.getCellType(new Position(x, y)));
            }
        }
        for (Actor actor : actors) {
            Position position = actor.getPosition();
            grid[position.y()][position.x()] = symbolOf(actor.getActorType());
        }

        StringBuilder screen = new StringBuilder();
        screen.append(message).append(System.lineSeparator());
        for (char[] row : grid) {
            screen.append(row).append(System.lineSeparator());
        }
        clear();
        out.print(screen);
        out.flush();
    }

    /** Clears the terminal and shows a single message. */
    public void show(String text) {
        clear();
        out.println(text);
        out.flush();
    }

    /**
     * Clears the screen the way this terminal says it should.
     * When JLine does not recognise the terminal (it calls it "dumb", as in Git Bash),
     * it knows no way to clear, so the ANSI code is written instead.
     */
    private void clear() {
        boolean cleared = terminal.puts(Capability.clear_screen);
        if (!cleared) {
            out.print(ANSI_CLEAR_SCREEN);
        }
    }

    private char symbolOf(CellType type) {
        return switch (type) {
            case WALL -> '#';
            case PELLET -> '.';
            case POWER_PELLET -> 'o';
            case GHOST_DOOR -> '-';
            case EMPTY -> ' ';
        };
    }

    private char symbolOf(ActorType type) {
        return switch (type) {
            case PACMAN -> 'C';
            case RED_GHOST -> 'R';
            case BLUE_GHOST -> 'B';
            case YELLOW_GHOST -> 'Y';
            case GREEN_GHOST -> 'G';
        };
    }
}
