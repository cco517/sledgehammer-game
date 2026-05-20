package seng201.team0.models;

import seng201.team0.services.FactionService;

import java.util.Arrays;
import java.util.Collections;

public class GuildHall extends Shop {

    private final Faction faction;
    private final FactionService factionService;
    private Character[] availableCharacters = new Character[5];


    public GuildHall(GameEnvironment gameEnvironment) {
        super(gameEnvironment);
        this.factionService = getGameEnvironment().getFactionService();
        this.faction = getGameEnvironment().getFaction();
        createShopCharacters(availableCharacters);
    }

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
