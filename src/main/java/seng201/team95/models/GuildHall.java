package seng201.team95.models;

import seng201.team95.services.FactionService;

import java.util.Arrays;
import java.util.Collections;

/**
 * This class extends a Shop for buying characters
 * @author Seng201 project group 95.
 */
public class GuildHall extends Shop {

    private final Faction faction;
    private final FactionService factionService;
    private Character[] availableCharacters = new Character[5];

    /**
     * creates a GuildHall linked to game environment and generates characters
     * @param gameEnvironment the current state of the game
     */
    public GuildHall(GameEnvironment gameEnvironment) {
        super(gameEnvironment);
        this.factionService = getGameEnvironment().getFactionService();
        this.faction = getGameEnvironment().getFaction();
        createShopCharacters(availableCharacters);
    }


    /**
     * purchase a character if there is enough gold.
     * character is added to party if enough space.
     * decreases gold is deducted, character removed from shop.
     * @param character the character being purchased
     */
    public void buyCharacter(Character character) {
        int cost = character.getHiringCost();
        if (getGameEnvironment().getGold() >= cost) {
            factionService.addToParty(faction, character);
            getGameEnvironment().setGold(getGameEnvironment().getGold() - character.getHiringCost());
            int index = Arrays.asList(availableCharacters).indexOf(character);
            availableCharacters[index] = null;
        } else {
            System.out.printf("%s could not be purchased, insufficient funds.", character.getName());
        }
    }

    /**
     * fills array with random characters available in shop
     * @param availableCharacters the array to add characters to
     */
    public void createShopCharacters(Character[] availableCharacters) {
        Rarity rarity;
        for (int i = 0; i < availableCharacters.length; i++) {
            rarity = getRarity();
            Character character = getCharacter(rarity);
            availableCharacters[i] = character;
            Collections.shuffle(characterNames);
        } //Should we return the list of items
    }

    public Character[] getAvailableCharacters() { return availableCharacters; }

    public void removeCharacter(int index) {
        availableCharacters[index] = null;
    }
}
