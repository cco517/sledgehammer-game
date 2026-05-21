package seng201.team95.models.character;

import seng201.team95.models.Rarity;
import seng201.team95.models.item.Item;
import seng201.team95.services.CharacterService;

import java.util.ArrayList;
/**
 * Represents a character in the game.
 * Stores stats such as stamina, perception, and equipment,
 * as well as progression information like expeditions completed.
 *
 * @author seng201 team 95
 */
public class Character {

    private String name;
    private Rarity rarity;
    private int stamina;
    private int maxStamina;
    private int perception;
    private final int hiringCost;
    private final int pay;
    private int expeditionsInRow;
    private Item heldItem;
    private ArrayList<Item> tempItems;
    private final CharacterService characterService = new CharacterService();

    /**
     * Creates a new character with base stats.
     *
     * @param name character name
     * @param stamina starting stamina (also used as max stamina)
     * @param perception perception stat
     * @param hiringCost cost to hire character
     * @param pay cost per expedition to use character
     */
    public Character(String name, int stamina, int perception, int hiringCost, int pay) {
        this.name = name;
        this.stamina = stamina;
        this.maxStamina = stamina;
        this.perception = perception;
        this.hiringCost = hiringCost;
        this.pay = pay;
        this.heldItem = null;
        expeditionsInRow = 0;
        this.tempItems = new ArrayList();
    }

    public void increaseExpeditions(){
        expeditionsInRow ++;
    }

    public void resetExpeditions(){
        expeditionsInRow = 0;
    }

    public int getHiringCost() { return hiringCost; }

    public int getPay(){ return pay; }

    public String getName() {
        return name;
    }

    public int getStamina() { return stamina; }

    public int getMaxStamina() { return maxStamina; }

    public int getPerception() { return perception; }

    public Item getHeldItem() {return heldItem; }

    public ArrayList<Item> getTempItems() { return tempItems; }

    public int getExpeditionsInRow() { return expeditionsInRow; }

    public CharacterService getCharacterService(){return characterService; }

    public void setHeldItem(Item item){this.heldItem = item ;}

    public void setName(String name) { this.name = name; }

    public void setStamina(int stamina){this.stamina = stamina; }

    public void setMaxStamina(int maxStamina){this.maxStamina = maxStamina; }

    public void setPerception(int perception){this.perception = perception; }

    public void setRarity(Rarity rarity) { this.rarity = rarity; }

    public Rarity getRarity() { return rarity; }
}
