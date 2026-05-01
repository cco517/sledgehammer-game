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
    private Faction faction;

    //Will probably need to add more fields to this constructor.
    public GameEnvironment(Faction faction) {
        this.faction = faction;
    }

    public Faction getFaction() {
        return faction;
    }

    public int getGold() { return gold;}

    public void setGold(int gold) {
        this.gold = gold;
    }

    public void setFactionName(String faction) {
        this.factionName = faction;
    }


}
