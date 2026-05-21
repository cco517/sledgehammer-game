package seng201.team95.gui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import seng201.team95.models.*;
import seng201.team95.models.character.Character;
import seng201.team95.models.shop.GuildHall;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller for the setup screen.
 * Handles initial game configuration such as faction name,
 * difficulty selection, expedition count, and choosing starting characters.
 */
public class SetupScreenController extends ScreenController {

    @Override
    public String getFxmlFile() { return "/fxml/setup_screen.fxml"; }

    @Override
    public String getName() { return "Setup Screen"; }

    private Character[] startCharacters = new Character[4];
    private List<Character> chosenCharacters = new ArrayList<>();

    public SetupScreenController(GameEnvironment gameEnvironment) { super(gameEnvironment); }

    @FXML
    private TextField enterFactionTextField;
    @FXML
    private Slider expeditionsSlider;
    @FXML
    private ComboBox<Difficulty> difficultyComboBox;
    @FXML
    private Button acceptButton;
    @FXML
    private Button character1Button;
    @FXML
    private Button character2Button;
    @FXML
    private Button character3Button;
    @FXML
    private Button character4Button;
    @FXML
    private Label name1Label;
    @FXML
    private Label name2Label;
    @FXML
    private Label name3Label;
    @FXML
    private Label name4Label;
    @FXML
    private Label stamina1Label;
    @FXML
    private Label stamina2Label;
    @FXML
    private Label stamina3Label;
    @FXML
    private Label stamina4Label;
    @FXML
    private Label perception1Label;
    @FXML
    private Label perception2Label;
    @FXML
    private Label perception3Label;
    @FXML
    private Label perception4Label;
    @FXML
    private Label numberOfSelectedAdventurersLabel;
    @FXML
    private Label errorMessageLabel;

    /**
     * Initializes the setup screen UI, loads starting characters,
     *
     * and sets up button handlers for starting adventurers, accept button.
     * Sets default values for all labels within the UI such as start character labels.
     * Sets comboBox values for difficulty.
     * Initializes expeditions slider.
     * Initializes accept button.
     */
    @FXML
    public void initialize() {
        List<Button> characterButtons = List.of(character1Button, character2Button, character3Button, character4Button);
        List<Label> nameLabels = List.of(name1Label, name2Label, name3Label, name4Label);
        List<Label> staminaLabels = List.of(stamina1Label, stamina2Label, stamina3Label, stamina4Label);
        List<Label> perceptionLabels = List.of(perception1Label, perception2Label, perception3Label, perception4Label);
        GuildHall guildHall = (GuildHall) getGameEnvironment().getGuildHall();

        guildHall.createShopCharacters(startCharacters);
        startCharacters = guildHall.getAvailableCharacters();
        Image image = new Image(getClass().getResource("/images/charactericon.png").toExternalForm());
        numberOfSelectedAdventurersLabel.setText(chosenCharacters.size() + "/3");

        for (int i = 0; i < startCharacters.length - 1; i ++) {
            nameLabels.get(i).setText(startCharacters[i].getName());
            staminaLabels.get(i).setText(String.valueOf(startCharacters[i].getStamina()));
            perceptionLabels.get(i).setText(String.valueOf(startCharacters[i].getPerception()));
            ImageView imageView = new ImageView(image);
            imageView.setFitHeight(50);
            imageView.setFitWidth(50);
            characterButtons.get(i).setGraphic(imageView);
            int index = i;
            characterButtons.get(i).setOnAction(event -> {
                onCharacterButtonClicked(characterButtons.get(index), startCharacters[index]);
            });
        }
        difficultyComboBox.getItems().addAll(Difficulty.EASY, Difficulty.MEDIUM, Difficulty.HARD);
        acceptButton.setOnAction(event -> onAcceptButtonClicked());
    }

    /**
     * Handles selecting and deselecting starting characters.
     *
     * @param characterButton the button clicked.
     * @param character the character associated with that button.
     */
    private void onCharacterButtonClicked(Button characterButton, Character character) {
        if (chosenCharacters.contains(character)) {
            chosenCharacters.remove(character);
            characterButton.setStyle("");
            numberOfSelectedAdventurersLabel.setText(chosenCharacters.size() + "/3");
        }
        else {
            if (chosenCharacters.size() < 3) {
                chosenCharacters.add(character);
                characterButton.setStyle("-fx-background-color: #bf1d22; -fx-background-radius: 6;");
                numberOfSelectedAdventurersLabel.setText(chosenCharacters.size() + "/3");
            }
            else {
                errorMessageLabel.setText("Too many characters selected");
            }
        }
    }

    /**
     * Ensures setup inputs are valid then starts the game.
     * Shows appropriate error messages otherwise.
     */
    private void onAcceptButtonClicked() {
        if (difficultyComboBox.getValue() == null) {
            errorMessageLabel.setText("Select difficulty");
        } else if (enterFactionTextField.getText().isEmpty()) {
            errorMessageLabel.setText("Enter faction name");
        } else if (chosenCharacters.size() < 3) {
            errorMessageLabel.setText("Not enough adventurers");
        }
        else {
            if (getGameEnvironment().isValidFactionName(enterFactionTextField.getText())) {
                getGameEnvironment().onSetupComplete(enterFactionTextField.getText(), chosenCharacters, difficultyComboBox.getValue(), (int) expeditionsSlider.getValue());
            }
            else {
                errorMessageLabel.setText("Invalid Faction Name.");
            }
        }
    }
}
