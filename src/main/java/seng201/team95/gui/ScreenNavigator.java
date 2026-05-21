package seng201.team95.gui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Screen;
import javafx.stage.Stage;
import seng201.team95.models.GameEnvironment;

import java.io.IOException;
import java.util.Set;

/**
 * Handles changing between screens in the game.
 * Loads FXML files, sets controllers and updates the stage.
 *
 * @author seng201 team 95
 */
public class ScreenNavigator {

    private final Stage stage;
    private final BorderPane rootPane;

    /**
     * Creates the navigator and sets up the main window.
     * Uses a BorderPane so screens resize properly.
     *
     * @param stage Main application stage.
     */
    public ScreenNavigator(Stage stage) {
        this.stage = stage;

        // Use a border pane as the root component to allow children to be resizable.
        rootPane = new BorderPane();
        rootPane.setPrefHeight(400);
        rootPane.setPrefWidth(600);
        stage.setScene(new Scene(rootPane));
        stage.show();
    }

    /**
     * Launches the start screen.
     *
     * @param gameEnvironment current game environment.
     */
    public void launchStartScreen(GameEnvironment gameEnvironment) {
        ScreenController controller = new StartScreenController(gameEnvironment);
        launchScreen(controller);
    }

    /**
     * Launches the setup screen.
     *
     * @param gameEnvironment current game environment.
     */
    public void launchSetupScreen(GameEnvironment gameEnvironment) {
        ScreenController controller = new SetupScreenController(gameEnvironment);
        launchScreen(controller);
    }

    /**
     * Launches the faction screen.
     *
     * @param gameEnvironment current game environment.
     */
    public void launchFactionScreen(GameEnvironment gameEnvironment) {
        ScreenController controller = new FactionScreenController(gameEnvironment);
        launchScreen(controller);
    }

    /**
     * Launches the market screen.
     *
     * @param gameEnvironment current game environment.
     */
    public void launchMarketScreen(GameEnvironment gameEnvironment) {
        ScreenController controller = new MarketScreenController(gameEnvironment);
        launchScreen(controller);
    }

    /**
     * Launches the guild hall screen.
     *
     * @param gameEnvironment current game environment.
     */
    public void launchGuildHallScreen(GameEnvironment gameEnvironment) {
        ScreenController controller = new GuildHallScreenController(gameEnvironment);
        launchScreen(controller);
    }

    /**
     * Launches the expedition screen.
     *
     * @param gameEnvironment current game environment.
     */
    public void launchExpeditionScreen(GameEnvironment gameEnvironment) {
        ScreenController controller = new ExpeditionScreenController(gameEnvironment);
        launchScreen(controller);
    }

    /**
     * Launches the end screen.
     *
     * @param gameEnvironment current game environment.
     */
    public void launchEndScreen(GameEnvironment gameEnvironment) {
        ScreenController controller = new EndScreenController(gameEnvironment);
        launchScreen(controller);
    }

    /**
     * Loads and displays a screen using its controller and FXML file.
     * Prints stack trace in case of IOException.
     *
     * @param controller controller for the screen being loaded.
     */
    public void launchScreen(ScreenController controller) {
        try {
            FXMLLoader setupLoader = new FXMLLoader(getClass().getResource(controller.getFxmlFile()));
            setupLoader.setControllerFactory(param -> controller);
            Parent setUpParent = setupLoader.load();
            rootPane.setCenter(setUpParent);
            stage.setTitle(controller.getName());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}