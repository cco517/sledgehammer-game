package seng201.team95.unittests.services;

import seng201.team95.models.character.Character;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team95.models.GameEnvironment;
import seng201.team95.models.item.Item;
import seng201.team95.models.Stat;
import seng201.team95.services.CharacterService;

import static org.junit.jupiter.api.Assertions.*;


public class CharacterServiceTest {
    private Character testCharacter;
    private final GameEnvironment gameEnvironment = new GameEnvironment(null);
    private final CharacterService characterService = new CharacterService();

    @BeforeEach
    void setUpTestCharacter() {
        testCharacter = new Character("tester", 30, 30, 20, 20);
    }

    @Test
    void decreaseStaminaTest() {
        assertEquals(30, testCharacter.getStamina());
        characterService.decreaseStamina(testCharacter, 30);
        assertEquals(0, testCharacter.getStamina());
        characterService.decreaseStamina(testCharacter, 10);
        assertEquals(0, testCharacter.getStamina());
    }
    @Test
    void decreaseMaxStaminaTest() {
        assertEquals(30, testCharacter.getMaxStamina());
        characterService.decreaseMaxStamina(testCharacter, 10);
        assertEquals(20, testCharacter.getMaxStamina());
        assertEquals(20, testCharacter.getStamina());
        characterService.decreaseMaxStamina(testCharacter, 30);
        assertEquals(0, testCharacter.getMaxStamina());
        assertEquals(0, testCharacter.getStamina());
    }
    @Test
    void increaseStaminaTest() {
        assertEquals(30, testCharacter.getStamina());
        characterService.increaseStamina(testCharacter, 30);
        assertEquals(30, testCharacter.getStamina());
        assertEquals(30, testCharacter.getMaxStamina());
        characterService.decreaseStamina(testCharacter, 30);
        characterService.increaseStamina(testCharacter, 20);
        assertEquals(20, testCharacter.getStamina());
        assertEquals(30, testCharacter.getMaxStamina());
    }
    @Test
    void increaseMaxStaminaTest() {
        characterService.increaseMaxStamina(testCharacter, 10);
        assertEquals(40, testCharacter.getMaxStamina());
        assertEquals(40, testCharacter.getStamina());
        characterService.decreaseStamina(testCharacter, 20);
        characterService.increaseMaxStamina(testCharacter, 10);
        assertEquals(50, testCharacter.getMaxStamina());
        assertEquals(30, testCharacter.getStamina());
    }
    @Test
    void PerceptionTest() {
        assertEquals(30, testCharacter.getPerception());
        characterService.increasePerception(testCharacter, 10);
        assertEquals(40, testCharacter.getPerception());
        characterService.decreasePerception(testCharacter, 10);
        assertEquals(30, testCharacter.getPerception());
        characterService.decreasePerception(testCharacter, 50);
        assertEquals(0, testCharacter.getPerception());
    }
    @Test
    void setEquipmentTest() {
        assertNull(testCharacter.getHeldItem());
        characterService.setEquipment(testCharacter, new Item("Sword", 10, Stat.STAMINA, 20, true));
        assertEquals("Sword", testCharacter.getHeldItem().getName());
        assertEquals(50, testCharacter.getMaxStamina());
        assertEquals(30, testCharacter.getPerception());
        characterService.setEquipment(testCharacter, new Item("Shield", 10, Stat.PERCEPTION, 20, true));
        assertEquals("Shield", testCharacter.getHeldItem().getName());
        assertEquals(30, testCharacter.getMaxStamina());
        assertEquals(50, testCharacter.getPerception());
    }
    @Test
    void useTempItemTest() {
        characterService.useTempItem(testCharacter, new Item("Stamina potion", 10, Stat.STAMINA, 20, false));
        assertEquals(50, testCharacter.getMaxStamina());
        assertEquals("Stamina potion", testCharacter.getTempItems().get(0).getName());
    }
    @Test
    void removeEquipment() {
        characterService.removeEquipment(testCharacter);
        assertNull(testCharacter.getHeldItem());
        characterService.setEquipment(testCharacter, new Item("Sword", 10, Stat.STAMINA, 20, true));
        assertEquals(50, testCharacter.getMaxStamina());
        characterService.useTempItem(testCharacter, new Item("Stamina potion", 20, Stat.STAMINA, 20, false));
        assertEquals("Sword", testCharacter.getHeldItem().getName());
        assertEquals(70, testCharacter.getMaxStamina());
        characterService.removeEquipment(testCharacter);
        assertNull(testCharacter.getHeldItem());
        assertEquals(50, testCharacter.getMaxStamina());
        characterService.removeTempItems(testCharacter);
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

    @Test
    void retireChanceTest() {
        assertFalse(characterService.characterRetire(testCharacter));
        for (int i = 0 ; i <= 12; i++){
            testCharacter.increaseExpeditions();
        }
        assertTrue(characterService.characterRetire(testCharacter));
    }
}
