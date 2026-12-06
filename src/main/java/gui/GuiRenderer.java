package gui;

import java.util.List;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;
import model.Actor;
import model.Board;
import model.CellType;
import model.Direction;
import model.Position;

/**
 * Draws a board and the actors on it on a JavaFX canvas, one square tile per cell.
 * This is the only place that knows how each cell type and actor type looks in the window.
 */
public class GuiRenderer {

    /** Size of one cell on screen, in pixels. */
    public static final int TILE = 20;

    private static final Color BACKGROUND = Color.BLACK;
    private static final Color WALL = Color.web("#2121de");
    private static final Color PELLET = Color.web("#ffb8ae");
    private static final Color GHOST_DOOR = Color.web("#ffb8de");
    private static final Color PACMAN = Color.YELLOW;
    private static final Color RED_GHOST = Color.RED;
    private static final Color BLUE_GHOST = Color.CYAN;
    private static final Color YELLOW_GHOST = Color.ORANGE;
    private static final Color GREEN_GHOST = Color.LIME;

    /** How wide Pac-Man's mouth opens, a bit less than a quarter of the circle. */
    private static final double MOUTH_DEGREES = 70;

    /** How many curves the bottom edge of a ghost has. */
    private static final int GHOST_WAVES = 3;

    private static final Color EYE = Color.BLACK;

    private final GraphicsContext gc;

    /** Flips on every render, so Pac-Man's mouth opens and closes as he moves. */
    private boolean mouthOpen = true;

    public GuiRenderer(GraphicsContext gc) {
        this.gc = gc;
    }

    /**
     * Paints the whole canvas again: background, board, then the actors on top of their cells.
     * Painting the background first is what "clears the screen" here.
     * The board itself is not changed: an actor only hides the cell under it on screen.
     */
    public void render(Board board, List<Actor> actors) {
        gc.setFill(BACKGROUND);
        gc.fillRect(0, 0, board.getWidth() * TILE, board.getHeight() * TILE);

        for (int y = 0; y < board.getHeight(); y++) {
            for (int x = 0; x < board.getWidth(); x++) {
                drawCell(board.getCellType(new Position(x, y)), x * TILE, y * TILE);
            }
        }
        for (Actor actor : actors) {
            Position position = actor.getPosition();
            drawActor(actor, position.x() * TILE, position.y() * TILE);
        }
        mouthOpen = !mouthOpen;
    }

    private void drawCell(CellType type, double left, double top) {
        switch (type) {
            case WALL -> {
                gc.setFill(WALL);
                gc.fillRect(left, top, TILE, TILE);
            }
            case PELLET -> drawDot(PELLET, left, top, TILE * 0.2);
            case POWER_PELLET -> drawDot(PELLET, left, top, TILE * 0.6);
            case GHOST_DOOR -> {
                gc.setFill(GHOST_DOOR);
                gc.fillRect(left, top + TILE * 0.4, TILE, TILE * 0.2);
            }
            case EMPTY -> {
                // Background already painted.
            }
        }
    }

    private void drawActor(Actor actor, double left, double top) {
        switch (actor.getActorType()) {
            case PACMAN -> drawPacMan(actor.getDirection(), left, top);
            case RED_GHOST -> drawGhost(RED_GHOST, left, top);
            case BLUE_GHOST -> drawGhost(BLUE_GHOST, left, top);
            case YELLOW_GHOST -> drawGhost(YELLOW_GHOST, left, top);
            case GREEN_GHOST -> drawGhost(GREEN_GHOST, left, top);
        }
    }

    /**
     * Draws a ghost: a rounded (half oval) top, straight sides,
     * a wavy bottom edge like the hem of a sheet, and two small black oval eyes.
     */
    private void drawGhost(Color color, double left, double top) {
        double x0 = left + TILE * 0.1;
        double x1 = left + TILE * 0.9;
        double width = x1 - x0;
        double domeCenterY = top + TILE * 0.5;
        double bottom = top + TILE * 0.95;
        double waveDepth = TILE * 0.15;

        gc.setFill(color);
        gc.beginPath();
        gc.moveTo(x0, domeCenterY);
        // Top: half an oval, from the left side over the top to the right side.
        gc.arc(left + TILE / 2, domeCenterY, width / 2, TILE * 0.45, 180, -180);
        gc.lineTo(x1, bottom);
        // Bottom: from right to left, curving up between each point of the hem.
        double waveWidth = width / GHOST_WAVES;
        for (int i = 1; i <= GHOST_WAVES; i++) {
            double endX = x1 - waveWidth * i;
            double controlX = endX + waveWidth / 2;
            gc.quadraticCurveTo(controlX, bottom - waveDepth * 2, endX, bottom);
        }
        gc.closePath();
        gc.fill();

        gc.setFill(EYE);
        double eyeWidth = TILE * 0.12;
        double eyeHeight = TILE * 0.2;
        double eyeTop = top + TILE * 0.3;
        gc.fillOval(left + TILE * 0.32 - eyeWidth / 2, eyeTop, eyeWidth, eyeHeight);
        gc.fillOval(left + TILE * 0.68 - eyeWidth / 2, eyeTop, eyeWidth, eyeHeight);
    }

    /**
     * Draws Pac-Man as a circle with a wedge cut out, the mouth, pointing where he faces.
     * The cut-out part is simply not painted, so the black background shows through.
     * Every other frame the mouth is closed, so he looks like he is eating.
     */
    private void drawPacMan(Direction direction, double left, double top) {
        double diameter = TILE * 0.9;
        if (mouthOpen) {
            double offset = (TILE - diameter) / 2;
            // The body starts at one edge of the mouth and goes around to the other edge.
            double start = angleOf(direction) + MOUTH_DEGREES / 2;
            gc.setFill(PACMAN);
            gc.fillArc(left + offset, top + offset, diameter, diameter, start, 360 - MOUTH_DEGREES, ArcType.ROUND);
        } else {
            drawDot(PACMAN, left, top, diameter);
        }
        drawPacManEye(direction, left, top);
    }

    /**
     * A tiny black dot a little above the mouth: above the center when he looks sideways,
     * beside it when he looks up or down, so it never lands inside the mouth.
     */
    private void drawPacManEye(Direction direction, double left, double top) {
        double side = TILE * 0.22;
        double ahead = TILE * 0.05;
        double dx = switch (direction) {
            case RIGHT -> ahead;
            case LEFT -> -ahead;
            case UP, DOWN -> -side;
        };
        double dy = switch (direction) {
            case RIGHT, LEFT -> -side;
            case UP -> -ahead;
            case DOWN -> ahead;
        };
        double size = TILE * 0.12;
        gc.setFill(EYE);
        gc.fillOval(left + TILE / 2 + dx - size / 2, top + TILE / 2 + dy - size / 2, size, size);
    }

    /** JavaFX measures angles from the right (0) going counterclockwise, so up is 90. */
    private double angleOf(Direction direction) {
        return switch (direction) {
            case RIGHT -> 0;
            case UP -> 90;
            case LEFT -> 180;
            case DOWN -> 270;
        };
    }

    /** Draws a dot of the given color and diameter centered in the tile. */
    private void drawDot(Color color, double left, double top, double diameter) {
        double offset = (TILE - diameter) / 2;
        gc.setFill(color);
        gc.fillOval(left + offset, top + offset, diameter, diameter);
    }
}
