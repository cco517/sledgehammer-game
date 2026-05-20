package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import seng201.team0.models.*;
import seng201.team0.models.Character;
import seng201.team0.services.FactionService;

import java.util.List;
import java.util.Objects;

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

    private FactionService factionService = getGameEnvironment().getFactionService();
    private Faction faction = getGameEnvironment().getFaction();
    private Character selectedCharacter = null;
    private Item currentItem = null;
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

    @FXML
    public void initialize() {
        List<Button> partyButtons = List.of(party1Button, party2Button, party3Button, party4Button, party5Button);
        List<Button> reserveButtons = List.of(reserve1Button, reserve2Button, reserve3Button, reserve4Button, reserve5Button);
        List<Button> inventoryButtons = List.of(inv1Button, inv2Button, inv3Button, inv4Button, inv5Button, inv6Button, inv7Button, inv8Button, inv9Button, inv10Button);
        List<Label> partyNameLabels = List.of(partyName1Label, partyName2Label, partyName3Label, partyName4Label, partyName5Label);
        List<Label> reserveNameLabels = List.of(resName1Label, resName2Label, resName3Label, resName4Label, resName5Label);

        for (int i = 0; i < faction.getParty().size(); i++) {
            // Sets the images for the buttons who have characters.
            ImageView imageView = new ImageView(characterImage);
            imageView.setFitHeight(50);
            imageView.setFitWidth(50);
            partyButtons.get(i).setGraphic(imageView);
            partyNameLabels.get(i).setText(faction.getParty().get(i).getName());
            int index = i;
            partyButtons.get(i).setOnAction(event -> onPartyButtonPressed(partyButtons, partyNameLabels, index));
        }
        for (int i = 0; i < faction.getReserves().size(); i++) {
            // Sets the images for the buttons who have characters.
            ImageView imageView = new ImageView(characterImage);
            imageView.setFitHeight(50);
            imageView.setFitWidth(50);
            reserveButtons.get(i).setGraphic(imageView);
            reserveNameLabels.get(i).setText(faction.getReserves().get(i).getName());
            int index = i;
            reserveButtons.get(i).setOnAction(event -> onReservesButtonPressed(reserveButtons, reserveNameLabels, index));
        }
        for (int i = 0; i < faction.getStorage().size(); i++) {
            final int index = i;
            if (faction.getStorage().get(i) != null) {
                inventoryButtons.get(i).setText(faction.getStorage().get(i).getName());
            }
            reserveButtons.get(i).setOnAction(event -> onInventoryButtonPressed(inventoryButtons, index));
        }
        itemUseButton.setOnAction(event -> onUseButtonClicked(itemUseButton));
        retireButton.setOnAction(event -> onRetireButtonClicked(retireButton));
        marketButton.setOnAction(event -> {onMarketButtonClicked();});
        guildHallButton.setOnAction(event -> {onGuildHallButtonClicked();});

        goldLabel.setText("Gold: " + getGameEnvironment().getGold());
        factionNameLabel.setText("Faction name: " + getGameEnvironment().getFaction().getName());

        locationComboBox.getItems().addAll(Area.MOON, Area.PLANET, Area.SHIP);
    }

    private void onPartyButtonPressed(List<Button> partyButtons, List<Label> partyLabels, int index) {

        Character clicked = faction.getParty().get(index);

        if (Objects.equals(selectedCharacter, clicked)) {

            selectedCharacter = null;

            selectedCharacterExpeditionsLabel.setText("Expeditions:");
            selectedCharacterNameLabel.setText("Name:");
            selectedCharacterPayLabel.setText("Pay:");
            selectedCharacterStaminaLabel.setText("Stamina:");
            selectedCharacterPerceptionLabel.setText("Perception:");
            selectedCharacterHeldItemLabel.setText("Held Item:");
            partyButtons.get(index).setStyle("");

            return;
        }

        factionService.swap(faction, clicked, selectedCharacter);
        selectedCharacter = clicked;

        selectedCharacterExpeditionsLabel.setText("Expeditions: " + selectedCharacter.getExpeditionsInRow());
        selectedCharacterNameLabel.setText(selectedCharacter.getName());
        selectedCharacterPayLabel.setText("Pay: " + selectedCharacter.getPay());
        selectedCharacterStaminaLabel.setText("Stamina: " + selectedCharacter.getStamina() + "/" + selectedCharacter.getMaxStamina());
        selectedCharacterPerceptionLabel.setText("Perception: " + selectedCharacter.getPerception());

        partyButtons.get(index).setStyle("-fx-background-color: #bf1d22; -fx-background-radius: 6;");

        if (selectedCharacter.getHeldItem() != null) {
            selectedCharacterHeldItemLabel.setText("Held Item: " + selectedCharacter.getHeldItem().getName());
        } else {
            selectedCharacterHeldItemLabel.setText("Held Item: None");
        }

        ImageView imageView = new ImageView(characterImage);
        imageView.setFitWidth(30);
        imageView.setFitHeight(30);
        imageView.setPreserveRatio(true);

        partyButtons.get(index).setGraphic(imageView);
        partyLabels.get(index).setText(clicked.getName());
        acceptButton.setOnAction(event -> { onAcceptButtonClicked(); });
    }

    private void onReservesButtonPressed(List<Button> reserveButtons, List<Label> reserveLabels, int index) {

        Character clicked = faction.getReserves().get(index);

        if (Objects.equals(selectedCharacter, clicked)) {

            selectedCharacter = null;

            selectedCharacterExpeditionsLabel.setText("Expeditions:");
            selectedCharacterNameLabel.setText("Name:");
            selectedCharacterPayLabel.setText("Pay:");
            selectedCharacterStaminaLabel.setText("Stamina:");
            selectedCharacterPerceptionLabel.setText("Perception:");
            selectedCharacterHeldItemLabel.setText("Held Item:");

            reserveButtons.get(index).setStyle("");

            return;
        }

        factionService.swap(faction, clicked, selectedCharacter);
        selectedCharacter = clicked;

        selectedCharacterExpeditionsLabel.setText("Expeditions: " + selectedCharacter.getExpeditionsInRow());
        selectedCharacterNameLabel.setText(selectedCharacter.getName());
        selectedCharacterPayLabel.setText("Pay: " + selectedCharacter.getPay());
        selectedCharacterStaminaLabel.setText("Stamina: " + selectedCharacter.getStamina() + "/" + selectedCharacter.getMaxStamina());
        selectedCharacterPerceptionLabel.setText("Perception: " + selectedCharacter.getPerception());

        reserveButtons.get(index).setStyle("-fx-background-color: #bf1d22; -fx-background-radius: 6;");

        if (selectedCharacter.getHeldItem() != null) {
            selectedCharacterHeldItemLabel.setText("Held Item: " + selectedCharacter.getHeldItem().getName());
        } else {
            selectedCharacterHeldItemLabel.setText("Held Item: None");
        }

        ImageView imageView = new ImageView(characterImage);
        imageView.setFitWidth(30);
        imageView.setFitHeight(30);
        imageView.setPreserveRatio(true);

        reserveButtons.get(index).setGraphic(imageView);
        reserveLabels.get(index).setText(clicked.getName());
    }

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

    private void onUseButtonClicked(Button itemUseButton) {
        factionService.useItem(currentItem, selectedCharacter, faction);
        currentItem = null;
        selectedItemNameLabel.setText("Name:");
        selectedItemStatBoostLabel.setText("Stat boost:");
        selectedItemStatTypeLabel.setText("Stat type:");
        selectedItemEquippableLabel.setText("Equippable:");
    }
    private void onRetireButtonClicked(Button retireButton) {
        if (selectedCharacter != null) {
            factionService.retire(faction, selectedCharacter);
        }
    }
    private void onMarketButtonClicked() {
        getGameEnvironment().onMarketButtonClicked();
    }
    private void onGuildHallButtonClicked() {
        getGameEnvironment().onGuildHallButtonClicked();
    }
    private void onAcceptButtonClicked() {
        if (locationComboBox.getValue() != null) {
            getGameEnvironment().onFactionScreenComplete((Area) locationComboBox.getValue());
        }
        else {
            errorMessageLabel.setText("Select area");
        }
    }
}




