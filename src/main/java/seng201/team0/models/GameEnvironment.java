package seng201.team0.models;

import seng201.team0.gui.ScreenNavigator;
import seng201.team0.services.CharacterService;
import seng201.team0.services.FactionService;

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
    private Market market;
    private GuildHall guildHall;
    private int maxExpeditions;
    private int currentExpeditionNum = 0;
    private Difficulty difficulty;
    private int gold = 1000;
    private Faction faction;
    private ScreenNavigator navigator;
    private Area area;
    private Expedition expedition;
    private final FactionService factionService = new FactionService();
    private final CharacterService characterService = new CharacterService();

    public GameEnvironment(ScreenNavigator navigator) {
        this.navigator = navigator;
        this.faction = new Faction("");
        this.market = new Market(this);
        this.guildHall = new GuildHall(this);
    }
    public void setFaction(Faction faction){
        this.faction = faction;
    }

    public void startExpedition(){
        System.out.print("start expd");
        if(factionService.getTotalPay(faction) <= gold){
            if (currentExpeditionNum < maxExpeditions){
                factionService.payCharacters(faction, this);
                expedition = new Expedition(area, this);
                System.out.print(expedition.getCurrentEvent().getEventDescription());
                System.out.print(expedition.getCurrentEvent().getChoices());
                factionService.resetNumberOfExpeditions(faction);

            }else{
                System.out.print("end game");
            }
        }else{
            System.out.print("not enough gold");
        }
    }

    public void endExpedition(){
        ArrayList<Character> party = faction.getParty();
        // Reset each character in party
        for (int i = 0; i <= party.size(); i++){
            Character character = party.get(i);
            characterService.replenishStamina(character);
            character.increaseExpeditions();
            character.removeTempItems();
            // character might retire if expeditionInRow >= 3

            if (character.getExpeditionsInRow() >= 3){
                int chanceOfRetirement = random.nextInt(1,10);
                // 10% chance per expedition in row > 3
                if (chanceOfRetirement + (character.getExpeditionsInRow() - 3) >= 10){
                    factionService.retire(faction, character);
                    // notify player of retirement
                }
            }
            // chance for skill increase
            int chanceOfSkillIncrease = random.nextInt(1,5);
            if (chanceOfSkillIncrease == 1){
                int skill = random.nextInt(0,1);
                if (skill == 0){
                    characterService.increaseMaxStamina(character, currentExpeditionNum); // increase by expedition number
                } else{
                    characterService.increasePerception(character, currentExpeditionNum);
                }

            }
        }
        refreshMarket();
        refreshGuildHall();
        currentExpeditionNum++;
    }

    public Faction getFaction() {
        return faction;
    }

    public Market getMarket(){ return market; }

    public GuildHall getGuildHall(){ return guildHall; }

    public int getGold() { return gold;}

    public void setGold(int gold) {
        this.gold = gold;
    }

    public int getCurrentExpeditionNum(){return currentExpeditionNum; }

    public int getMaxExpeditions(){return maxExpeditions; }

    public Expedition getExpedition() {return expedition; }

    public int getDifficultyModifier() {
        switch (difficulty) {
            case Difficulty.EASY:
                return 10;
            case Difficulty.MEDIUM:
                return 20;
            case Difficulty.HARD:
                return 30;
            default:
                return 0;
        }
    }

    public FactionService getFactionService() { return factionService; }


    public void setArea(Area area){ this.area = area; }

    public void refreshMarket(){
        this.market = new Market(this);
    }

    public void refreshGuildHall(){
        this.guildHall = new GuildHall(this);
    }

    public void onStartComplete() { navigator.launchSetupScreen(this); }

    public void onSetupComplete(String factionName, List<Character> startCharacters, Difficulty difficulty, int maxExpeditions) {
        this.faction = new Faction(factionName);
        faction.setName(factionName);
        this.difficulty = difficulty;
        this.maxExpeditions = maxExpeditions;
        for (int i = 0; i < 3; i++) {
            factionService.addToParty(faction, startCharacters.get(i));
        }
        navigator.launchFactionScreen(this);
    }
    public void onMarketButtonClicked() {
        navigator.launchMarketScreen(this);
    }
    public void onGuildHallButtonClicked() {
        navigator.launchGuildHallScreen(this);
    }
    public void onFactionScreenComplete(Area area) {
        this.area = area;
        startExpedition();
        navigator.launchExpeditionScreen(this);
    }
    public void onMarketScreenComplete() {
        navigator.launchFactionScreen(this);
    }
    public void onGuildHallScreenComplete() {
        navigator.launchFactionScreen(this);
    }


}
