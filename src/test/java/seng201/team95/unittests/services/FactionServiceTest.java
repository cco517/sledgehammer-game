package seng201.team95.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team95.exceptions.FactionException;
import seng201.team95.models.character.Character;
import seng201.team95.models.*;
import seng201.team95.models.item.Item;
import seng201.team95.services.FactionService;

import static org.junit.jupiter.api.Assertions.*;

class FactionServiceTest {

    private FactionService factionService;
    private Faction faction;
    private Character c1;
    private Character c2;
    private GameEnvironment env;

    @BeforeEach
    void setUp() {
        factionService = new FactionService();
        faction = new Faction("TestFaction");

        c1 = new Character("Alice", 10, 5, 100, 10);
        c2 = new Character("Bob", 10, 5, 100, 10);

        faction.setPartyCharacter(c1);
        faction.setReservesCharacter(c2);

        env = new GameEnvironment(null);
        env.setGold(1000);
    }

    @Test
    void partyToReserveTest() throws FactionException {

        factionService.swap(faction, c1, c2);

        assertTrue(faction.getParty().contains(c2));
        assertTrue(faction.getReserves().contains(c1));

        assertFalse(faction.getParty().contains(c1));
        assertFalse(faction.getReserves().contains(c2));
    }

    @Test
    void swapWithNullTest() throws FactionException {

        Character c3 = new Character("Billy", 0, 0, 0,0);

        factionService.addToParty(faction, c3);
        factionService.swap(faction, c1, null);

        assertTrue(faction.getReserves().contains(c1));
        assertFalse(faction.getParty().contains(c1));

        factionService.swap(faction, c2, null);

        assertTrue(faction.getParty().contains(c2));
        assertFalse(faction.getReserves().contains(c2));
    }

    @Test
    void swapPartyToParty() throws FactionException {

        Character c3 = new Character("Billy", 0, 0, 0,0);

        factionService.addToParty(faction, c3);
        factionService.swap(faction, c1, c3);

        assertFalse(faction.getReserves().contains(c1));
        assertTrue(faction.getParty().contains(c1));

        assertFalse(faction.getReserves().contains(c3));
        assertTrue(faction.getParty().contains(c3));
    }

    @Test
    void swapReservesToReserves() throws FactionException {

        Character c3 = new Character("Billy", 0, 0, 0,0);

        factionService.addToReserves(faction, c3);
        factionService.swap(faction, c2, c3);

        assertTrue(faction.getReserves().contains(c2));
        assertFalse(faction.getParty().contains(c2));

        assertTrue(faction.getReserves().contains(c3));
        assertFalse(faction.getParty().contains(c3));
    }

    @Test
    void swapReserveToParty() throws FactionException {
        factionService.swap(faction, c2, c1);

        assertTrue(faction.getReserves().contains(c1));
        assertFalse(faction.getParty().contains(c1));

        assertFalse(faction.getReserves().contains(c2));
        assertTrue(faction.getParty().contains(c2));
    }

    @Test
    void swapPartyToReserves() throws FactionException {
        factionService.swap(faction, c1, c2);

        assertTrue(faction.getReserves().contains(c1));
        assertFalse(faction.getParty().contains(c1));

        assertFalse(faction.getReserves().contains(c2));
        assertTrue(faction.getParty().contains(c2));
    }

    @Test
    void bothFullSwap() throws FactionException {
        for (int i = 0; i < 4; i++) {
            faction.getParty().add(new Character("C", 10, 5, 100, 10));
        }
        for (int i = 0; i < 4; i++) {
            faction.getParty().add(new Character("C", 10, 5, 100, 10));
        }

        factionService.swap(faction, c1, c2);

        assertTrue(faction.getReserves().contains(c1));
        assertFalse(faction.getParty().contains(c1));

        assertFalse(faction.getReserves().contains(c2));
        assertTrue(faction.getParty().contains(c2));

        factionService.swap(faction, c1, c2);

        assertFalse(faction.getReserves().contains(c1));
        assertTrue(faction.getParty().contains(c1));

        assertTrue(faction.getReserves().contains(c2));
        assertFalse(faction.getParty().contains(c2));
    }

    @Test
    void addToPartyTest() throws FactionException {
        Character newChar = new Character("New", 10, 5, 100, 10);

        factionService.addToParty(faction, newChar);

        assertTrue(faction.getParty().contains(newChar));

        Faction smallFaction = new Faction("Small");

        // fill party
        for (int i = 0; i < 5; i++) {
            smallFaction.getParty().add(new Character("C", 10, 5, 100, 10));
        }

        Character tooManyCharacters = new Character("Toomuch", 10, 5, 100, 10);

        assertThrows(FactionException.class, () -> factionService.addToParty(smallFaction, tooManyCharacters));
    }

    @Test
    void addToReservesTest() {
        Character newChar = new Character("New", 10, 5, 100, 10);

        factionService.addToReserves(faction, newChar);

        assertTrue(faction.getReserves().contains(newChar));
    }


    @Test
    void retireTest() {
        Character c3 = new Character("New", 10, 5, 100, 10);
        factionService.addToParty(faction, c3);

        factionService.retire(faction, c1);

        assertFalse(faction.getParty().contains(c1));
        assertFalse(faction.getReserves().contains(c1));

        factionService.retire(faction, c2);
        assertFalse(faction.getParty().contains(c2));
        assertFalse(faction.getReserves().contains(c2));

        factionService.retire(faction, c3);
        assertTrue(faction.getParty().contains(c3));
        assertFalse(faction.getReserves().contains(c3));
    }

    @Test
    void storageTest() {
        Item item = new Item("Sword", 5, Stat.STAMINA, 20, true);

        factionService.addToStorage(faction, item);

        assertTrue(faction.getStorage().contains(item));
    }

    @Test
    void payCharacters() {
        int initialGold = env.getGold();

        factionService.payCharacters(faction, env);
        assertEquals(env.getGold() + 10, initialGold);
    }

    @Test
    void useItemTest() {
        Item item1 = new Item("Sword", 5, Stat.STAMINA, 20, true);
        faction.getStorage().add(item1);

        factionService.useItem(item1, c1, faction);

        assertEquals(30, c1.getMaxStamina());
        assertFalse(faction.getStorage().contains(item1));

        Item item2 = new Item("Shield", 5, Stat.STAMINA, 10, true);
        faction.getStorage().add(item2);

        factionService.useItem(item2, c1, faction);

        assertEquals(20, c1.getMaxStamina());
        assertEquals("Shield", c1.getHeldItem().getName());
        assertFalse(faction.getStorage().contains(item2));
        assertTrue(faction.getStorage().contains(item1));
    }

    @Test
    void isPartyAliveTest() {

        assertTrue(factionService.isPartyAlive(faction));

        faction.getParty().clear();
        assertFalse(factionService.isPartyAlive(faction));
    }

}