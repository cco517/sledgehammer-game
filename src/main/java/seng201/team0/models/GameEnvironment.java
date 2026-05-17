package seng201.team0.models;

import seng201.team0.gui.ScreenNavigator;

import java.util.ArrayList;
import java.util.Random;
import java.util.List;


/**
 * This class keeps track of variables and game state.
 * Asks the player for a faction name, difficulty and number of expeditions and records gold.
 * @author Seng201 project group 95.
 */

public class GameEnvironment {
    private final Random random = new Random();
    private String factionName;
    private Character[] party = new Character[5];
    private int currentExpeditions;
    private int maxExpeditions;
    private int currentExpedition = 0;
    private String difficulty;
    private int gold = 0;
    private Faction faction;
    private ScreenNavigator navigator;

    public GameEnvironment(ScreenNavigator navigator) {
        this.navigator = navigator;

    }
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

    public void onStartComplete() { navigator.launchSetupScreen(this); }

    public void onSetupComplete(String factionName, List<Character> startCharacters, String difficulty, int maxExpeditions) {
        this.factionName = factionName;
        this.difficulty = difficulty;
        this.maxExpeditions = maxExpeditions;
        for (int i = 0; i < 3; i++) {
            faction.addToParty(startCharacters.get(i));
        }
        navigator.launchFactionScreen(gameEnvitonment);
    }


}
