package seng201.team95.models;

import seng201.team95.gui.ScreenNavigator;
import seng201.team95.services.CharacterService;
import seng201.team95.services.FactionService;

import java.util.ArrayList;
import java.util.Random;
import java.util.List;


/**
 * This class keeps track of variables and game state.
 * Asks the player for a faction name, difficulty and number of expeditions and records gold.
 * @author Seng201 project group 95.
 */

public class GameEnvironment {
    private Market market;
    private GuildHall guildHall;
    private int maxExpeditions;
    private int currentExpeditionNum = 1;
    private Difficulty difficulty;
    private int gold;
    private Faction faction;
    private ScreenNavigator navigator;
    private Area area;
    private Expedition expedition;
    private final FactionService factionService = new FactionService();
    private Boolean win = false;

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
        if (currentExpeditionNum <= maxExpeditions) {
            factionService.payCharacters(faction, this);
            expedition = new Expedition(area, this);
            factionService.resetNumberOfExpeditions(faction);

        } else {
            win = true;
            onEndScreenRequested();
        }
    }

    public Boolean getWinStatus() { return win; }

    public Faction getFaction() {return faction;}

    public Market getMarket(){ return market; }

    public GuildHall getGuildHall(){ return guildHall; }

    public int getGold() { return gold;}

    public void setGold(int gold) {this.gold = gold;}

    public int getCurrentExpeditionNum(){return currentExpeditionNum; }

    public int getMaxExpeditions(){return maxExpeditions; }

    public Expedition getExpedition() {return expedition; }

    public int getDifficultyModifier() {
        switch (difficulty) {
            case Difficulty.EASY:
                return 2;
            case Difficulty.MEDIUM:
                return 10;
            case Difficulty.HARD:
                return 25;
            default:
                return 0;
        }
    }

    public FactionService getFactionService() { return factionService; }

    public Difficulty getDifficulty() { return difficulty; }

    public void setArea(Area area){ this.area = area; }

    public void refreshMarket(){
        this.market = new Market(this);
    }

    public void refreshGuildHall(){
        this.guildHall = new GuildHall(this);
    }

    public void onStartComplete() { navigator.launchSetupScreen(this); }

    public Boolean isValidFactionName(String str) {
        return (str.length() > 3 && str.length() <= 15) && str.matches("[a-zA-Z0-9]+");
    }

    private int startGold() {
        return switch (difficulty) {
            case Difficulty.EASY -> 200;
            case Difficulty.MEDIUM -> 100;
            case Difficulty.HARD -> 50;
        };
    }

    public void onSetupComplete(String factionName, List<Character> startCharacters, Difficulty difficulty, int maxExpeditions) {
        this.faction = new Faction(factionName);
        faction.setName(factionName);
        this.difficulty = difficulty;
        gold = startGold();
        this.maxExpeditions = maxExpeditions;
        for (int i = 0; i < 3; i++) {
            factionService.addToParty(faction, startCharacters.get(i));
        }
        refreshGuildHall();
        if (navigator != null) {
            navigator.launchFactionScreen(this);
        }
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

    public void onExpeditionScreenComplete(){
        if (factionService.expeditionEnd(faction, currentExpeditionNum, this)){
            onEndScreenRequested();
        }else{
            refreshMarket();
            refreshGuildHall();
            currentExpeditionNum++;

            if (currentExpeditionNum >= maxExpeditions) {
                win = true;
                onEndScreenRequested();
            }
            else {
                navigator.launchFactionScreen(this);
            }
        }
    }

    public void onEndScreenRequested() {
        navigator.launchEndScreen(this);
    }

    public void onMarketScreenComplete() {
        navigator.launchFactionScreen(this);
    }
    public void onGuildHallScreenComplete() {
        navigator.launchFactionScreen(this);
    }
    public void onQuitRequested() {
        System.out.println("Kachow!");
        System.exit(0); }

}
