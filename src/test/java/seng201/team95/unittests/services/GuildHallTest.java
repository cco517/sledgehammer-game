package seng201.team95.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team95.models.*;
import seng201.team95.models.Character;

import java.io.CharArrayReader;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class GuildHallTest {

    private GuildHall testGuildHall;
    private Character[] availableCharacters;
    private GameEnvironment gameEnvironment;
    private Faction testFaction = new Faction("Test Faction");

    @BeforeEach
    void setGuildHallTest() {
        gameEnvironment = new GameEnvironment(null);
        gameEnvironment.setFaction(testFaction);
        testGuildHall = new GuildHall(gameEnvironment);
        availableCharacters = testGuildHall.getAvailableCharacters();
        gameEnvironment.setGold(40);
    }

    @Test
    void createShopCharactersTest() {
        assertEquals(5, availableCharacters.length);
        for (Character character : availableCharacters) {
            System.out.println(character.getName());
            assertInstanceOf(Character.class, character);
            System.out.println(character.getMaxStamina());
            System.out.println(character.getPerception());
            System.out.println(character.getHiringCost());
        }
    }

    @Test
    void buyCharacterTest() {
        Character ranger = new Character("Ranger", 20, 60, 30, 30);
        Character infantry = new Character("Infantry", 60, 20, 30, 30);
        availableCharacters[0] = ranger;
        availableCharacters[1] = infantry;
        testGuildHall.buyCharacter(ranger);
        assertEquals(10, gameEnvironment.getGold());
        assertEquals(1, testFaction.getParty().size());
        testGuildHall.buyCharacter(infantry);
        assertEquals(10, gameEnvironment.getGold());
        assertEquals("Ranger", testFaction.getParty().getFirst().getName());
    }
}
