package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.models.Difficulty;
import seng201.team0.models.GameEnvironment;

public class EndScreenController extends ScreenController {

    public EndScreenController(GameEnvironment gameEnvironment) { super(gameEnvironment); }

    @Override
    protected String getFxmlFile() {
        return "/fxml/end_screen.fxml";
    }

    @Override
    protected String getName() {
        return "End screen";
    }

    @FXML
    private Label victoryLabel;
    @FXML
    private Label goldLabel;
    @FXML
    private Label difficultyLabel;
    @FXML
    private Label expeditionsLabel;
    @FXML
    private Label scoreLabel;
    @FXML
    private Button quitButton;

    GameEnvironment gameEnvironment = getGameEnvironment();
    int gold = gameEnvironment.getGold();
    int expeditions = gameEnvironment.getCurrentExpeditionNum();
    Difficulty difficulty = gameEnvironment.getDifficulty();

    @FXML
    private void initialize() {
        if (gameEnvironment.getWinStatus() == true) {
            victoryLabel.setText("VICTORY!");
        } else {
            victoryLabel.setText("DEFEAT...");
        }
        goldLabel.setText("Gold: " + gold);
        expeditionsLabel.setText("Expeditions completed: " + expeditions);
        difficultyLabel.setText("Difficulty: " + difficulty);
        int score = gold * expeditions * gameEnvironment.getDifficultyModifier();
        scoreLabel.setText("Score: " + score);

        quitButton.setOnAction(event -> { onQuitButtonClicked();});
    }

    private void onQuitButtonClicked() {
        gameEnvironment.onQuitRequested();
    }
}
