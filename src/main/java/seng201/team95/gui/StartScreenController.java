package seng201.team95.gui;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import seng201.team95.models.GameEnvironment;

public class StartScreenController extends ScreenController{

    private Scene currentScene;

    public StartScreenController(GameEnvironment gameEnvironment) { super(gameEnvironment); }

    @Override
    protected String getFxmlFile() { return "/fxml/start_screen.fxml"; }

    @Override
    protected String getName() { return "Start Screen"; }

    @FXML
    private Pane startPane;

    @FXML
    public void initialize() {

        startPane.sceneProperty().addListener((obs, oldScene, scene) -> {
            if (scene == null) return;
            currentScene = scene;
            scene.setOnKeyPressed(event -> {
                switch (event.getCode()) {
                    case SPACE -> onSpacePressed();
                    default -> {}
                }
            });
            scene.getRoot().requestFocus();
        });
    }

    @FXML
    private void onSpacePressed() {
        if (currentScene != null) {
            currentScene.setOnKeyPressed(null);
        }
        getGameEnvironment().onStartComplete();
    }
}
