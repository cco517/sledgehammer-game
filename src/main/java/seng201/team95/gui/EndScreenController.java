package seng201.team95.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team95.models.Difficulty;
import seng201.team95.models.GameEnvironment;

/**
 * GUI controller for the end screen.
 * Displays whether the player has won or lost, along with final game statistics
 * including gold, difficulty, number of completed expeditions, and final score.
 * The final score is calculated as:
 * score = gold × completed expeditions × difficulty modifier
 *
 * @author seng201 team 95
 */

public class EndScreenController extends seng201.team95.gui.ScreenController {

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

    /**
     * Initializes the end screen UI elements and sets up button handlers.
     */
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

    /**
     * Handles the quit button action and requests the game to exit.
     */
    private void onQuitButtonClicked() {
        gameEnvironment.onQuitRequested();
    }
}
