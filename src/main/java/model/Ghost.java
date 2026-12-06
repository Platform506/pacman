package model;

/**
 * What every ghost shares: it moves like any actor.
 * It is abstract because only the colored ghosts exist in a game;
 * each one says which ghost it is (its actor type)
 * and will later decide its own way of choosing where to go.
 */
public abstract class Ghost extends Actor {

    /** Ghosts start facing left, like Pac-Man. */
    protected Ghost(Position position) {
        super(position, Direction.LEFT);
    }
}
