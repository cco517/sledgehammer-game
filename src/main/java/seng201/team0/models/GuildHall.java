package seng201.team0.models;

public class GuildHall extends Shop {

    private final Faction faction;
    private Character[] availableCharacters = new Character[5];


    public GuildHall(GameEnvironment gameEnvironment) {
        super(gameEnvironment);
        this.faction = getGameEnvironment().getFaction();
        getCharacters(availableCharacters);
    }

    private void buyCharacter(Character character) {
        int cost = character.getHiringCost();
        if (getGameEnvironment().getGold() >= cost) {
            faction.addToParty(character);
            getGameEnvironment().setGold(getGameEnvironment().getGold() - character.getHiringCost());
            //Do not replace the item for balance reasons?
        } else {
            System.out.printf("%s could not be purchased, insufficient funds.", character.getName());
        }
    }

    private void getCharacters(Character[] availableCharacters) {
        Rarity rarity = getRarity();
        for (int i = 0; i < availableCharacters.length; i++) {
            Character character = getCharacter(rarity);
            availableCharacters[i] = character;
        } //Should we return the list of items
    }


}
