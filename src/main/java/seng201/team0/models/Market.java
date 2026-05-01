package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;

public class Market extends Shop {

    private Faction faction;
    private List<Item> commonItems;
    private List<Item> rareItems;
    private List<Item> epicItems;
    private List<Item> legendaryItems;
    private Item[] availableItems = new Item[5];
    private GameEnvironment gameEnvironment;

    public Market(GameEnvironment gameEnviroment) {
        super(gameEnviroment);
        this.faction = getGameEnvironment().getFaction();
    }
    @Override
    private void buy(Item item) {
        int cost = item.getPrice();
        if (getGameEnvironment().getGold() >= cost) {
            faction.addToStorage(item);
        }
        else {
            //Return error message?
        }
    }

}
