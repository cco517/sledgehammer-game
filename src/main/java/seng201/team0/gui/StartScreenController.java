package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import seng201.team0.models.GameEnvironment;

public class StartScreenController extends ScreenController{

    private GameEnvironment gameEnviroment;

    public StartScreenController(GameEnvironment gameEnvironment) { super(gameEnvironment); }

    @Override
    protected String getFxmlFile() { return "/fxml/start_screen.fxml"; }

    @Override
    protected String getName() { return "Start Screen"; }

    @FXML
    private Pane startPane;

    @FXML
    public void initialize() {
        startPane.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.SPACE) {
                onSpacePressed();
            }
        });
    }

    @FXML
    private void onSpacePressed() {
        gameEnviroment.onStartComplete();
    }
}
