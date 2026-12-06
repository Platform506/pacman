package model;

/** The blue ghost. For now it behaves like every ghost; its own way of moving comes later. */
public class BlueGhost extends Ghost {

    public BlueGhost(Position position) {
        super(position);
    }

    @Override
    public ActorType getActorType() {
        return ActorType.BLUE_GHOST;
    }

    /** Does nothing for now: how this ghost chooses where to go comes later. */
    @Override
    public void move(Board board) {
    }
}
