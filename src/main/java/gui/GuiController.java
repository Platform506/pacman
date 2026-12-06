package gui;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.scene.input.KeyEvent;
import javafx.util.Duration;
import model.Direction;
import model.Game;

/**
 * Connects the keyboard, the game and the window.
 *
 * Unlike the console, there is no loop here: JavaFX runs its own loop and calls
 * onKeyPressed each time a key goes down. Each call: tell the game what to do, then draw again.
 *
 * Because onKeyPressed only runs when a key is pressed, Pac-Man's own steps come from
 * a timeline: JavaFX calls step every TICK_MILLIS, on the same thread as the keys.
 */
public class GuiController {

    /** How long Pac-Man waits before taking the next step on his own, in milliseconds. */
    private static final double TICK_MILLIS = 500;

    private final Game game;
    private final GuiRenderer renderer;
    private final Timeline timeline;

    public GuiController(Game game, GuiRenderer renderer) {
        this.game = game;
        this.renderer = renderer;
        this.timeline = new Timeline(new KeyFrame(Duration.millis(TICK_MILLIS), event -> step()));
        this.timeline.setCycleCount(Animation.INDEFINITE);
    }

    /** Starts Pac-Man moving on his own, one step every TICK_MILLIS. */
    public void start() {
        timeline.play();
    }

    /** Draws the game as it is now. */
    public void draw() {
        renderer.render(game.getBoard(), game.getActors());
    }

    public void onKeyPressed(KeyEvent event) {
        switch (event.getCode()) {
            case UP -> game.movePacMan(Direction.UP);
            case DOWN -> game.movePacMan(Direction.DOWN);
            case LEFT -> game.movePacMan(Direction.LEFT);
            case RIGHT -> game.movePacMan(Direction.RIGHT);
            case Q -> {
                timeline.stop();
                Platform.exit();
            }
            default -> { }
        }
        draw();
    }

    /** Pac-Man keeps going the way he faces, then the window is drawn again. */
    private void step() {
        game.movePacMan(game.getPacMan().getDirection());
        draw();
    }
}
