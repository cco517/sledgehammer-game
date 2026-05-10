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

    public void setFaction(Faction faction){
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

    public void clearItems(){           //We will need to change this so that
                                       // it loops over characters then calls their remove temp items function.
    }


}
