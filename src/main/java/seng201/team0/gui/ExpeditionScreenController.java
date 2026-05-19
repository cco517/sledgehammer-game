package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import seng201.team0.models.Character;
import seng201.team0.models.EventChoice;
import seng201.team0.models.GameEnvironment;

import java.util.ArrayList;
import java.util.List;

public class ExpeditionScreenController extends ScreenController {

    @Override
    public String getFxmlFile() { return "/fxml/expidetion_screen.fxml"; }

    @Override
    public String getName() { return "Expedition Screen"; }

    private ArrayList<Character> party;

    Boolean selected = false;

    public ExpeditionScreenController(GameEnvironment gameEnvironment) { super(gameEnvironment); }

    @FXML
    private Label expiditionNumberLabel;
    @FXML
    private Label eventLabel;
    @FXML
    private Label goldLabel;
    @FXML
    private Button choice1Button;
    @FXML
    private Button choice2Button;
    @FXML
    private Button choice3Button;
    @FXML
    private Button choice4Button;
    @FXML
    private Label outcomeMessageLabel;
    @FXML
    private ImageView character1ImageView;
    @FXML
    private ImageView character2ImageView;
    @FXML
    private ImageView character3ImageView;
    @FXML
    private ImageView character4ImageView;
    @FXML
    private ImageView character5ImageView;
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
    private Pane gridPane;

    List<Button> choiceButtons = List.of(choice1Button, choice2Button, choice3Button, choice4Button);
    List<ImageView> characterImages = List.of(character1ImageView, character2ImageView, character3ImageView, character4ImageView, character5ImageView);
    List<Label> nameLabels = List.of(name1Label, name2Label, name3Label, name4Label, name5Label);
    List<Label> staminaLabels = List.of(stamina1Label, stamina2Label, stamina3Label, stamina4Label, stamina5Label);

    @FXML
    public void initialize() {

        party = getGameEnvironment().getFaction().getParty();
        Image image = new Image(getClass().getResource("/images/charactericon.png").toExternalForm());
        expiditionNumberLabel.setText("Expedition: " + String.valueOf(getGameEnvironment().getCurrentExpedition()) + " / " + String.valueOf(getGameEnvironment().getMaxExpeditions()));
        eventLabel.setText(getGameEnvironment().getExpedition().getCurrentEvent().getEventDescription());
        goldLabel.setText(String.valueOf(getGameEnvironment().getGold()));

        for (int i = 0; i < party.size() - 1; i++){
            nameLabels.get(i).setText(party.get(i).getName());
            staminaLabels.get(i).setText(String.valueOf(party.get(i).getStamina())+ " / "+ String.valueOf(party.get(i).getMaxStamina()));
            characterImages.get(i).setImage(image);
            characterImages.get(i).setFitHeight(50);
            characterImages.get(i).setFitWidth(50);
        }
        for (int i = 0; i < choiceButtons.size() - 1; i++){
            choiceButtons.get(i).setText(getGameEnvironment().getExpedition().getCurrentEvent().getChoices().get(i).getDescription());
            choiceButtons.get(i).setOnAction(event -> {
                onChoiceButtonClicked(choiceButtons.get(i), getGameEnvironment().getExpedition().getCurrentEvent().getChoices().get(i));
            });
        }
        gridPane.sceneProperty().addListener((obs, oldScene, scene) -> {
            if (scene == null) return;
            scene.setOnKeyPressed(event -> {
                switch (event.getCode()) {
                    case SPACE -> onSpacePressed();
                    default -> {}
                }
            });
            scene.getRoot().requestFocus();
        });
    }

    public void onChoiceButtonClicked(Button choiceButton, EventChoice choice){
        if (! selected){
            selected = true;
            outcomeMessageLabel.setText(choice.doChoice(getGameEnvironment()));
        }
    }

    public void onSpacePressed(){
        if (selected) {
            selected = false;
            getGameEnvironment().getExpedition().nextEvent();
            for (int i = 0; i < choiceButtons.size() - 1; i++) {
                choiceButtons.get(i).setText(getGameEnvironment().getExpedition().getCurrentEvent().getChoices().get(i).getDescription());
            }
        }
    }


}
