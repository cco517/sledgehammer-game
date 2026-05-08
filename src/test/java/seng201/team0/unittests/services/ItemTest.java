package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Character;
import seng201.team0.models.GameEnvironment;
import seng201.team0.models.Item;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ItemTest {
    private Item testItem1;
    private Item testItem2;
    private Item testItem3;
    private final GameEnvironment gameEnvironment = new GameEnvironment();
    private Character testCharacter;

    @BeforeEach
    void setUpTestItem() {
        testCharacter = new Character("test", 0,0,0,0);
        testItem1 = new Item("Armour", 20, "stamina", 20, true, gameEnvironment);
        testItem2 = new Item("Perception potion", 20, "perception", 20, false, gameEnvironment);
        testItem3 = new Item("Stamina potion", 20, "stamina", 20, false, gameEnvironment);
    }
    //Will need a working implementation of item to fun these tests.
    // (Must add game environment connectivity to item class).
    @Test
    void equipTest() { //Just checks if stats are incremented properly.
        testItem1.equip(testCharacter);
        assertEquals(20, testCharacter.getMaxStamina());
        testItem2.equip(testCharacter);
        assertEquals(20, testCharacter.getPerception());
        testItem3.equip(testCharacter);
        assertEquals(40, testCharacter.getMaxStamina());
    }
    @Test
    void unequipTest() { //Just tests if stats are decremented properly.
        testItem2.equip(testCharacter);
        testItem3.equip(testCharacter);
        testItem2.unequip();
        testItem3.unequip();
        assertEquals(0, testCharacter.getPerception());
        assertEquals(0, testCharacter.getMaxStamina());
    }
}
