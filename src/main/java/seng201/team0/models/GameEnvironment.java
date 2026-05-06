package seng201.team0.models;

import java.util.ArrayList;

/**
 * This class keeps track of variables and game state.
 * Asks the player for a faction name, difficulty and number of expeditions and records gold.
 * @author Seng201 project group 95.
 */

public class GameEnvironment {
    private String factionName;
    private int expeditions;
    private String difficulty;
    private int gold = 0;
    private Faction faction;
    private ArrayList<Item> inUse;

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

    public void addInUse(Item item){
        inUse.addLast(item);
    }

    public void clearItems(){
        for (Item item : inUse){
            item.unUse();
        }
    }


}
