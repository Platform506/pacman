package model;

/** The character the player controls. */
public class PacMan extends Actor {

    /** Pac-Man starts each level facing left. */
    public PacMan(Position position) {
        super(position, Direction.LEFT);
    }

    @Override
    public ActorType getActorType() {
        return ActorType.PACMAN;
    }

    /** Pac-Man always goes the way he faces; the player turns him. */
    @Override
    public void move(Board board) {
        step(board);
    }
}
