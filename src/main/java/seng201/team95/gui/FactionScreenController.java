package seng201.team95.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import seng201.team95.exceptions.FactionException;
import seng201.team95.models.*;
import seng201.team95.models.character.Character;
import seng201.team95.models.item.Item;
import seng201.team95.services.FactionService;

import java.util.List;
import java.util.Objects;


/**
 * Controller for the Faction screen.
 *
 * Manages party and reserve character selection, inventory interaction,
 * item usage, and navigation to other game screens such as the Market,
 * Guild Hall, and Expedition setup.
 *
 * This screen is responsible for:
 * - Displaying party and reserve members
 * - Handling character swapping and retirement
 * - Managing inventory item selection and usage
 * - Displaying selected character and item details
 *
 * @author seng201 team 95
 */
public class FactionScreenController extends ScreenController {

    @FXML
    private Label errorMessageLabel;
    @FXML
    private Label factionNameLabel;
    @FXML
    private Label goldLabel;
    @FXML
    private Label selectedCharacterNameLabel;
    @FXML
    private Label selectedCharacterStaminaLabel;
    @FXML
    private Label selectedCharacterPerceptionLabel;
    @FXML
    private Label selectedCharacterPayLabel;
    @FXML
    private Label selectedCharacterHeldItemLabel;
    @FXML
    private Label selectedCharacterExpeditionsLabel;
    @FXML
    private Label selectedItemNameLabel;
    @FXML
    private Label selectedItemStatBoostLabel;
    @FXML
    private Label selectedItemStatTypeLabel;
    @FXML
    private Label selectedItemEquippableLabel;
    @FXML
    private Label partyName1Label;
    @FXML
    private Label partyName2Label;
    @FXML
    private Label partyName3Label;
    @FXML
    private Label partyName4Label;
    @FXML
    private Label partyName5Label;
    @FXML
    private Label resName1Label;
    @FXML
    private Label resName2Label;
    @FXML
    private Label resName3Label;
    @FXML
    private Label resName4Label;
    @FXML
    private Label resName5Label;
    @FXML
    private Button party1Button;
    @FXML
    private Button party2Button;
    @FXML
    private Button party3Button;
    @FXML
    private Button party4Button;
    @FXML
    private Button party5Button;
    @FXML
    private Button reserve1Button;
    @FXML
    private Button reserve2Button;
    @FXML
    private Button reserve3Button;
    @FXML
    private Button reserve4Button;
    @FXML
    private Button reserve5Button;
    @FXML
    private Button inv1Button;
    @FXML
    private Button inv2Button;
    @FXML
    private Button inv3Button;
    @FXML
    private Button inv4Button;
    @FXML
    private Button inv5Button;
    @FXML
    private Button inv6Button;
    @FXML
    private Button inv7Button;
    @FXML
    private Button inv8Button;
    @FXML
    private Button inv9Button;
    @FXML
    private Button inv10Button;
    @FXML
    private Button retireButton;
    @FXML
    private Button itemUseButton;
    @FXML
    private Button marketButton;
    @FXML
    private Button guildHallButton;
    @FXML
    private Button acceptButton;
    @FXML
    private ComboBox locationComboBox;
    @FXML
    private Label retireMessageLabel;

    private final FactionService factionService = getGameEnvironment().getFactionService();

    private final Faction faction = getGameEnvironment().getFaction();

    private Character selectedCharacter = null;

    private Item currentItem = null;

    private Button selectedButton;

    private final Image characterImage =
            new Image(Objects.requireNonNull(getClass()
                    .getResourceAsStream("/images/charactericon.png")));

    public FactionScreenController(GameEnvironment gameEnvironment) {
        super(gameEnvironment);
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/faction_screen.fxml";
    }

    @Override
    protected String getName() {
        return "Faction Screen";
    }

