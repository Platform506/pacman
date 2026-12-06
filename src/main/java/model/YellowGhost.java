package model;

/** The yellow ghost. For now it behaves like every ghost; its own way of moving comes later. */
public class YellowGhost extends Ghost {

    public YellowGhost(Position position) {
        super(position);
    }

    @Override
    public ActorType getActorType() {
        return ActorType.YELLOW_GHOST;
    }

    /** Does nothing for now: how this ghost chooses where to go comes later. */
    @Override
    public void move(Board board) {
    }
}
