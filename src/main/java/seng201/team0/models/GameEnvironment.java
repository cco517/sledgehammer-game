package seng201.team0.models;

import java.util.ArrayList;
import java.util.Random;

/**
 * This class keeps track of variables and game state.
 * Asks the player for a faction name, difficulty and number of expeditions and records gold.
 * @author Seng201 project group 95.
 */

public class GameEnvironment {
    private final Random random = new Random();
    private String factionName;
    private int expeditions;
    private int currentExpedition;
    private String difficulty;
    private int gold = 0;
    private Faction faction;

    public void setFaction(Faction faction){
        this.faction = faction;
    }

    public void endExpedition(){
        ArrayList<Character> party = faction.getParty();
        // Reset each character in party
        for (int i = 0; i <= party.size(); i++){
            Character character = party.get(i);
            character.replenishStamina();
            character.increaseExpeditions();
            // remove potion effects
            ArrayList<Item> tempItems = character.getTempItems();
            for (int j = 0; j <= tempItems.size(); j++){
                tempItems.get(j).unequip();
            }
            // character might retire if expeditionInRow >= 3
            if (character.getExpeditionsInRow() >= 3){
                int chanceOfRetirement = random.nextInt(1,10);
                // 10% chance per expedition in row > 3
                if (chanceOfRetirement + (character.getExpeditionsInRow() - 3) >= 10){
                    faction.retire(character);
                    // notify player of retirement
                }
            }
            // chance for skill increase
            int chanceOfSkillIncrease = random.nextInt(1,5);
            if (chanceOfSkillIncrease == 1){
                int skill = random.nextInt(0,1);
                if (skill == 0){
                    character.increaseMaxStamina(currentExpedition); // increase by expedition number
                } else{
                    character.increasePerception(currentExpedition);
                }

            }
        }
        // refresh market
        // refresh guild hall
        currentExpedition ++;
    }

    public Faction getFaction() {
        return faction;
    }

    public int getGold() { return gold;}

    public void setGold(int gold) {
        this.gold = gold;
    }

    public int getCurrentExpedition(){ return currentExpedition; }

    public void setFactionName(String faction) {
        this.factionName = faction;
    }

    public void clearItems(){           //We will need to change this so that
                                       // it loops over characters then calls their remove temp items function.
    }


}