    /**
     * Initialises the faction screen UI.
     *
     * Sets up party, reserve, and inventory buttons,
     * loads character images, and configures event handlers
     * for all interactive UI components.
     */
    @FXML
    public void initialize() {
        List<Button> partyButtons = List.of(party1Button, party2Button, party3Button, party4Button, party5Button);
        List<Button> reserveButtons = List.of(reserve1Button, reserve2Button, reserve3Button, reserve4Button, reserve5Button);
        List<Button> inventoryButtons = List.of(inv1Button, inv2Button, inv3Button, inv4Button, inv5Button, inv6Button, inv7Button, inv8Button, inv9Button, inv10Button);
        List<Label> partyNameLabels = List.of(partyName1Label, partyName2Label, partyName3Label, partyName4Label, partyName5Label);
        List<Label> reserveNameLabels = List.of(resName1Label, resName2Label, resName3Label, resName4Label, resName5Label);

        for (int i = 0; i < partyButtons.size(); i++) {
            // Sets the images for the buttons who have characters.

            int index = i;

            if (i < faction.getParty().size()){
                ImageView imageView = new ImageView(characterImage);

                imageView.setFitHeight(50);
                imageView.setFitWidth(50);

                partyButtons.get(i).setGraphic(imageView);

                partyNameLabels.get(i).setText(faction.getParty().get(i).getName());
            } else {
                partyButtons.get(i).setGraphic(null);
                partyNameLabels.get(i).setText("");
            }
            partyButtons.get(i).setOnAction(event -> onPartyButtonPressed(partyButtons, partyNameLabels, index));
        }
        for (int i = 0; i < reserveButtons.size(); i++) {
            // Sets the images for the buttons who have characters.

            int index = i;
            if(i < faction.getReserves().size()){
                ImageView imageView = new ImageView(characterImage);

                imageView.setFitHeight(50);
                imageView.setFitWidth(50);

                reserveButtons.get(i).setGraphic(imageView);

                reserveNameLabels.get(i).setText(faction.getReserves().get(i).getName());
            }else{
                reserveButtons.get(i).setGraphic(null);
                reserveNameLabels.get(i).setText("");
            }

            reserveButtons.get(i).setOnAction(event -> onReserveButtonPressed(reserveButtons, reserveNameLabels, index));
        }
        for (int i = 0; i < inventoryButtons.size(); i++) {
            final int index = i;

            if (i < faction.getStorage().size() && faction.getStorage().get(i) != null) {
                inventoryButtons.get(i).setText(faction.getStorage().get(i).getName());
            } else {
                inventoryButtons.get(i).setText("");
            }

            inventoryButtons.get(i).setOnAction(event ->
                    onInventoryButtonPressed(inventoryButtons, index)
            );
        }

        acceptButton.setOnAction(event -> { onAcceptButtonClicked();});

        itemUseButton.setOnAction(event -> onUseButtonClicked(itemUseButton, inventoryButtons));

        retireButton.setOnAction(event -> onRetireButtonClicked(partyButtons, reserveButtons, partyNameLabels, reserveNameLabels));

        marketButton.setOnAction(event -> {onMarketButtonClicked();});

        guildHallButton.setOnAction(event -> {onGuildHallButtonClicked();});

        goldLabel.setText("Gold: " + getGameEnvironment().getGold());

        factionNameLabel.setText("Faction name: " + getGameEnvironment().getFaction().getName());

        locationComboBox.getItems().addAll(Area.MOON, Area.PLANET, Area.SHIP);

        retireMessageLabel.setText(faction.getRetireMessage());
    }


    /**
     * Handles interaction with party member buttons.
     *
     * Supports selecting a character, deselecting the current selection,
     * or swapping characters between party and reserves.
     *
     * @param partyButtons list of party UI buttons
     * @param partyNameLabels list of party name labels
     * @param index index of the clicked button
     */
    private void onPartyButtonPressed(List<Button> partyButtons, List<Label> partyNameLabels, int index) {

        Character clicked = null;

        if (index < faction.getParty().size()) {
            clicked = faction.getParty().get(index);
        }

        if (selectedCharacter == null) {
            if(clicked == null){
                return;
            }

        selectedCharacter = clicked;

        clearSelectedButton(partyButtons);
        partyButtons.get(index).setStyle("-fx-background-color: #bf1d22; -fx-background-radius: 6;");
        selectedButton = partyButtons.get(index);
        updateCharacter(clicked);
        }
        else {
            if (selectedCharacter == clicked) {
                selectedCharacter = null;

                if (selectedButton != null) {
                    selectedButton.setStyle("");
                }
                selectedButton = null;

                clearSelectedCharacter();
            }
            else {
                try {
                    factionService.swap(faction, selectedCharacter, clicked);
                    clearSelectedButton(partyButtons);

                    selectedCharacter = null;

                    if (selectedButton != null) {
                        selectedButton.setStyle("");
                    }
                    selectedButton = null;
                    clearSelectedCharacter();
                    reloadPartyButtons(partyButtons, partyNameLabels);
                    reloadReserveButtons(List.of(reserve1Button, reserve2Button, reserve3Button, reserve4Button, reserve5Button),
                                         List.of(resName1Label, resName2Label, resName3Label, resName4Label, resName5Label));

                } catch (FactionException e) {
                    errorMessageLabel.setText(e.getMessage());
                }
            }
        }
    }

