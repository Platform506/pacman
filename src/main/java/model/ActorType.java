package model;

/**
 * The kind of character an actor is. Each ghost has its own type
 * so the views can tell them apart.
 * How each type is drawn is not decided here.
 */
public enum ActorType {
    PACMAN,
    RED_GHOST,
    BLUE_GHOST,
    YELLOW_GHOST,
    GREEN_GHOST
}
