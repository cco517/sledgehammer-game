package seng201.team95.unittests.services;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team95.models.Character;
import seng201.team95.models.GameEnvironment;
import seng201.team95.models.Item;
import seng201.team95.models.Stat;
import seng201.team95.services.ItemService;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ItemTest {
    private Item testItem1;
    private Item testItem2;
    private Item testItem3;
    private final GameEnvironment gameEnvironment = new GameEnvironment(null);
    private Character testCharacter;
    private final ItemService itemService = new ItemService();

    @BeforeEach
    void setUpTestItem() {
        testCharacter = new Character("test", 0,0,0,0);
        testItem1 = new Item("Armour", 20, Stat.STAMINA, 20, true);
        testItem2 = new Item("Perception potion", 20, Stat.PERCEPTION, 20, false);
        testItem3 = new Item("Stamina potion", 20, Stat.STAMINA, 20, false);
    }
    //Will need a working implementation of item to fun these tests.
    // (Must add game environment connectivity to item class).
    @Test
    void equipTest() { //Just checks if stats are incremented properly.
        itemService.equip(testItem1, testCharacter);
        assertEquals(20, testCharacter.getMaxStamina());
        itemService.equip(testItem2, testCharacter);
        assertEquals(20, testCharacter.getPerception());
        itemService.equip(testItem3, testCharacter);
        assertEquals(40, testCharacter.getMaxStamina());
    }
    @Test
    void unequipTest() { //Just tests if stats are decremented properly.
        itemService.equip(testItem2, testCharacter);
        itemService.equip(testItem3, testCharacter);
        itemService.unequip(testItem2);
        itemService.unequip(testItem3);
        assertEquals(0, testCharacter.getPerception());
        assertEquals(0, testCharacter.getMaxStamina());
    }
}