    private void reloadPartyButtons(List<Button> partyButtons, List<Label> partyNameLabels) {
        for (int i = 0; i < partyButtons.size(); i++) {

            if (i >= faction.getParty().size()) {

                partyButtons.get(i).setGraphic(null);
                partyNameLabels.get(i).setText("");
            }
            else {
                Character character = faction.getParty().get(i);

                ImageView imageView =
                        new ImageView(characterImage);
                imageView.setFitHeight(50);
                imageView.setFitWidth(50);
                partyButtons.get(i).setGraphic(imageView);
                partyNameLabels.get(i).setText(character.getName());
            }
        }
    }

    /**
     * Handles interaction with reserve member buttons.
     *
     * Supports selecting, deselecting, or swapping reserve characters
     * with party members.
     *
     * @param reserveButtons list of reserve UI buttons
     * @param reserveNameLabels list of reserve name labels
     * @param index index of the clicked button
     */
    private void onReserveButtonPressed(List<Button> reserveButtons, List<Label> reserveNameLabels, int index) {

        Character clicked = null;

        if (index < faction.getReserves().size()) {
            clicked = faction.getReserves().get(index);
        }

        if (selectedCharacter == null) {

            if(clicked == null) {
                return;
            }

            selectedCharacter = clicked;

            clearSelectedButton(reserveButtons);
            reserveButtons.get(index).setStyle("-fx-background-color: #bf1d22; -fx-background-radius: 6;");
            selectedButton = reserveButtons.get(index);
            updateCharacter(clicked);
        }
        else {
            if (selectedCharacter == clicked) {
                selectedCharacter = null;

                if (selectedButton != null) {
                    selectedButton.setStyle("");
                }
                selectedButton = null;

                clearSelectedCharacter();
            } else {
                try {
                    factionService.swap(faction, selectedCharacter, clicked);
                    clearSelectedButton(reserveButtons);

                    selectedCharacter = null;

                    if (selectedButton != null) {
                        selectedButton.setStyle("");
                    }
                    selectedButton = null;

                    reloadReserveButtons(reserveButtons, reserveNameLabels);
                    reloadPartyButtons(List.of(party1Button, party2Button, party3Button, party4Button, party5Button),
                                       List.of(partyName1Label, partyName2Label, partyName3Label, partyName4Label, partyName5Label));

                } catch (FactionException e) {
                    errorMessageLabel.setText(e.getMessage());
                }
            }
        }

    }

    private void reloadReserveButtons(List<Button> reserveButtons, List<Label> reserveNameLabels) {
        for (int i = 0; i < reserveButtons.size(); i++) {

            if (i >= faction.getReserves().size()) {

                reserveButtons.get(i).setGraphic(null);
                reserveNameLabels.get(i).setText("");
            }
            else {
                Character character = faction.getReserves().get(i);

                ImageView imageView =
                        new ImageView(characterImage);
                imageView.setFitHeight(50);
                imageView.setFitWidth(50);
                reserveButtons.get(i).setGraphic(imageView);
                reserveNameLabels.get(i).setText(character.getName());
            }
        }
    }

    /**
     * Handles selection of an inventory item.
     *
     * Updates the UI to display details of the selected item.
     *
     * @param inventoryButtons list of inventory buttons
     * @param index index of the selected inventory slot
     */
    private void onInventoryButtonPressed(List<Button> inventoryButtons, int index) {
        currentItem = faction.getStorage().get(index);
        if (currentItem != null) {
            selectedItemNameLabel.setText(currentItem.getName());
            selectedItemStatBoostLabel.setText("Stat boost: " + currentItem.getStatIncrease());
            selectedItemStatTypeLabel.setText("Stat type: " + currentItem.getStatType());
            selectedItemEquippableLabel.setText(String.valueOf(currentItem.getEquippableStatus()));
        } else {
            selectedItemNameLabel.setText("Name:");
            selectedItemStatBoostLabel.setText("Stat boost:");
            selectedItemStatTypeLabel.setText("Stat type:");
            selectedItemEquippableLabel.setText("Equippable:");
        }
    }

    private void clearSelectedButton(List<Button> buttons) {
        for (Button button : buttons) {
            button.setStyle("");
        }
    }

    private void clearSelectedCharacter() {
        selectedCharacterNameLabel.setText("Name:");
        selectedCharacterPayLabel.setText("Pay:");
        selectedCharacterStaminaLabel.setText("Stamina:");
        selectedCharacterPerceptionLabel.setText("Perception:");
        selectedCharacterHeldItemLabel.setText("Held Item:");
        selectedCharacterExpeditionsLabel.setText("Expeditions:");
    }

