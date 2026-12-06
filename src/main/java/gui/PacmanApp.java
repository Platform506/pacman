package gui;

import factory.GameFactory;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import model.Board;
import model.Game;

/**
 * Window version of the game: the classic maze, with Pac-Man moved by the arrow keys (q to quit).
 * Run it with: mvn javafx:run
 */
public class PacmanApp extends Application {

    @Override
    public void start(Stage stage) {
        Game game = new GameFactory().create("classic");
        Board board = game.getBoard();

        Canvas canvas = new Canvas(
                board.getWidth() * GuiRenderer.TILE,
                board.getHeight() * GuiRenderer.TILE);
        GuiController controller = new GuiController(game, new GuiRenderer(canvas.getGraphicsContext2D()));
        controller.draw();

        Scene scene = new Scene(new StackPane(canvas));
        scene.setOnKeyPressed(controller::onKeyPressed);

        stage.setTitle("Pac-Man");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
        controller.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
