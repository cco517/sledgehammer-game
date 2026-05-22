package seng201.team95.models;

import seng201.team95.gui.ScreenNavigator;
import seng201.team95.models.character.Character;
import seng201.team95.models.shop.GuildHall;
import seng201.team95.models.shop.Market;
import seng201.team95.services.FactionService;

import java.util.List;


/**
 * GameEnvironment stores the main state of the game.
 *
 * It tracks the current faction, gold, difficulty, expedition progress,
 * and manages transitions between different game screens using ScreenNavigator.
 *
 * This class also acts as the central controller for game flow.
 *
 * @author seng201 team 95
 */

public class GameEnvironment {
    private Market market;
    private GuildHall guildHall;
    private int maxExpeditions;
    private int currentExpeditionNum = 1;
    private Difficulty difficulty;
    private int gold;
    private Faction faction;
    private final ScreenNavigator navigator;
    private Area area;
    private Expedition expedition;
    private final FactionService factionService = new FactionService();
    private Boolean win = false;

    /**
     * Creates a new GameEnvironment and initialises the shops Market and GuildHall.
     *
     * @param navigator used to switch between UI screens
     */
    public GameEnvironment(ScreenNavigator navigator) {
        this.navigator = navigator;
        this.faction = new Faction("");
        this.market = new Market(this);
        this.guildHall = new GuildHall(this);
    }

    /**
     * Starts a new expedition if the player has remaining expeditions to complete
     * and can afford to pay their party.
     *
     * creates a new expedition and resets the expeditions in row for characters in reserves.
     *
     * If max expeditions reached player wins and end screen is shown.
     */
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

    /**
     * Creates a new market object so shop items can reset.
     */
    public void refreshMarket(){
        this.market = new Market(this);
    }

    /**
     * Creates a new Guild Hall object so shop characters can reset.
     */
    public void refreshGuildHall(){
        this.guildHall = new GuildHall(this);
    }

    /**
     * Checks if the given string is a valid faction name.
     *
     * @param str the inputted name taken from the faction name combo box on setup
     * @return true if the string is between (3-15] characters and contains no special characters
     * false otherwise
     */
    public Boolean isValidFactionName(String str) {
        return (str.length() > 3 && str.length() <= 15) && str.matches("[a-zA-Z0-9]+");
    }

    /**
     * Sets the start gold based on the difficulty modifier.
     *
     * @return int starting gold to be set by the Game Environment
     */
    private int startGold() {
        return switch (difficulty) {
            case Difficulty.EASY -> 200;
            case Difficulty.MEDIUM -> 100;
            case Difficulty.HARD -> 50;
        };
    }

    /**
     * Upon setup complete sets the user entered parameters taken from the setup screen.
     *
     * @param factionName the entered faction name after it has been checked by isValidFactionName()
     * @param startCharacters the three selected starting characters to be added to party
     * @param difficulty the difficulty modifier which determines starting gold and modifies random chance events.
     * @param maxExpeditions the maximum number of events entered by the user from [5-15]
     */
    public void onSetupComplete(String factionName, List<Character> startCharacters, Difficulty difficulty, int maxExpeditions) {
        this.faction = new Faction(factionName);
        faction.setName(factionName);
        this.difficulty = difficulty;
        gold = startGold();
        this.maxExpeditions = maxExpeditions;
        for (int i = 0; i < startCharacters.size(); i++) {
            factionService.addToParty(faction, startCharacters.get(i));
        }
        refreshGuildHall();
        if (navigator != null) {
            navigator.launchFactionScreen(this);
        }
    }

    /**
     * Launches the setup screen.
     */
    public void onStartComplete() { navigator.launchSetupScreen(this); }

    /**
     * Launches the market screen
     */
    public void onMarketButtonClicked() {
        navigator.launchMarketScreen(this);
    }

    /**
     * Launch Guild Hall screen
     */
    public void onGuildHallButtonClicked() {
        navigator.launchGuildHallScreen(this);
    }

    /**
     * Launches the expedition screen which is the main gameplay loop
     * takes the given area from the area combo box within the faction UI.
     *
     * @param area selected area that will determine which events the player encounters
     */
    public void onFactionScreenComplete(Area area) {
        this.area = area;
        startExpedition();
        navigator.launchExpeditionScreen(this);
    }

    /**
     * On expedition completed checks if expeditions should end due to no gold or no valid characters,
     * otherwise refresh the market and guild hall and increase expedition number.
     *
     * If the new expedition number is greater than or equal to max expeditions,
     * set win to true and launch end screen.
     *
     * Otherwise, launches the faction screen.
     */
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
                if (navigator != null) {
                    navigator.launchFactionScreen(this);
                }
            }
        }
    }

    /**
     * Launches the end screen.
     *
     * If navigator is not null check used for testing class.
     */
    public void onEndScreenRequested() {
        if (navigator != null){
            navigator.launchEndScreen(this);
        }
    }

    /**
     * Launches the market screen.
     */
    public void onMarketScreenComplete() {
        navigator.launchFactionScreen(this);
    }

    /**
     * Launches the guild hall screen.
     */
    public void onGuildHallScreenComplete() {
        navigator.launchFactionScreen(this);
    }

    /**
     * When quit requested in end screen closes the application with exit status 0.
     *
     * Prints kachow for team 95 which is Lightning Mcqueen's number in the hit film cars!
     */
    public void onQuitRequested() {
        System.out.println("Kachow!");
        System.exit(0); }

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
        return switch (difficulty) {
            case Difficulty.EASY -> 2;
            case Difficulty.MEDIUM -> 10;
            case Difficulty.HARD -> 25;
        };
    }

    public FactionService getFactionService() { return factionService; }

    public Difficulty getDifficulty() { return difficulty; }

    public void setArea(Area area){ this.area = area; }

    public void setFaction(Faction faction){
        this.faction = faction;
    }
}
