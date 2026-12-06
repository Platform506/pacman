package factory;

import model.Position;

/** Where each ghost appears when the game begins, as stored in the level file. */
public record GhostStarts(Position blue, Position green, Position yellow, Position red) {
}
