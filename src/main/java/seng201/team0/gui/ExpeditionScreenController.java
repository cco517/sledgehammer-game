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



    @FXML
    public void initialize() {
        selected = false;
        List<Button> choiceButtons = List.of(choice1Button, choice2Button, choice3Button, choice4Button);
        List<ImageView> characterImages = List.of(character1ImageView, character2ImageView, character3ImageView, character4ImageView, character5ImageView);
        List<Label> nameLabels = List.of(name1Label, name2Label, name3Label, name4Label, name5Label);
        List<Label> staminaLabels = List.of(stamina1Label, stamina2Label, stamina3Label, stamina4Label, stamina5Label);

        party = getGameEnvironment().getFaction().getParty();
        Image image = new Image(getClass().getResource("/images/charactericon.png").toExternalForm());
        expeditionNumberLabel.setText("Expedition: " + String.valueOf(getGameEnvironment().getCurrentExpeditionNum()) + " / " + String.valueOf(getGameEnvironment().getMaxExpeditions()));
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

    public void onChoiceButtonClicked(Button choiceButton, EventChoice choice){
        if (! selected){
            selected = true;
            outcomeMessageLabel.setText(choice.doChoice(getGameEnvironment()));
            goldLabel.setText(String.valueOf(getGameEnvironment().getGold()));
            List<Label> staminaLabels = List.of(stamina1Label, stamina2Label, stamina3Label, stamina4Label, stamina5Label);
            for (int i = 0; i < party.size(); i++){
                staminaLabels.get(i).setText(String.valueOf(party.get(i).getStamina())+ " / "+ String.valueOf(party.get(i).getMaxStamina()));
            }
            eventLabel.setText("Press SPACE to continue");
            gridPane.requestFocus();
        }
    }

    public void onSpacePressed(){
        if (expeditionFinished) return;
        if (selected) {
           selected = false;
           outcomeMessageLabel.setText("");
           if(getGameEnvironment().getExpedition().nextEvent()){
               setNextExpedition();
           }else{
               System.out.println("Complete");
               expeditionFinished = true;
               gridPane.setOnKeyPressed(null);
               getGameEnvironment().onExpeditionScreenComplete();
           }
        }
    }

    public void setNextExpedition(){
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
