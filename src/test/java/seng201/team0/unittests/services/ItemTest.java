package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Character;
import seng201.team0.models.Item;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ItemTest {
    private Item testItem1;
    private Item testItem2;
    Character testCharacter = new Character("test", 0,0,0,0);
    @BeforeEach
    void setUpTestItem() {
        testItem1 = new Item("Armour", 20, "stamina", 20, true);
        testItem2 = new Item("Goggles", 20, "perception", 20, true);
    }
    //Will need a working implementation of item to fun these tests.
    // (Must add game environment connectivity to item class).
    @Test
    void useTest() {
        testItem1.use();
        testItem2.use();
        testItem1.setCharacter(testCharacter);


    }
}
