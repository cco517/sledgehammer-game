package seng201.team95.gui;

import javafx.application.Application;
import javafx.stage.Stage;
import seng201.team95.models.GameEnvironment;

import java.io.IOException;

/**
 * Class starts the javaFX application window
 * @author seng201 team95
 */
public class StartWindow extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {

        ScreenNavigator navigator = new ScreenNavigator(primaryStage);

        GameEnvironment gameEnvironment = new GameEnvironment(navigator);

        navigator.launchStartScreen(gameEnvironment);
    }

    /**
     * Launches the FXML application, this must be called from another class (in this case App.java) otherwise JavaFX
     * errors out and does not run
     * @param args command line arguments
     */
    public static void launchWrapper(String [] args) {
        launch(args);
    }

}
