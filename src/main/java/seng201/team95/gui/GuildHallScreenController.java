package seng201.team95.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import seng201.team95.exceptions.FactionException;
import seng201.team95.models.Character;
import seng201.team95.models.GameEnvironment;
import seng201.team95.services.FactionService;

import java.util.List;


/**
 * Controller for the Guild Hall screen
 *
 * Manages interactions with Guild Hall object, including purchasing characters, setting gold upon purchase,
 * updating party upon purchase and moving back to faction screen once exit is requested.
 *
 * This screen is responsible for:
 * - Setting the labels for each shop character including,
 * name, stamina, perception, pay and hiring cost.
 * - Initializing the character buttons to display the given image.
 * - Initializing the buy buttons so characters can be purchased.
 * - Updating gold once a purchase is made.
 *
 * @author seng201 team 95
 */
public class GuildHallScreenController extends ScreenController {

    @FXML
    private Label goldLabel;
    @FXML
    private Label name1Label;
    @FXML
    private Label name2Label;
    @FXML
    private Label name3Label;
    @FXML
    private Label name4Label;
    @FXML
    private Label name5Label;
    @FXML
    private Label rarity1Label;
    @FXML
    private Label rarity2Label;
    @FXML
    private Label rarity3Label;
    @FXML
    private Label rarity4Label;
    @FXML
    private Label rarity5Label;
    @FXML
    private Label stamina1Label;
    @FXML
    private Label stamina2Label;
    @FXML
    private Label stamina3Label;
    @FXML
    private Label stamina4Label;
    @FXML
    private Label stamina5Label;
    @FXML
    private Label perception1Label;
    @FXML
    private Label perception2Label;
    @FXML
    private Label perception3Label;
    @FXML
    private Label perception4Label;
    @FXML
    private Label perception5Label;
    @FXML
    private Label pay1Label;
    @FXML
    private Label pay2Label;
    @FXML
    private Label pay3Label;
    @FXML
    private Label pay4Label;
    @FXML
    private Label pay5Label;
    @FXML
    private Label hiringCost1Label;
    @FXML
    private Label hiringCost2Label;
    @FXML
    private Label hiringCost3Label;
    @FXML
    private Label hiringCost4Label;
    @FXML
    private Label hiringCost5Label;
    @FXML
    private Label errorLabel;
    @FXML
    private Button character1Button;
    @FXML
    private Button character2Button;
    @FXML
    private Button character3Button;
    @FXML
    private Button character4Button;
    @FXML
    private Button character5Button;
    @FXML
    private Button buy1Button;
    @FXML
    private Button buy2Button;
    @FXML
    private Button buy3Button;
    @FXML
    private Button buy4Button;
    @FXML
    private Button buy5Button;
    @FXML
    private Button exitButton;

    private final FactionService factionService = new FactionService();

    private final Image image = new Image(getClass().getResource("/images/charactericon.png").toExternalForm());

    public GuildHallScreenController(GameEnvironment gameEnvironment) { super(gameEnvironment); }

    @Override
    protected String getFxmlFile() {
        return "/fxml/guild_hall.fxml";
    }

    @Override
    protected String getName() {
        return "Guild Hall Screen";
    }

    /**
     * Sets up the Guild Hall window GUI
     *
     * Initializes buy and character buttons.
     * Sets the labels for each purchasable character including,
     * name, stamina, pay, rarity, perception and hiring cost.
     */

