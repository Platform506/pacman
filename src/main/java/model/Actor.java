package model;

/**
 * Something that lives on the board on top of the cells, such as Pac-Man or a ghost.
 * It knows where it is and which way it faces; the cells under it never change because of it.
 * It only ever steps forward: turning means changing its direction.
 */
public abstract class Actor {
    private Position position;
    private Direction direction;

    protected Actor(Position position, Direction direction) {
        this.position = position;
        this.direction = direction;
    }

    public Position getPosition() {
        return position;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    /** What kind of character this is. Each subclass gives its own type. */
    public abstract ActorType getActorType();

    /**
     * Takes one turn of movement. Each kind of actor decides how:
     * Pac-Man just goes forward, and each ghost will choose its own direction first.
     */
    public abstract void move(Board board);

    /**
     * Moves one cell the way the actor faces, unless that cell cannot be walked on.
     * Shared by every actor: only choosing the direction differs, not taking the step.
     * Rows grow downward, so going up is dy = -1.
     */
    protected void step(Board board) {
        int dx = direction.getDx(), dy= direction.getDy();

        Position next = new Position(position.x() + dx, position.y() + dy);

        if (board.isWalkable(next)) {
            if(board.isTeletransportable(next)){
                next = board.calculatePositionAfterTeletransportation(next);;
            }
            this.position = next;
        }
    }
}
