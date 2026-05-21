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

public class ScreenNavigator {

    private final Stage stage;
    private final BorderPane rootPane;


    public ScreenNavigator(Stage stage) {
        this.stage = stage;

        // Use a border pane as the root component to allow children to be resizable.
        rootPane = new BorderPane();
        rootPane.setPrefHeight(400);
        rootPane.setPrefWidth(600);
        stage.setScene(new Scene(rootPane));
        stage.show();
    }

    public void launchStartScreen(GameEnvironment gameEnvironment) {
        ScreenController controller = new StartScreenController(gameEnvironment);
        launchScreen(controller);
    }

    public void launchSetupScreen(GameEnvironment gameEnvironment) {
        ScreenController controller = new SetupScreenController(gameEnvironment);
        launchScreen(controller);
    }

    public void launchFactionScreen(GameEnvironment gameEnvironment) {
        ScreenController controller = new FactionScreenController(gameEnvironment);
        launchScreen(controller);
    }

    public void launchMarketScreen(GameEnvironment gameEnvironment) {
        ScreenController controller = new MarketScreenController(gameEnvironment);
        launchScreen(controller);
    }

    public void launchGuildHallScreen(GameEnvironment gameEnvironment) {
        ScreenController controller = new GuildHallScreenController(gameEnvironment);
        launchScreen(controller);
    }

    public void launchExpeditionScreen(GameEnvironment gameEnvironment) {
        ScreenController controller = new ExpeditionScreenController(gameEnvironment);
        launchScreen(controller);
    }
    public void launchEndScreen(GameEnvironment gameEnvironment) {
        ScreenController controller = new EndScreenController(gameEnvironment);
        launchScreen(controller);
    }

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
