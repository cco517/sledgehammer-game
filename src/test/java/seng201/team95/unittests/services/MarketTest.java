package seng201.team95.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team95.models.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class MarketTest {
    private Market testMarket;
    private Item[] availableItems;
    private GameEnvironment gameEnvironment;
    private Faction testFaction = new Faction("Test Faction");

    @BeforeEach
    void setUpMarketTest() {
        gameEnvironment = new GameEnvironment(null);
        gameEnvironment.setFaction(testFaction);
        testMarket = new Market(gameEnvironment);
        gameEnvironment.setGold(30);
        availableItems = testMarket.getAvailableItems();
    }

    @Test
    void createShopItemsTest() {
        assertEquals(5, availableItems.length);
        for (Item item : availableItems) {
            System.out.println(item);
            assertInstanceOf(Item.class, item);
            System.out.println(item.getName());
        }
    }
    @Test
    void buyItemTest() {
        Item sword = new Item("Sword", 20, Stat.STAMINA, 20, true);
        Item potion = new Item("Potion", 20, Stat.PERCEPTION, 20, false);
        availableItems[0] = sword;
        availableItems[1] = potion;
        testMarket.buyItem(sword);
        assertEquals(10, gameEnvironment.getGold());
        assertEquals(1, testFaction.getStorage().size());
        assertEquals("Sword", testFaction.getStorage().getFirst().getName());
        testMarket.buyItem(potion);
        assertEquals(10, gameEnvironment.getGold());
        assertEquals(1, testFaction.getStorage().size());
    }

}
