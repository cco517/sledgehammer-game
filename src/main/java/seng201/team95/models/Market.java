package seng201.team95.models;

import seng201.team95.services.FactionService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Market extends Shop {

    private final Faction faction;
    private final FactionService factionService;
    private Item[] availableItems = new Item[5];

    public Market(GameEnvironment gameEnviroment) {
        super(gameEnviroment);
        this.faction = getGameEnvironment().getFaction();
        this.factionService = getGameEnvironment().getFactionService();
        createShopItems(availableItems);
    }
    public void buyItem(Item item) {
        int cost = item.getPrice();
        if (getGameEnvironment().getGold() >= cost) {
            factionService.addToStorage(faction, item);
            getGameEnvironment().setGold(getGameEnvironment().getGold() - item.getPrice());
            int index = Arrays.asList(availableItems).indexOf(item);
            availableItems[index] = null;
            //Do not replace the item.
        } else {
            System.out.printf("%s could not be purchased, insufficient funds.", item.getName());
        }
    }
    public void createShopItems(Item[] availableItems) {
        Rarity rarity;
        for (int i = 0; i < availableItems.length; i++) {
            rarity = getRarity();
            Item item = getItem(rarity);
            availableItems[i] = item;
        }
    }
    public void removeItem(int index) { availableItems[index] = null; }

    public Item[] getAvailableItems() { return availableItems; }

}
