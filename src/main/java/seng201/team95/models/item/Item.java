package seng201.team95.models.item;

import seng201.team95.models.Rarity;
import seng201.team95.models.Stat;
import seng201.team95.models.character.Character;
import seng201.team95.services.ItemService;

/**
 * Represents an item within the game.
 * Stores variables such as item name, price, character the item is being used on,
 * stat increase amount, the stat type being increased
 * and weather the item is equippable.
 *
 * @author seng201 team 95
 */
public class Item{
    private String name;
    private int price;
    private seng201.team95.models.character.Character character;
    private int statIncrease;
    private Stat statType;
    private boolean equippable;
    private Rarity rarity;
    ItemService itemService = new ItemService();


    /**
     * Initialises the item stats.
     *
     * @param name item name
     * @param price item cost
     * @param statType type of stat increased by item
     * @param statIncrease stat increase as a number to be added to character stats
     * @param equippable if the item is equippable or temporary,
     *                   true (equippable) false (temporary)
     */
    public Item(String name, int price, Stat statType, int statIncrease, boolean equippable){
        this.name = name;
        this.price = price;
        this.statIncrease = statIncrease;
        this.statType = statType;
        this.equippable = equippable;
    }

    public void setCharacter(seng201.team95.models.character.Character character){this.character = character; }

    public void setRarity(Rarity rarity){this.rarity = rarity; }

    public Character getCharacter() {return character;}

    public String getName() { return name; }

    public int getPrice() { return price; }

    public boolean getEquippableStatus() { return equippable; }

    public Stat getStatType() { return statType; }

    public int getStatIncrease() { return statIncrease; }

    public ItemService getItemService() { return itemService; }

    public Rarity getRarity() { return rarity; }


}
