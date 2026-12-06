package model;

/**
 * The kind of content a maze cell holds.
 * How each type is drawn or read from a file is not decided here.
 */
public enum CellType {
    WALL,
    EMPTY,
    PELLET,
    POWER_PELLET,
    /** Entrance of the ghost house. Ghosts get their own exception to cross it. */
    GHOST_DOOR
}
