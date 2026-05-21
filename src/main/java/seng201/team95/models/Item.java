package seng201.team95.models;

import seng201.team95.services.CharacterService;
import seng201.team95.services.ItemService;

public class Item{
    private String name;
    private int price;
    private Character character;
    private int statIncrease;
    private Stat statType;
    private boolean equippable;
    ItemService itemService = new ItemService();

    public Item(String name, int price, Stat statType, int statIncrease, boolean equippable){
        this.name = name;
        this.price = price;
        this.statIncrease = statIncrease;
        this.statType = statType;
        this.equippable = equippable;
    }

    public void setCharacter(Character character){this.character = character; }

    public Character getCharacter() {return character;}

    public String getName() { return name; }

    public int getPrice() { return price; }

    public boolean getEquippableStatus() { return equippable; }

    public Stat getStatType() { return statType; }

    public int getStatIncrease() { return statIncrease; }

    public ItemService getItemService() { return itemService; }


}
