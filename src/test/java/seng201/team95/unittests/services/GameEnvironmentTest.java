package seng201.team95.unittests.services;

import seng201.team95.models.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team95.models.character.Character;
import seng201.team95.models.shop.GuildHall;
import seng201.team95.models.shop.Market;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GameEnvironmentTest {

    private GameEnvironment env;

    private List<Character> createCharacters() {
        return List.of(
                new Character("A", 10, 5, 100, 10),
                new Character("B", 10, 5, 100, 10),
                new Character("C", 10, 5, 100, 10)
        );
    }

    @BeforeEach
    void setUpTest() {
        env = new GameEnvironment(null);

        env.onSetupComplete("Test", createCharacters(), Difficulty.EASY, 5);
    }

    @Test
    void validFactionNameTest() {

        assertTrue(env.isValidFactionName("Faction1")); // nums are allowed
        assertFalse(env.isValidFactionName("Faction@")); // No special chars
        assertFalse(env.isValidFactionName("ops")); //Too short
        assertTrue(env.isValidFactionName("ThisIsALoongOne")); //15 Characters should be okay
        assertFalse(env.isValidFactionName("ThisIsAEvenLongerOne")); //Too long
    }

    @Test
    void difficultyModifierEasyTest() {

        env.onSetupComplete("Faction", createCharacters(), Difficulty.EASY, 5);

        assertEquals(2, env.getDifficultyModifier());
    }

    @Test
    void difficultyModifierMediumTest() {

        env.onSetupComplete("Faction", createCharacters(), Difficulty.MEDIUM, 5);

        assertEquals(10, env.getDifficultyModifier());
    }

    @Test
    void difficultyModifierHardTest() {

        env.onSetupComplete("Faction", createCharacters(), Difficulty.HARD, 5);

        assertEquals(25, env.getDifficultyModifier());
    }

    @Test
    void startGoldTest() {

        assertEquals(Difficulty.EASY, env.getDifficulty());
        assertEquals(200, env.getGold());

    }

    @Test
    void startExpeditionTest() {

        env.onSetupComplete("Faction", createCharacters(), Difficulty.MEDIUM, 5);

        env.setArea(Area.MOON);

        env.startExpedition();

        assertNotNull(env.getExpedition());
    }
    @Test
    void refreshMarketTest() {

        Market oldMarket = env.getMarket();
        env.refreshMarket();

        assertFalse(oldMarket.equals(env.getMarket()));
    }
    @Test
    void refreshGuildHallTest() {

        GuildHall oldHall = env.getGuildHall();
        env.refreshGuildHall();

        assertFalse(oldHall.equals(env.getGuildHall()));
    }

    @Test
    void onExpeditionScreenCompleteTest() {

        assertTrue(env.getCurrentExpeditionNum() == 1);

        env.onExpeditionScreenComplete();
        assertTrue(env.getCurrentExpeditionNum() == 2);

        env.onExpeditionScreenComplete();
        env.onExpeditionScreenComplete();
        env.onExpeditionScreenComplete();
        env.onExpeditionScreenComplete();

        assertTrue(env.getCurrentExpeditionNum() == 6);
    }
}
