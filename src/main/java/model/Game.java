package model;

import java.util.ArrayList;
import java.util.List;

/**
 * One level being played: the board (the terrain) and the characters on top of it:
 * Pac-Man and the ghosts.
 *
 * It is the front door to the model: controllers ask the game to do things
 * (move Pac-Man) instead of moving the pieces themselves.
 */
public class Game {
    private final Board board;
    private final PacMan pacMan;
    private final List<Ghost> ghosts;

    public Game(Board board, PacMan pacMan, List<Ghost> ghosts) {
        this.board = board;
        this.pacMan = pacMan;
        this.ghosts = List.copyOf(ghosts);
    }

    public Board getBoard() {
        return board;
    }

    public PacMan getPacMan() {
        return pacMan;
    }

    public List<Ghost> getGhosts() {
        return ghosts;
    }

    /** Every character on the board, for drawing: Pac-Man first, then the ghosts. */
    public List<Actor> getActors() {
        List<Actor> actors = new ArrayList<>();
        actors.add(pacMan);
        actors.addAll(ghosts);
        return actors;
    }

    /**
     * Turns Pac-Man to face the given direction, moves him one cell forward,
     * then lets him eat whatever is in the cell where he ended up.
     */
    public void movePacMan(Direction direction) {
        pacMan.setDirection(direction);
        pacMan.move(board);
        eatAt(pacMan.getPosition());
    }

    /**
     * Eating lives here and not in Actor: ghosts move the same way but never eat,
     * and eating a power pellet affects other actors, which only the game knows.
     */
    private void eatAt(Position position) {
        switch (board.getCellType(position)) {
            case PELLET -> board.setCellType(position, CellType.EMPTY);
            case POWER_PELLET -> {
                board.setCellType(position, CellType.EMPTY);
                // Later: tell every ghost to become frightened.
            }
            default -> { }
        }
    }
}