    private void updateCharacter(Character clicked) {
        selectedCharacterNameLabel.setText(clicked.getName());
        selectedCharacterPayLabel.setText("Pay: " + clicked.getPay());
        selectedCharacterStaminaLabel.setText("Stamina: " + clicked.getStamina());
        selectedCharacterPerceptionLabel.setText("Perception: " + clicked.getPerception());
        selectedCharacterExpeditionsLabel.setText("Expeditions: " + clicked.getExpeditionsInRow());

        if (clicked.getHeldItem() != null) {
            selectedCharacterHeldItemLabel.setText("Held item: " + clicked.getHeldItem().getName());
        }
        else {
            selectedCharacterHeldItemLabel.setText("Held item: None");
        }
    }

    private void updateInventoryButtons(List<Button> inventoryButtons) {
        for (int i = 0; i < inventoryButtons.size(); i++) {

            if (i >= faction.getStorage().size() || faction.getStorage().get(i) == null) {
                inventoryButtons.get(i).setText("");
                inventoryButtons.get(i).setGraphic(null);
            } else {
                Item item = faction.getStorage().get(i);
                inventoryButtons.get(i).setText(item.getName());
            }

            final int index = i;
            inventoryButtons.get(i).setOnAction(event ->
                    onInventoryButtonPressed(inventoryButtons, index)
            );
        }
    }

    /**
     * Uses the currently selected inventory item on the selected character.
     *
     * Applies item effects via the faction service, updates UI labels,
     * and refreshes the inventory and character display.
     *
     * @param itemUseButton the use item button
     * @param inventoryButtons list of inventory buttons
     */
    private void onUseButtonClicked(Button itemUseButton, List<Button> inventoryButtons) {
        factionService.useItem(currentItem, selectedCharacter, faction);
        currentItem = null;
        selectedItemNameLabel.setText("Name:");
        selectedItemStatBoostLabel.setText("Stat boost:");
        selectedItemStatTypeLabel.setText("Stat type:");
        selectedItemEquippableLabel.setText("Equippable:");
        updateInventoryButtons(inventoryButtons);
        updateCharacter(selectedCharacter);
    }

    /**
     * Retires the currently selected character from the faction.
     *
     * Removes the character from either the party or reserves,
     * updates UI elements, and refreshes both lists.
     *
     * @param partyButtons list of party buttons
     * @param reserveButtons list of reserve buttons
     * @param partyLabels list of party labels
     * @param reserveLabels list of reserve labels
     */
    private void onRetireButtonClicked(List<Button> partyButtons, List<Button> reserveButtons, List<Label> partyLabels, List<Label> reserveLabels) {
        if (selectedCharacter == null) return;

        List<Character> party = faction.getParty();
        List<Character> reserves = faction.getReserves();

        int partyIndex = party.indexOf(selectedCharacter);
        int reserveIndex = reserves.indexOf(selectedCharacter);

        if (faction.getParty().size() != 1 || !party.contains(selectedCharacter)){
            factionService.retire(faction, selectedCharacter);
            retireMessageLabel.setText(faction.getRetireMessage());
        }else{
            errorMessageLabel.setText("can't retire only adventurer");
            return;
        }

        selectedCharacter = null;
        clearSelectedCharacter();

        clearSelectedButton(partyButtons);
        clearSelectedButton(reserveButtons);

        if (partyIndex != -1 && partyIndex < partyButtons.size()) {
            partyButtons.get(partyIndex).setGraphic(null);
            partyLabels.get(partyIndex).setText("");
        }

        if (reserveIndex != -1 && reserveIndex < reserveButtons.size()) {
            reserveButtons.get(reserveIndex).setGraphic(null);
            reserveLabels.get(reserveIndex).setText("");
        }
        reloadPartyButtons(partyButtons, partyLabels);
        reloadReserveButtons(reserveButtons, reserveLabels);
    }
    private void onMarketButtonClicked() {
        getGameEnvironment().onMarketButtonClicked();
    }
    private void onGuildHallButtonClicked() {
        getGameEnvironment().onGuildHallButtonClicked();
    }

    /**
     * Confirms faction setup and starts expedition setup.
     *
     * Passes the selected location from the combo box to the game environment.
     * Displays an error message if no location is selected.
     */
    private void onAcceptButtonClicked() {
        if (locationComboBox.getValue() == null) {
            errorMessageLabel.setText("Select area");

        }else if(factionService.getTotalPay(faction) > getGameEnvironment().getGold()){
            errorMessageLabel.setText("Can't pay party $" + getGameEnvironment().getGold() + " / $" + factionService.getTotalPay(faction));
        } else if(faction.getParty().isEmpty()){
            errorMessageLabel.setText("Need hero in party");
        }else {
            getGameEnvironment().onFactionScreenComplete((Area) locationComboBox.getValue());
        }
    }
}




