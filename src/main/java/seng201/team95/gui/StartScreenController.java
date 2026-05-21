package seng201.team95.gui;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import seng201.team95.models.GameEnvironment;

import java.util.Objects;

/**
 * Controller for the Start screen.
 *
 * Manages on space clicked to launch the setup screen.
 */
public class StartScreenController extends ScreenController{

    private Scene currentScene;

    public StartScreenController(GameEnvironment gameEnvironment) { super(gameEnvironment); }

    @Override
    protected String getFxmlFile() { return "/fxml/start_screen.fxml"; }

    @Override
    protected String getName() { return "Start Screen"; }

    @FXML
    private Pane startPane;

    /**
     * Initializes the start screen UI,
     * Displays "Press space to start"
     * Initializes the scene.setOnKeyPressed to allow for input of "SPACE",
     * to call onSpacePressed function.
     */
    @FXML
    public void initialize() {

        startPane.sceneProperty().addListener((obs, oldScene, scene) -> {
            if (scene == null) return;
            currentScene = scene;
            scene.setOnKeyPressed(event -> {
                if (Objects.requireNonNull(event.getCode()) == KeyCode.SPACE) {
                    onSpacePressed();
                }
            });
            scene.getRoot().requestFocus();
        });
    }

    /**
     * On space pressed exits start screen to set up screen.
     * If current scene is not start screen,
     * onSpacePressed will not redirect to set up screen.
     */
    @FXML
    private void onSpacePressed() {
        if (currentScene != null) {
            currentScene.setOnKeyPressed(null);
        }
        getGameEnvironment().onStartComplete();
    }
}
