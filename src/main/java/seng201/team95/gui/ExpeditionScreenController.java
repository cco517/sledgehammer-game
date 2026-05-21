package seng201.team95.gui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import seng201.team95.models.character.Character;
import seng201.team95.models.event.choice.EventChoice;
import seng201.team95.models.GameEnvironment;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


/**
 * Controller for the Expedition screen.
 *
 * Handles the main gameplay loop where the player progresses through
 * expedition events by selecting choices, updating party status,
 * and responding to event outcomes.
 *
 * The screen manages:
 * Displaying current event and choices,
 * Updating party character stats,
 * Tracking expedition progression,
 * Detecting expedition completion.
 *
 * @author seng201 team 95
 */
public class ExpeditionScreenController extends ScreenController {

    @Override
    public String getFxmlFile() { return "/fxml/expedition.fxml"; }

    @Override
    public String getName() { return "Expedition Screen"; }

    private ArrayList<Character> party;

    private boolean selected;

    private boolean expeditionFinished = false;

    public ExpeditionScreenController(GameEnvironment gameEnvironment) { super(gameEnvironment); }

    @FXML
    private Label expeditionNumberLabel;
    @FXML
    private Label eventNumberLabel;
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


    /**
     * Initialises the expedition screen UI.
     *
     * Sets up party display, event description, choice buttons,
     * character images, and keyboard input handling for progression.
     */
    @FXML
    public void initialize() {
        selected = false;
        List<Button> choiceButtons = List.of(choice1Button, choice2Button, choice3Button, choice4Button);
        List<ImageView> characterImages = List.of(character1ImageView, character2ImageView, character3ImageView, character4ImageView, character5ImageView);
        List<Label> nameLabels = List.of(name1Label, name2Label, name3Label, name4Label, name5Label);
        List<Label> staminaLabels = List.of(stamina1Label, stamina2Label, stamina3Label, stamina4Label, stamina5Label);

        party = getGameEnvironment().getFaction().getParty();
        Image image = new Image(Objects.requireNonNull(getClass().getResource("/images/charactericon.png")).toExternalForm());
        expeditionNumberLabel.setText("Expedition: " + String.valueOf(getGameEnvironment().getCurrentExpeditionNum()) + " / " + String.valueOf(getGameEnvironment().getMaxExpeditions()));
        eventNumberLabel.setText("Event: " + String.valueOf(getGameEnvironment().getExpedition().getCurrentNumOfEvent()) + " / " + String.valueOf(getGameEnvironment().getExpedition().getTotalNumOfEvents()));
        eventLabel.setText(getGameEnvironment().getExpedition().getCurrentEvent().getEventDescription());
        goldLabel.setText(String.valueOf(getGameEnvironment().getGold()));

        for (int i = 0; i < party.size(); i++){
            nameLabels.get(i).setText(party.get(i).getName());
            staminaLabels.get(i).setText(String.valueOf(party.get(i).getStamina())+ " / "+ String.valueOf(party.get(i).getMaxStamina()));
            characterImages.get(i).setImage(image);
            characterImages.get(i).setFitHeight(50);
            characterImages.get(i).setFitWidth(50);
        }
        for (int i = 0; i < choiceButtons.size(); i++){
            choiceButtons.get(i).setText(getGameEnvironment().getExpedition().getCurrentEvent().getChoices().get(i).getDescription());
            int index = i;
            choiceButtons.get(i).setOnAction(event -> {
                onChoiceButtonClicked(choiceButtons.get(index), getGameEnvironment().getExpedition().getCurrentEvent().getChoices().get(index));
            });
        }
        gridPane.setFocusTraversable(true);
        gridPane.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case SPACE -> onSpacePressed();
            }
        });
    }

    /**
     * Handles when the player selects an event choice.
     *
     * Applies the effects of the selected choice, updates UI elements
     * such as gold and stamina values, and prompts the player to continue.
     *
     * @param choiceButton the button that was clicked
     * @param choice the selected event choice to execute
     */
    public void onChoiceButtonClicked(Button choiceButton, EventChoice choice){
        if (! selected){
            selected = true;
            outcomeMessageLabel.setText(choice.doChoice(getGameEnvironment()));
            goldLabel.setText(String.valueOf(getGameEnvironment().getGold()));
            List<Label> staminaLabels = List.of(stamina1Label, stamina2Label, stamina3Label, stamina4Label, stamina5Label);
            for (int i = 0; i < party.size(); i++){
                staminaLabels.get(i).setText(party.get(i).getStamina()+ " / "+ party.get(i).getMaxStamina());
            }
            eventLabel.setText("Press SPACE to continue");
        }
        gridPane.requestFocus();
    }


    /**
     * Handles SPACE key input to progress the expedition.
     *
     * Advances to the next event if available, or ends the expedition
     * if all events have been completed.
     */
    public void onSpacePressed(){

        if (expeditionFinished) return;

        if (selected) {
           selected = false;
           outcomeMessageLabel.setText("");
           if(getGameEnvironment().getExpedition().nextEvent()){
               setNextExpedition();
           }else{
               expeditionFinished = true;
               gridPane.setOnKeyPressed(null);
               getGameEnvironment().onExpeditionScreenComplete();
           }
        }
    }

    /**
     * Updates the screen to display the next expedition event.
     *
     * Refreshes the event description and choice buttons based on
     * the current event in the expedition.
     */
    public void setNextExpedition(){
        eventNumberLabel.setText("Event: " + String.valueOf(getGameEnvironment().getExpedition().getCurrentNumOfEvent()) + " / " + String.valueOf(getGameEnvironment().getExpedition().getTotalNumOfEvents()));
        eventLabel.setText(getGameEnvironment().getExpedition().getCurrentEvent().getEventDescription());
        List<Button> choiceButtons = List.of(choice1Button, choice2Button, choice3Button, choice4Button);

        for (int i = 0; i < choiceButtons.size(); i++) {
            choiceButtons.get(i).setText(getGameEnvironment().getExpedition().getCurrentEvent().getChoices().get(i).getDescription());
            int index = i;
            choiceButtons.get(i).setOnAction(event -> {
                onChoiceButtonClicked(choiceButtons.get(index), getGameEnvironment().getExpedition().getCurrentEvent().getChoices().get(index));
            });
        }
    }

}
