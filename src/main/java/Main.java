import java.io.IOException;

import console.ConsoleController;
import console.ConsoleRenderer;
import factory.GameFactory;
import gui.PacmanApp;
import javafx.application.Application;
import model.Game;

public class Main {

    /** The mode used when the command gives none. */
    private static final String DEFAULT_RUN_MODE = "gui";

    /**
     * The first argument says how the game runs: "gui" (window) or "console" (terminal with arrow keys).
     * Example: mvn compile exec:java "-Dexec.mainClass=Main" "-Dexec.args=gui"
     */
    public static void main(String[] args) throws IOException {
        new Main().run(args);
    }

    public void run(String[] args) throws IOException {
        String runMode = args.length > 0 ? args[0] : DEFAULT_RUN_MODE;

        if (runMode.equals("gui")) {
            Application.launch(PacmanApp.class, args);
        } else if (runMode.equals("console")) {
            Game game = new GameFactory().create("classic");
            new ConsoleController(game).run();
        } else {
            System.out.println("Unknown run mode: " + runMode + ". Use \"gui\" or \"console\".");
        }
    }
}
