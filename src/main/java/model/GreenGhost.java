package model;

/** The green ghost. For now it behaves like every ghost; its own way of moving comes later. */
public class GreenGhost extends Ghost {

    public GreenGhost(Position position) {
        super(position);
    }

    @Override
    public ActorType getActorType() {
        return ActorType.GREEN_GHOST;
    }

    /** Does nothing for now: how this ghost chooses where to go comes later. */
    @Override
    public void move(Board board) {
    }
}
