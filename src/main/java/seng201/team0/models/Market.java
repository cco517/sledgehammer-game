package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;

public class Market extends Shop {

    private final Faction faction;
    private Item[] availableItems = new Item[5];

    public Market(GameEnvironment gameEnviroment) {
        super(gameEnviroment);
        this.faction = getGameEnvironment().getFaction();
        getItem(availableItems);
    }
    private void buyItem(Item item) {
        int cost = item.getPrice();
        if (getGameEnvironment().getGold() >= cost) {
            faction.addToStorage(item);
            getGameEnvironment().setGold(getGameEnvironment().getGold() - item.getPrice());
            //Do not replace the item for balance reasons?
        } else {
            System.out.printf("%s could not be purchased, insufficient funds.", item);
        }
    }
    private void getItem(Item[] availableItems) {
        Rarity rarity = getRarity();
        for (int i = 0; i < availableItems.length; i++) {
            Item item = getItem(rarity);
            availableItems[i] = item;
        } //Should we return the list of items
    }

}
