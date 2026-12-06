package model;

/** The red ghost. For now it behaves like every ghost; its own way of moving comes later. */
public class RedGhost extends Ghost {

    public RedGhost(Position position) {
        super(position);
    }

    @Override
    public ActorType getActorType() {
        return ActorType.RED_GHOST;
    }

    /** Does nothing for now: how this ghost chooses where to go comes later. */
    @Override
    public void move(Board board) {
    }
}
