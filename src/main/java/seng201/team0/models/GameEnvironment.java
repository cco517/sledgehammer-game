package seng201.team0.models;

/**
 * Setup class for the game.
 * Asks the player for a faction name, difficulty and number of expeditions.
 */

public class GameEnvironment {
    private String factionName;
    private int expeditions;
    private String difficulty;
    private int gold = 0;

    public int getGold() { return gold;}

    public void setGold(int gold) {
        this.gold = gold;
    }

    public void setFactionName(String faction) {
        this.factionName = faction;
    }
}
