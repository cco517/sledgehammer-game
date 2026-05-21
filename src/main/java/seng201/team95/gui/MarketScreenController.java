package seng201.team95.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team95.models.GameEnvironment;
import seng201.team95.models.item.Item;
import seng201.team95.services.FactionService;

import java.util.List;

/**
 * Controller for the Market screen.
 *
 * Manages interactions with the Market object including purchasing items,
 * adding purchased items to inventory and updating gold.
 *
 * This screen is responsible for:
 * - Displaying purchasable items,
 * - Initializing the buy and item buttons,
 * - Initializing the items name in the item button.
 * - Updating other statistics such as,
 *   rarity, cost, statType, statIncrease and equippable status.
 *
 * @author seng201 team 95
 */
public class MarketScreenController extends ScreenController {

    @FXML
    private Label goldLabel;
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
    private Label statIncrease1Label;
    @FXML
    private Label statIncrease2Label;
    @FXML
    private Label statIncrease3Label;
    @FXML
    private Label statIncrease4Label;
    @FXML
    private Label statIncrease5Label;
    @FXML
    private Label statType1Label;
    @FXML
    private Label statType2Label;
    @FXML
    private Label statType3Label;
    @FXML
    private Label statType4Label;
    @FXML
    private Label statType5Label;
    @FXML
    private Label equippable1Label;
    @FXML
    private Label equippable2Label;
    @FXML
    private Label equippable3Label;
    @FXML
    private Label equippable4Label;
    @FXML
    private Label equippable5Label;
    @FXML
    private Label cost1Label;
    @FXML
    private Label cost2Label;
    @FXML
    private Label cost3Label;
    @FXML
    private Label cost4Label;
    @FXML
    private Label cost5Label;
    @FXML
    private Label errorLabel;
    @FXML
    private Button displayItem1Button;
    @FXML
    private Button displayItem2Button;
    @FXML
    private Button displayItem3Button;
    @FXML
    private Button displayItem4Button;
    @FXML
    private Button displayItem5Button;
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

    public MarketScreenController(GameEnvironment gameEnvironment) {
        super(gameEnvironment);
    }

    private final FactionService factionService = new FactionService();

    @Override
    protected String getFxmlFile() {
        return "/fxml/market.fxml";
    }

    @Override
    protected String getName() {
        return "Market Screen";
    }

    /**
     * Sets up the Market window GUI
     *
     * Initializes buy and item buttons.
     * Sets the labels for the items statistics such as,
     * rarity, statType, statIncrease, equippable and cost.
     */
    @FXML
    public void initialize() {
        List<Button> itemButtons = List.of(displayItem1Button, displayItem2Button, displayItem3Button, displayItem4Button, displayItem5Button);
        List<Button> buyButtons = List.of(buy1Button, buy2Button, buy3Button, buy4Button, buy5Button);
        List<Label> rarityLabels = List.of(rarity1Label, rarity2Label, rarity3Label, rarity4Label, rarity5Label);
        List<Label> statTypeLabels = List.of(statType1Label, statType2Label, statType3Label, statType4Label, statType5Label);
        List<Label> statIncreaseLabels = List.of(statIncrease1Label, statIncrease2Label, statIncrease3Label, statIncrease4Label, statIncrease5Label);
        List<Label> equippableLabels = List.of(equippable1Label, equippable2Label, equippable3Label, equippable4Label, equippable5Label);
        List<Label> costLabels = List.of(cost1Label, cost2Label, cost3Label, cost4Label, cost5Label);


        for (int i = 0; i < itemButtons.size() ; i++) {
            Item[] shopItems = getGameEnvironment().getMarket().getAvailableItems();
            Item item = shopItems[i];

            if (item == null) {
                itemButtons.get(i).setText("");
                rarityLabels.get(i).setText("");
                statTypeLabels.get(i).setText("");
                statIncreaseLabels.get(i).setText("");
                equippableLabels.get(i).setText("");
                costLabels.get(i).setText("");
            } else {
                itemButtons.get(i).setText(item.getName());
                rarityLabels.get(i).setText("Rarity: " + item.getRarity());
                statTypeLabels.get(i).setText("Stat type: " + item.getStatType());
                statIncreaseLabels.get(i).setText("Stat increase: " + item.getStatIncrease());
                equippableLabels.get(i).setText("Equippable: " + item.getEquippableStatus());
                costLabels.get(i).setText("Cost: " + item.getPrice());

                int index = i;
                buyButtons.get(i).setOnAction(event -> {
                    onBuyButtonClicked(item, index, itemButtons.get(index),
                            rarityLabels.get(index), statTypeLabels.get(index),
                            statIncreaseLabels.get(index), equippableLabels.get(index),
                            costLabels.get(index));
                });
            }
            exitButton.setOnAction(event -> {
                onExitButtonClicked();
            });
            errorLabel.setText("");
            goldLabel.setText("Gold: " + getGameEnvironment().getGold());
        }
    }

    /**
     * Handles interaction with the buy buttons.
     *
     * Supports purchasing an item then adding it to inventory if,
     * gold is greater than item cost.
     *
     * @param item the item being purchased.
     * @param i the index of the item within the array.
     * @param itemButton button of the item.
     * @param rarityLabel rarity label of the item.
     * @param statTypeLabel statType label of the item.
     * @param statIncreaseLabel statIncrease label of the item.
     * @param equippableLabel equippable status label of the item.
     * @param costLabel cost label of the item.
     */
    private void onBuyButtonClicked(Item item,
                                    int i,
                                    Button itemButton,
                                    Label rarityLabel,
                                    Label statTypeLabel,
                                    Label statIncreaseLabel,
                                    Label equippableLabel,
                                    Label costLabel)
    {
        GameEnvironment gameEnvironment = getGameEnvironment();

        if (gameEnvironment.getMarket().getAvailableItems()[i] == null) {
            errorLabel.setText("Item already purchased");
        } else if (gameEnvironment.getGold() < item.getPrice()) {
            errorLabel.setText("Not enough gold!");
        }else if (getGameEnvironment().getFaction().getStorage().size() >= 10) {
            errorLabel.setText("Storage full!");
        } else if(gameEnvironment.getGold() - factionService.getLowestPay(gameEnvironment.getFaction()) < item.getPrice() ){
            errorLabel.setText("You need to pay adventurers!");
        }else {
            gameEnvironment.getFactionService().addToStorage(gameEnvironment.getFaction(), item);
            gameEnvironment.getMarket().removeItem(i);
            gameEnvironment.setGold(gameEnvironment.getGold() - item.getPrice());

            // gets rid of error message upon success.
            errorLabel.setText("");
            goldLabel.setText("Gold: " + getGameEnvironment().getGold());

            itemButton.setText("");
            rarityLabel.setText("Rarity:");
            statIncreaseLabel.setText("Stat increase:");
            statTypeLabel.setText("Stat type:");
            equippableLabel.setText("Equippable:");
            costLabel.setText("Cost:");
            }
    }

    /**
     * Handles interaction with exit button.
     *
     * When exit is pressed application moves to the faction screen and keeps market state saved.
     * This prevents items being purchased twice.
     */
    private void onExitButtonClicked() {
        getGameEnvironment().onMarketScreenComplete();
    }
}
