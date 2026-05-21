package seng201.team95.models.shop;

import seng201.team95.models.Faction;
import seng201.team95.models.GameEnvironment;
import seng201.team95.models.Rarity;
import seng201.team95.models.item.Item;
import seng201.team95.services.FactionService;

import java.util.Arrays;

/**
 * Market represents the in game shop where players can purchase items.
 *
 * The shop generates a random selection of items when created and allows
 * players to buy items using gold.
 *
 * Purchased items are added to faction storage and removed from the shop.
 *
 * @author seng201 team 95
 */
public class Market extends Shop {

    private final Faction faction;
    private final FactionService factionService;
    private Item[] availableItems = new Item[5];

    /**
     * Creates a market linked to game environment and generates characters.
     *
     * @param gameEnviroment current GameEnvironment preserves game state
     */
    public Market(GameEnvironment gameEnviroment) {
        super(gameEnviroment);
        this.faction = getGameEnvironment().getFaction();
        this.factionService = getGameEnvironment().getFactionService();
        createShopItems(availableItems);
    }

    /**
     * Purchases an item if the faction has enough gold.
     *
     * The item is added to faction storage, gold is removed,
     * and the purchased item is removed from the market.
     *
     * @param item item being purchased
     */
    public void buyItem(Item item) {
        int cost = item.getPrice();
        if (getGameEnvironment().getGold() >= cost) {
            factionService.addToStorage(faction, item);
            getGameEnvironment().setGold(getGameEnvironment().getGold() - item.getPrice());
            int index = Arrays.asList(availableItems).indexOf(item);
            availableItems[index] = null;
            //Do not replace the item.
        }
    }

    /**
     * Fills the available item array with randomly generated items.
     *
     * @param availableItems array storing generated items
     */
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
