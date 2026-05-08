package seng201.team0.unittests.services;

import seng201.team0.models.Character;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.GameEnvironment;
import seng201.team0.models.Item;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;


public class CharacterTest {
    private Character testCharacter;
    private final GameEnvironment gameEnvironment = new GameEnvironment();

    @BeforeEach
    void setUpTestCharacter() {
        testCharacter = new Character("tester", 30, 30, 20, 20);
    }

    @Test
    void decreaseStaminaTest() {
        assertEquals(30, testCharacter.getStamina());
        testCharacter.decreaseStamina(30);
        assertEquals(0, testCharacter.getStamina());
        testCharacter.decreaseStamina(10);
        assertEquals(0, testCharacter.getStamina());
    }
    @Test
    void decreaseMaxStaminaTest() {
        assertEquals(30, testCharacter.getMaxStamina());
        testCharacter.decreaseMaxStamina(10);
        assertEquals(20, testCharacter.getMaxStamina());
        assertEquals(20, testCharacter.getStamina());
        testCharacter.decreaseMaxStamina(30);
        assertEquals(0, testCharacter.getMaxStamina());
        assertEquals(0, testCharacter.getStamina());
    }
    @Test
    void increaseStaminaTest() {
        assertEquals(30, testCharacter.getStamina());
        testCharacter.increaseStamina(30);
        assertEquals(30, testCharacter.getStamina());
        assertEquals(30, testCharacter.getMaxStamina());
        testCharacter.decreaseStamina(30);
        testCharacter.increaseStamina(20);
        assertEquals(20, testCharacter.getStamina());
        assertEquals(30, testCharacter.getMaxStamina());
    }
    @Test
    void increaseMaxStaminaTest() {
        testCharacter.increaseMaxStamina(10);
        assertEquals(40, testCharacter.getMaxStamina());
        assertEquals(40, testCharacter.getStamina());
        testCharacter.decreaseStamina(20);
        testCharacter.increaseMaxStamina(10);
        assertEquals(50, testCharacter.getMaxStamina());
        assertEquals(30, testCharacter.getStamina());
    }
    @Test
    void PerceptionTest() {
        assertEquals(30, testCharacter.getPerception());
        testCharacter.increasePerception(10);
        assertEquals(40, testCharacter.getPerception());
        testCharacter.decreasePerception(10);
        assertEquals(30, testCharacter.getPerception());
        testCharacter.decreasePerception(50);
        assertEquals(0, testCharacter.getPerception());
    }
    @Test
    void setEquipmentTest() {
        assertEquals(null, testCharacter.getHeldItem());
        testCharacter.setEquipment(new Item("Sword", 10, "stamina", 20, true, gameEnvironment));
        assertEquals("Sword", testCharacter.getHeldItem().getName());
        assertEquals(50, testCharacter.getMaxStamina());
        testCharacter.setEquipment(new Item("Shield", 10, "perception", 20, true, gameEnvironment));
        assertEquals("Sword", testCharacter.getHeldItem().getName());
        assertEquals(50, testCharacter.getMaxStamina());
        testCharacter.setEquipment(new Item("Stamina potion", 10, "stamina", 20, false, gameEnvironment));
        assertEquals(70, testCharacter.getMaxStamina());
    }
    @Test
    void removeEquipment() {
        testCharacter.removeEquipment();
        assertNull(testCharacter.getHeldItem());
        testCharacter.setEquipment(new Item("Sword", 10, "stamina", 20, true, gameEnvironment));
        assertEquals(50, testCharacter.getMaxStamina());
        testCharacter.setEquipment(new Item("Stamina potion", 20, "stamina", 20, false, gameEnvironment));
        assertEquals(70, testCharacter.getMaxStamina());
        testCharacter.removeEquipment();
        assertNull(testCharacter.getHeldItem());
        assertEquals(50, testCharacter.getMaxStamina());
        testCharacter.removeTempItems();
        assertEquals(30, testCharacter.getMaxStamina());
    }
    @Test
    void expeditionsTest() {
        assertEquals(0, testCharacter.getExpeditionsInRow());
        testCharacter.increaseExpeditions();
        assertEquals(1, testCharacter.getExpeditionsInRow());
        testCharacter.resetExpeditions();
        assertEquals(0, testCharacter.getExpeditionsInRow());
    }
}