    @FXML
    public void initialize() {
        List<Button> characterButtons = List.of(character1Button, character2Button, character3Button, character4Button, character5Button);
        List<Button> buyButtons = List.of(buy1Button, buy2Button, buy3Button, buy4Button, buy5Button);
        List<Label> nameLabels = List.of(name1Label, name2Label, name3Label, name4Label, name5Label);
        List<Label> staminaLabels = List.of(stamina1Label, stamina2Label, stamina3Label, stamina4Label, stamina5Label);
        List<Label> rarityLabels = List.of(rarity1Label, rarity2Label, rarity3Label, rarity4Label, rarity5Label);
        List<Label> perceptionLabels = List.of(perception1Label, perception2Label, perception3Label, perception4Label, perception5Label);
        List<Label> payLabels = List.of(pay1Label, pay2Label, pay3Label, pay4Label, pay5Label);
        List<Label> hiringCostLabels = List.of(hiringCost1Label, hiringCost2Label, hiringCost3Label, hiringCost4Label, hiringCost5Label);

        for (int i = 0; i < characterButtons.size(); i++) {
            Character[] shopCharacters = getGameEnvironment().getGuildHall().getAvailableCharacters();
            Character character = shopCharacters[i];
            ImageView imageView = new ImageView(image);
            imageView.setFitHeight(50);
            imageView.setFitWidth(50);
            characterButtons.get(i).setGraphic(imageView);

            if (character == null) {
                characterButtons.get(i).setGraphic(null);
                nameLabels.get(i).setText("Empty");
                staminaLabels.get(i).setText("");
                perceptionLabels.get(i).setText("");
                rarityLabels.get(i).setText("");
                payLabels.get(i).setText("");
                hiringCostLabels.get(i).setText("");
            }
            else {

                nameLabels.get(i).setText(character.getName());
                staminaLabels.get(i).setText("Stamina: " + character.getMaxStamina());
                perceptionLabels.get(i).setText("Perception: " + character.getPerception());
//            rarityLabels.get(i).setText("Rarity: " + character.getRarity());
                payLabels.get(i).setText("Pay: " + character.getPay());
                hiringCostLabels.get(i).setText("Hiring cost: " + character.getHiringCost());

                int index = i;
                buyButtons.get(i).setOnAction(event -> {
                    onBuyButtonClicked(character, index, characterButtons.get(index), nameLabels.get(index)
                            , staminaLabels.get(index), perceptionLabels.get(index), rarityLabels.get(index)
                            , payLabels.get(index), hiringCostLabels.get(index));
                });
            }
        }
        exitButton.setOnAction(event -> { onExitButtonClicked();});
        errorLabel.setText("");
        goldLabel.setText("Gold: " + getGameEnvironment().getGold());
    }

    /**
     * Handles interaction with buy buttons.
     *
     * Supports purchasing a character given gold is greater than hiring cost.
     *
     * @param character the character that is being bought.
     * @param index index of the character and button within the arrays / list.
     * @param characterButton the button of the character that is being purchased.
     * @param nameLabel name label of character.
     * @param staminaLabel stamina label of character.
     * @param perceptionLabel perception label of character.
     * @param rarityLabel rarity label of character.
     * @param payLabel pay label of character.
     * @param hiringCostLabel hiring cost label of character.
     */

    private void onBuyButtonClicked(Character character, int index,
                                    Button characterButton,
                                    Label nameLabel,
                                    Label staminaLabel,
                                    Label perceptionLabel,
                                    Label rarityLabel,
                                    Label payLabel,
                                    Label hiringCostLabel) {

        GameEnvironment gameEnvironment = getGameEnvironment();

        if (gameEnvironment.getGuildHall().getAvailableCharacters()[index] == null) {
            errorLabel.setText("Item already purchased");
        } else if (gameEnvironment.getGold() < character.getHiringCost()) {
            errorLabel.setText("Not enough gold!");
        }else if(gameEnvironment.getGold() - factionService.getLowestPay(gameEnvironment.getFaction()) < character.getHiringCost() ){
            errorLabel.setText("You need to pay adventurers!");
        }else if (gameEnvironment.getFaction().getParty().size() >= 5) {
            errorLabel.setText("Party full!");
        } else {
            gameEnvironment.getFactionService().addToParty(gameEnvironment.getFaction(), character);
            gameEnvironment.getGuildHall().removeCharacter(index);
            gameEnvironment.setGold(gameEnvironment.getGold() - character.getHiringCost());

            // gets rid of error message upon success.
            errorLabel.setText("");
            goldLabel.setText("Gold: " + getGameEnvironment().getGold());

            characterButton.setGraphic(null);
            nameLabel.setText("Name:");
            staminaLabel.setText("Stamina:");
            perceptionLabel.setText("Perception:");
            rarityLabel.setText("Rarity:");
            payLabel.setText("Pay:");
            hiringCostLabel.setText("Hiring cost:");
        }
    }

    /**
     * Handles interaction with exit button.
     *
     * When exit is pressed aplication moves to the faction screen and keeps guild hall state saved.
     * This prevents characters being purchased twice.
     */

    public void onExitButtonClicked() {
        getGameEnvironment().onGuildHallScreenComplete();
    }



}
